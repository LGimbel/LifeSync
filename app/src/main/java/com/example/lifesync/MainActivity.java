package com.example.lifesync;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.lifesync.model.PlayerState;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    // Setup views
    private View layoutLifeSelection;
    private View layoutPlayerCount;
    private View layoutGameBoard;

    private int selectedStartingLife = 40;
    private int selectedPlayerCount = 4;

    private final List<PlayerState> players = new ArrayList<>();
    private LinearLayout containerPlayers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();
        setupListeners();
    }

    private void initViews() {
        layoutLifeSelection = findViewById(R.id.layout_life_selection);
        layoutPlayerCount = findViewById(R.id.layout_player_count);
        layoutGameBoard = findViewById(R.id.layout_game_board);
        containerPlayers = findViewById(R.id.container_players);
    }

    private void setupListeners() {
        // Step 1: Life selection
        findViewById(R.id.btn_20_life).setOnClickListener(v -> {
            selectedStartingLife = 20;
            showPlayerCountScreen();
        });
        findViewById(R.id.btn_40_life).setOnClickListener(v -> {
            selectedStartingLife = 40;
            showPlayerCountScreen();
        });

        // Step 2: Player count selection
        findViewById(R.id.btn_2_players).setOnClickListener(v -> {
            selectedPlayerCount = 2;
            startGame();
        });
        findViewById(R.id.btn_3_players).setOnClickListener(v -> {
            selectedPlayerCount = 3;
            startGame();
        });
        findViewById(R.id.btn_4_players).setOnClickListener(v -> {
            selectedPlayerCount = 4;
            startGame();
        });
        findViewById(R.id.btn_back_to_life).setOnClickListener(v -> showLifeSelectionScreen());

        // Step 3: Game board action buttons
        findViewById(R.id.btn_action_utilities).setOnClickListener(v -> showUtilitiesDialog());
        findViewById(R.id.btn_action_reset).setOnClickListener(v -> resetGame());
        findViewById(R.id.btn_action_new_game).setOnClickListener(v -> showLifeSelectionScreen());
    }

    private void showLifeSelectionScreen() {
        layoutLifeSelection.setVisibility(View.VISIBLE);
        layoutPlayerCount.setVisibility(View.GONE);
        layoutGameBoard.setVisibility(View.GONE);
    }

    private void showPlayerCountScreen() {
        layoutLifeSelection.setVisibility(View.GONE);
        layoutPlayerCount.setVisibility(View.VISIBLE);
        layoutGameBoard.setVisibility(View.GONE);
    }

    private void startGame() {
        layoutLifeSelection.setVisibility(View.GONE);
        layoutPlayerCount.setVisibility(View.GONE);
        layoutGameBoard.setVisibility(View.VISIBLE);

        players.clear();
        for (int i = 0; i < selectedPlayerCount; i++) {
            players.add(new PlayerState(i, "Player " + (i + 1), selectedStartingLife));
        }

        buildGameBoard();
    }

    private void buildGameBoard() {
        containerPlayers.removeAllViews();
        LayoutInflater inflater = LayoutInflater.from(this);

        for (int i = 0; i < players.size(); i++) {
            final PlayerState player = players.get(i);
            CardView cardView = (CardView) inflater.inflate(R.layout.item_player_card, containerPlayers, false);

            // set player colors.
            int bgResId = R.color.player_1_bg;
            if (player.getId() == 1) {
                bgResId = R.color.player_2_bg;
            } else if (player.getId() == 2) {
                bgResId = R.color.player_3_bg;
            } else if (player.getId() == 3) {
                bgResId = R.color.player_4_bg;
            }
            cardView.setCardBackgroundColor(getResources().getColor(bgResId, getTheme()));

            TextView tvName = cardView.findViewById(R.id.tv_player_name);
            TextView tvLife = cardView.findViewById(R.id.tv_life);
            TextView tvStatus = cardView.findViewById(R.id.tv_status);
            MaterialButton btnCmdrDmg = cardView.findViewById(R.id.btn_commander_damage);
            MaterialButton btnConcede = cardView.findViewById(R.id.btn_concede);

            tvName.setText(player.getName());
            
            // handle rename
            tvName.setOnClickListener(v -> showRenameDialog(player, tvName));

            updatePlayerCardUI(player, tvLife, tvStatus, btnCmdrDmg, btnConcede);

            // Life adjust buttons
            cardView.findViewById(R.id.btn_minus_5).setOnClickListener(v -> adjustPlayerLife(player, -5, tvLife, tvStatus, btnCmdrDmg, btnConcede));
            cardView.findViewById(R.id.btn_minus_1).setOnClickListener(v -> adjustPlayerLife(player, -1, tvLife, tvStatus, btnCmdrDmg, btnConcede));
            cardView.findViewById(R.id.btn_plus_1).setOnClickListener(v -> adjustPlayerLife(player, 1, tvLife, tvStatus, btnCmdrDmg, btnConcede));
            cardView.findViewById(R.id.btn_plus_5).setOnClickListener(v -> adjustPlayerLife(player, 5, tvLife, tvStatus, btnCmdrDmg, btnConcede));

            // Commander damage button
            btnCmdrDmg.setOnClickListener(v -> showCommanderDamageDialog(player, tvLife, tvStatus, btnCmdrDmg, btnConcede));

            // Concede button
            btnConcede.setOnClickListener(v -> {
                player.toggleConceded();
                updatePlayerCardUI(player, tvLife, tvStatus, btnCmdrDmg, btnConcede);
            });

            containerPlayers.addView(cardView);
        }
    }

    private void showRenameDialog(PlayerState player, TextView tvName) {
        MaterialAlertDialogBuilder builder = new MaterialAlertDialogBuilder(this);
        builder.setTitle("Rename Player");

        final EditText input = new EditText(this);
        input.setText(player.getName());
        input.setPadding(48, 32, 48, 32);
        input.setTextColor(getResources().getColor(android.R.color.white, getTheme()));
        input.setHintTextColor(getResources().getColor(android.R.color.darker_gray, getTheme()));
        input.setBackgroundColor(getResources().getColor(R.color.mtg_surface_variant, getTheme()));
        builder.setView(input);

        builder.setPositiveButton("Save", (dialog, which) -> {
            String newName = input.getText().toString().trim();
            if (!newName.isEmpty()) {
                player.setName(newName);
                tvName.setText(newName);
            }
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

        AlertDialog dialog = builder.create();
        dialog.setOnShowListener(d -> {
            input.requestFocus();
            input.selectAll();
        });
        dialog.show();
    }

    private void adjustPlayerLife(PlayerState player, int delta, TextView tvLife, TextView tvStatus, MaterialButton btnCmdrDmg, MaterialButton btnConcede) {
        player.adjustLife(delta);
        updatePlayerCardUI(player, tvLife, tvStatus, btnCmdrDmg, btnConcede);
    }

    private void updatePlayerCardUI(PlayerState player, TextView tvLife, TextView tvStatus, MaterialButton btnCmdrDmg, MaterialButton btnConcede) {
        if (player.isConceded()) {
            tvLife.setText("🏳️");
            tvStatus.setText("CONCEDED");
            btnConcede.setText("Un-concede");
        } else if (player.hasFatalCommanderDamage()) {
            tvLife.setText("💀");
            tvStatus.setText("FATAL COMMANDER DAMAGE (21+)!");
            btnConcede.setText("Concede");
        } else if (player.getLife() <= 0) {
            tvLife.setText("💀");
            tvStatus.setText("DEFEATED");
            btnConcede.setText("Concede");
        } else {
            tvLife.setText(String.valueOf(player.getLife()));
            tvStatus.setText("");
            btnConcede.setText("Concede");
        }

        int totalCmdrDmg = 0;
        for (int otherId = 0; otherId < players.size(); otherId++) {
            if (otherId != player.getId()) {
                totalCmdrDmg += player.getCommanderDamageFrom(otherId);
            }
        }
        btnCmdrDmg.setText("Cmdr Dmg: " + totalCmdrDmg);
    }

    private void showCommanderDamageDialog(PlayerState targetPlayer, TextView tvLife, TextView tvStatus, MaterialButton btnCmdrDmg, MaterialButton btnConcede) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_commander_damage, null);
        builder.setView(dialogView);

        LinearLayout containerRows = dialogView.findViewById(R.id.container_commander_rows);
        LayoutInflater inflater = LayoutInflater.from(this);

        for (int otherId = 0; otherId < players.size(); otherId++) {
            if (otherId == targetPlayer.getId()) continue;
            PlayerState opponent = players.get(otherId);

            View rowView = inflater.inflate(R.layout.item_commander_row, containerRows, false);
            TextView tvOpponentName = rowView.findViewById(R.id.tv_opponent_name);
            TextView tvCmdDamage = rowView.findViewById(R.id.tv_cmd_damage);
            MaterialButton btnMinus = rowView.findViewById(R.id.btn_cmd_minus);
            MaterialButton btnPlus = rowView.findViewById(R.id.btn_cmd_plus);

            tvOpponentName.setText(opponent.getName() + "'s Commander");
            int currentDmg = targetPlayer.getCommanderDamageFrom(opponent.getId());
            tvCmdDamage.setText(String.valueOf(currentDmg));

            btnMinus.setOnClickListener(v -> {
                targetPlayer.adjustCommanderDamage(opponent.getId(), -1, true);
                tvCmdDamage.setText(String.valueOf(targetPlayer.getCommanderDamageFrom(opponent.getId())));
                updatePlayerCardUI(targetPlayer, tvLife, tvStatus, btnCmdrDmg, btnConcede);
            });

            btnPlus.setOnClickListener(v -> {
                targetPlayer.adjustCommanderDamage(opponent.getId(), 1, true);
                tvCmdDamage.setText(String.valueOf(targetPlayer.getCommanderDamageFrom(opponent.getId())));
                updatePlayerCardUI(targetPlayer, tvLife, tvStatus, btnCmdrDmg, btnConcede);
            });

            containerRows.addView(rowView);
        }

        AlertDialog dialog = builder.create();
        dialogView.findViewById(R.id.btn_close_dialog).setOnClickListener(v -> dialog.dismiss());
        dialog.show();
    }

    private void showUtilitiesDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_utilities, null);
        builder.setView(dialogView);

        TextView tvResult = dialogView.findViewById(R.id.tv_utility_result);
        Random random = new Random();

        dialogView.findViewById(R.id.btn_flip_coin).setOnClickListener(v -> {
            boolean heads = random.nextBoolean();
            tvResult.setText(heads ? "Coin Flip: HEADS" : "Coin Flip: TAILS");
        });

        dialogView.findViewById(R.id.btn_roll_dice).setOnClickListener(v -> {
            int d6 = random.nextInt(6) + 1;
            int d20 = random.nextInt(20) + 1;
            tvResult.setText("D6: " + d6 + "  |  D20: " + d20);
        });

        AlertDialog dialog = builder.create();
        dialogView.findViewById(R.id.btn_close_utilities).setOnClickListener(v -> dialog.dismiss());
        dialog.show();
    }

    private void resetGame() {
        for (PlayerState player : players) {
            player.reset();
        }
        buildGameBoard();
    }
}

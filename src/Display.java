import java.awt.Color;
import java.awt.Font;
import java.awt.Dimension;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.ImageIcon;

// 表示クラス
public class Display {
    // 画面全体のオブジェクト
    private JFrame display;

    // パネルオブジェクト(上部／中央部／下部)
    private JPanel topPanel, midPanel, bottomPanel;

    // メッセージ表示ラベルオブジェクト
    private JLabel messageLabel;

    // 親のカード情報ラベルオブジェクト(マーク、数字)
    private JLabel parentLabel, parentSuitLabel, parentNoLabel;

    // 子のカード情報ラベルオブジェクト(マーク、数字)
    private JLabel childLabel, childSuitLabel, childNoLabel;

    // ボタンオブジェクト（HIGH／LOW）
    private JButton buttonHigh, buttonLow;

    // プレイヤーオブジェクト(親、子)
    private Player parentPlayer, childPlayer;

    // コンストラクタ(初期化処理)
    public Display(Player parentPlayer, Player childPlayer) {

    }
}

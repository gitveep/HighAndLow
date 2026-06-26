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
public class Display implements ActionListener {
    // 画面全体のオブジェクト
    private JFrame display;

    // パネルオブジェクト(上部／中央部／下部)
    private JPanel topPanel, middlePanel, bottomPanel;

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
        // メインクラスから受け取った親と子のオブジェクトを設定
        this.parentPlayer = parentPlayer;
        this.childPlayer = childPlayer;

        // ゲーム画面全体の表示設定
        display = new JFrame("High & Low"); // 画面を生成
        display.setSize(480, 280);  // 表示サイズを設定
        display.setLocationRelativeTo(null); // 画面の表示位置を中央に設定
        display.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // 「×」ボタンで画面を閉じるように設定
        display.setResizable(false); // 画面サイズを変更できないように設定

        // トップパネルの表示設定
        topPanel = new JPanel(); // パネルを生成
        setPanel(topPanel, Color.ORANGE, null, new Dimension(48, 50)); // パネルの背景色、レイアウト、サイズを設定
        display.add(topPanel, BorderLayout.NORTH); // 画面上部にパネルを追加

        // メッセージラベルを表示
        messageLabel = new JLabel("一発勝負｜HighかLowか当ててください。"); // ラベルを生成
        topPanel.add(messageLabel); // トップパネルに追加
        setLabelFont(messageLabel, Color.BLACK, 0, 15, 480, 20, 20, false); // ラベルのフォント設定

        // ミドルパネルの表示設定
        middlePanel = new JPanel(); // パネルを生成
        setPanel(middlePanel, Color.CYAN, null, new Dimension(480, 180)); // パネルの背景色、レイアウト、サイズを設定
        display.add(middlePanel, BorderLayout.CENTER); // 画面中央部にパネルを追加

        // 親カードの情報を表示
        parentLabel = new JLabel("私のカード");
        parentSuitLabel = new JLabel(getSuitIcon(parentPlayer.getSuit()));
        parentNoLabel = new JLabel(getNoString(parentPlayer.getNo()));
        // ミドルパネルに追加
        middlePanel.add(parentLabel);
        middlePanel.add(parentSuitLabel);
        middlePanel.add(parentNoLabel);
        // ラベルのフォント設定
        setLabelFont(parentLabel, Color.WHITE, 90, 10, 100, 20, 14, false);
        setLabelFont(parentSuitLabel, Color.WHITE, 100, 10, 80, 100, 16, false);
        setLabelFont(parentNoLabel, Color.WHITE, 100, 35, 80, 100, 16, true);

        // 子カードの情報を表示
        childLabel = new JLabel("あなたのカード");
        childSuitLabel = new JLabel("");
        childNoLabel = new JLabel("?");
        // ミドルパネルに追加
        middlePanel.add(childLabel);
        middlePanel.add(childSuitLabel);
        middlePanel.add(childNoLabel);
        // ラベルのフォント設定
        setLabelFont(childLabel, Color.WHITE, 265, 10, 150, 20, 14, false);
        setLabelFont(childSuitLabel, Color.LIGHT_GRAY, 300, 10, 80, 100, 16, false);
        setLabelFont(childNoLabel, Color.LIGHT_GRAY, 300, 35, 80, 100, 16, true);

        // ボトムパネルの表示設定
        bottomPanel = new JPanel();
        setPanel(bottomPanel, Color.LIGHT_GRAY, new BorderLayout(), new Dimension(480, 50)); // パネルの背景色、レイアウト、サイズを設定
        display.add(bottomPanel, BorderLayout.SOUTH); // 画面下部にパネルを追加

        // HIGHボタンを表示
        buttonHigh = new JButton("HIGH");
        setButton(buttonHigh, this, 240, 50, 20); // ボタンのフォントやイベント設定
        bottomPanel.add(buttonHigh, BorderLayout.WEST); // ボトムパネル左側にボタンを追加

        // LOWボタンを表示
        buttonLow = new JButton("LOW");
        setButton(buttonLow, this, 240, 50, 20); // ボタンのフォントやイベント設定
        bottomPanel.add(buttonLow, BorderLayout.EAST); // ボトムパネル右側にボタンを追加

        // ゲーム画面を表示
        display.setVisible(true);
    }

    // HIGHかLOWが選択されたときのイベント
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand(); // アクションコマンド(どのボタンが押されたか)
        int parentNo = parentPlayer.getNo(); // 親カードの数字
        int childSuit = childPlayer.getSuit(); // 子カードのマーク
        int childNo = childPlayer.getNo(); // 子カードの数字

        // 子のカードをオープン
        display.setVisible(false);
        childSuitLabel.setBackground(Color.WHITE); // マークの背景色
        childSuitLabel.setIcon(getSuitIcon(childSuit)); // マークの表示データ
        childNoLabel.setBackground(Color.WHITE); // 数字の背景色
        childNoLabel.setText(getNoString(childNo)); // 数字の表示データ
        display.setVisible(true);

        // 押されたボタンに応じた処理を行う
        if (command.equals("HIGH")) { // HIGHボタンが押された時の処理
            // ボタンの色を変える
            buttonHigh.setBackground(Color.GREEN);

            // 結果を判定してメッセージ更新
            if (parentNo < childNo) { // 子の方が大きい
                messageLabel.setText("大正解、あなたの勝ちです！");
            } else if (childNo < parentNo) { // 親の方が大きい
                messageLabel.setText("不正解、あなたの負けです！");
            } else { // 親と子の数字が同じ
                messageLabel.setText("奇遇ですね。引き分けです！");
            }
        } else if (command.equals("LOW")) { // LOWボタンが押された時の処理
            buttonLow.setBackground(Color.GREEN);

            // 結果を判定してメッセージ更新
            if (parentNo < childNo) { // 子の方が大きい
                messageLabel.setText("不正解、あなたの負けです！");
            } else if (childNo < parentNo) { // 親の方が大きい
                messageLabel.setText("大正解、あなたの勝ちです！");
            } else { // 親と子の数字が同じ
                messageLabel.setText("奇遇ですね。引き分けです！");
            }
        }

        return;
    }

    // パネルのフォント設定を行うメソッド
    public static void setPanel(JPanel panel, Color color, BorderLayout layout, Dimension dimension) {
        panel.setBackground(color); // 背景色を設定
        panel.setLayout(layout);  // レイアウトを設定
        panel.setPreferredSize(dimension); // 表示サイズを設定

        return;
    }

    // ラベルのフォント設定を行うメソッド
    public static void setLabelFont(JLabel label, Color color,
            int xPos, int yPos,
            int xSize, int ySize,
            int stringSize, boolean opaque) {

        label.setBackground(color); // 背景色を設定
        label.setLocation(xPos, yPos); // 表示位置を設定
        label.setSize(xSize, ySize); // 表示サイズを設定
        label.setFont(new Font("ＭＳ ゴシック", Font.PLAIN, stringSize)); // 書式、文字サイズを設定
        label.setHorizontalAlignment(JLabel.CENTER); // 水平方向中央揃え
        label.setVerticalAlignment(JLabel.CENTER); // 垂直方向中央揃え
        label.setOpaque(opaque); // ラベルの透明性を設定(true＝不透明、false＝透明)

        return;
    }

    // ボタンの設定を行うメソッド
    public static void setButton(JButton button, ActionListener listener, int xSize, int ySize, int stringSize) {
        button.setPreferredSize(new Dimension(xSize, ySize)); // 表示サイズを設定
        button.setFont(new Font("ＭＳ ゴシック", Font.PLAIN, stringSize)); // 書式、文字サイズを設定
        button.addActionListener(listener); // ボタンが押された時のイベントを受け取れるように設定

        return;
    }

    // マークに応じたアイコンオブジェクトを取得するメソッド
    public static ImageIcon getSuitIcon(int suit) {
        ImageIcon icon;

        // マークに応じた画像を読み込んでリターンする
        switch (suit) {
            case 0: // スペード
                icon = new ImageIcon("src/resources/img/spade.jpg");
                return icon;

            case 1: // ハート
                icon = new ImageIcon("src/resources/img/heart.jpg");
                return icon;

            case 2: // ダイヤ
                icon = new ImageIcon("src/resources/img/diamond.jpg");
                return icon;

            case 3: // クラブ
                icon = new ImageIcon("src/resources/img/clover.jpg");
                return icon;

            default: // マークが不正の場合
                return null;
        }
    }

    // 数字に応じた表示文字列を取得するメソッド
    public static String getNoString(int no) {
        switch (no) {
            case 1: //エース
                return "A";

            case 11: // ジャック
                return "J";

            case 12: // クィーン
                return "Q";

            case 13: // キング
                return "K";

            default:
                return String.valueOf(no);
        }
    }
}

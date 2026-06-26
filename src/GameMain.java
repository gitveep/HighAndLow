// ゲームメインクラス
public class GameMain {

    public void main(String[] args) {
        if (System.getProperty("os.name").toLowerCase().contains("mac")) {
            System.setProperty("apple.awt.application.name", "High & Low");
        }

        // 山札を生成
        Deck deck = new Deck();

        // 親がカードを引く
        Player parentPlayer = new Player();
        parentPlayer.Draw(deck);

        // 子がカードを引く
        Player childPlayer = new Player();
        childPlayer.Draw(deck);

        // ゲーム画面を生成
        new Display(parentPlayer, childPlayer);

        return;
    }
}

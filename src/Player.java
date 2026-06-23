// プレイヤークラス
public class Player {
    // メンバ変数定義
    // プレイヤーが持っているカード情報
    private Card cardInfo;

    // コンストラクタ(初期化処理)
    public Player() {
        cardInfo = new Card(); // オブジェクトを生成

        // カード情報を初期化
        cardInfo.suit = 0; // マーク
        cardInfo.no = 0; // 数字
    }

    // メソッド定義
    // カードを1枚ドロー
    public void Draw(Deck deck) {
        // ドローしたカード情報を取得
        cardInfo = deck.getCard();
        return;
    }

    // プレイヤーが持っているカードのマークを取得
    public int getSuit() {
        return  cardInfo.suit;
    }

    // プレイヤーが持っているカードの数字を取得
    public int getNo() {
        return cardInfo.no;
    }
}

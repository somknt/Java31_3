
public class SpeedKing {
	
	static {
		System.out.println("static初期化子A「速さなら誰にも負けない」");
	}
	
	static {
		System.out.println("static初期化子B「俺より強いやつに会いに行く」");
	}
	
	{
		System.out.println("インスタンス初期化子A「呼び出したときすでに初期化は完了しているっ！");
	}
	
	{
		System.out.println("インスタンス初期化子B「だが断る」");
	}
	
	{
		System.out.println("インスタンス初期化子C「そして時は動き出す");
	}
	
	SpeedKing(){
		System.out.println("コンストラクター「俺のスピードについてこれるかな？");
	}
}

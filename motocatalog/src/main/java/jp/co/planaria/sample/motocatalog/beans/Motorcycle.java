package jp.co.planaria.sample.motocatalog.beans;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * バイク
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Motorcycle {
    
    //バイク番号
    private int motoNo;
     //バイク名
    private String motoName;
     //シート高
    private int seatHeight;
     //シリンダー
    private int cylinder;
     //冷却
    private String cooling;
     //価格
    private int price;
     //コメント
    private String comment;
     //ブランド
    private Brand brand;
     //バージョン
    private int version;
     //登録日時
    private LocalDateTime insDt;
     //更新日時
    private LocalDateTime updDt;
}

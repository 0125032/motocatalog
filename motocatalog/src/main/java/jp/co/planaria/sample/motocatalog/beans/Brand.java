package jp.co.planaria.sample.motocatalog.beans;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * バイクメーカー（ブランド）
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Brand {
   // public Brand(Object brandld, Object brandName) {
 
   // }
    //ブランドID
    private String brandld;
    //ブランド名
    private String brandName;
}

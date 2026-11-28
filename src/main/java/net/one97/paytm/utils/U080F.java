package net.one97.paytm.utils;

import android.text.TextUtils;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Arrays;
import net.one97.paytm.common.entity.shopping.CJRRelatedCategory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class U080F {
    public static ArrayList eszJ2B0a(String str) {
        CJRRelatedCategory[] cJRRelatedCategoryArr;
        try {
            if (TextUtils.isEmpty(str) || (cJRRelatedCategoryArr = (CJRRelatedCategory[]) new Gson().fromJson(str, CJRRelatedCategory[].class)) == null || cJRRelatedCategoryArr.length <= 0) {
                return null;
            }
            return new ArrayList(Arrays.asList(cJRRelatedCategoryArr));
        } catch (Exception e10) {
            if (!p497q7.Lx1jI.jAM6dcNA) {
                return null;
            }
            e10.getMessage();
            return null;
        }
    }
}

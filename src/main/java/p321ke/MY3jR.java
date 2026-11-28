package p321ke;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class MY3jR implements IJRDataModel {
    public abstract Fragment getFragment(Bundle bundle);

    public abstract Drawable getIcon();

    public abstract int getPosition();

    public abstract String getText();

    public int getTextColorResource() {
        return R.drawable.tab_bar_text_selector;
    }

    public abstract String getUrlType();
}

package Mg;

import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class NUIvmoc extends IJRPaytmDataModel implements Cloneable {
    public static final int $stable = 8;
    private String title;

    public NUIvmoc(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
    }

    public Object clone() {
        return super.clone();
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }
}

package net.one97.paytm.landingpage.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import p229he.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class SfDeeplinkActivityBinding extends VI3TfJlk {
    public final LinearLayout deeplinkActivityContainer;

    public SfDeeplinkActivityBinding(Object obj, View view, int i10, LinearLayout linearLayout) {
        super(obj, view, i10);
        this.deeplinkActivityContainer = linearLayout;
    }

    public static SfDeeplinkActivityBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SfDeeplinkActivityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static SfDeeplinkActivityBinding bind(View view, Object obj) {
        return (SfDeeplinkActivityBinding) VI3TfJlk.bind(obj, view, GU39Hcg.sf_deeplink_activity);
    }

    @Deprecated
    public static SfDeeplinkActivityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SfDeeplinkActivityBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.sf_deeplink_activity, viewGroup, z10, obj);
    }

    public static SfDeeplinkActivityBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SfDeeplinkActivityBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SfDeeplinkActivityBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.sf_deeplink_activity, null, false, obj);
    }
}

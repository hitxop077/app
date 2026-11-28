package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytLottieInlineBinding extends VI3TfJlk {
    public final ComposeView lottieComposeView;
    public final FrameLayout lottieInlineContainer;

    public LytLottieInlineBinding(Object obj, View view, int i10, ComposeView composeView, FrameLayout frameLayout) {
        super(obj, view, i10);
        this.lottieComposeView = composeView;
        this.lottieInlineContainer = frameLayout;
    }

    public static LytLottieInlineBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytLottieInlineBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LytLottieInlineBinding bind(View view, Object obj) {
        return (LytLottieInlineBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_lottie_inline);
    }

    @Deprecated
    public static LytLottieInlineBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytLottieInlineBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_lottie_inline, viewGroup, z10, obj);
    }

    public static LytLottieInlineBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytLottieInlineBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytLottieInlineBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_lottie_inline, null, false, obj);
    }
}

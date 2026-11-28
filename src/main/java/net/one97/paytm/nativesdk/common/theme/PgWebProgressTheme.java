package net.one97.paytm.nativesdk.common.theme;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.activity.SdkThemeUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/nativesdk/common/theme/PgWebProgressTheme;", "", "<init>", "()V", "apply", "", "root", "Landroid/view/View;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PgWebProgressTheme {
    public static final int $stable = 0;
    public static final PgWebProgressTheme INSTANCE = new PgWebProgressTheme();

    private PgWebProgressTheme() {
    }

    @JvmStatic
    public static final void apply(View root) {
        if (root == null) {
            return;
        }
        Context context = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Context contextWrapWithTheme = SdkThemeUtils.wrapWithTheme(context);
        int iColor = SafeColors.color(contextWrapWithTheme, Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong);
        root.setBackgroundColor(SafeColors.color(contextWrapWithTheme, Kc.AAnYcst.surface1, R.color.pg_surface_1));
        TextView textView = (TextView) root.findViewById(R.id.tv_do_not_press_back);
        if (textView != null) {
            textView.setTextColor(iColor);
        }
        TextView textView2 = (TextView) root.findViewById(R.id.tv_please_wait);
        if (textView2 != null) {
            textView2.setTextColor(iColor);
        }
    }
}

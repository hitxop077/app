package net.one97.paytm.nativesdk.instruments.common;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/common/BaseActivityHelper;", "Lnet/one97/paytm/nativesdk/instruments/common/BaseActivityListener;", "<init>", "()V", "mContext", "Landroidx/appcompat/app/AppCompatActivity;", "getMContext", "()Landroidx/appcompat/app/AppCompatActivity;", "setMContext", "(Landroidx/appcompat/app/AppCompatActivity;)V", "updateHelper", "", "context", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BaseActivityHelper implements BaseActivityListener {
    public static final int $stable = 8;
    public AppCompatActivity mContext;

    @Override // net.one97.paytm.nativesdk.instruments.common.BaseActivityListener
    public AppCompatActivity getMContext() {
        AppCompatActivity appCompatActivity = this.mContext;
        if (appCompatActivity != null) {
            return appCompatActivity;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContext");
        return null;
    }

    @Override // net.one97.paytm.nativesdk.instruments.common.BaseActivityListener
    public void setMContext(AppCompatActivity appCompatActivity) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "<set-?>");
        this.mContext = appCompatActivity;
    }

    @Override // net.one97.paytm.nativesdk.instruments.common.BaseActivityListener
    public void updateHelper(AppCompatActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        setMContext(context);
    }
}

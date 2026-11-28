package V9;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractorContract;
import p021ai.protectt.app.security.main.N5ObrQe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ View gmzPK;
    public final /* synthetic */ TextView njNibPNp;
    public final /* synthetic */ TextView vo5p9AUA;

    public AAnYcst(TextView textView, TextView textView2, View view) {
        this.njNibPNp = textView;
        this.vo5p9AUA = textView2;
        this.gmzPK = view;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        try {
            this.njNibPNp.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            float lineRight = this.njNibPNp.getLayout().getLineRight(this.njNibPNp.getLineCount() - 1);
            int lineTop = this.njNibPNp.getLayout().getLineTop(this.njNibPNp.getLineCount() - 1);
            ViewParent parent = this.njNibPNp.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            int width = ((ViewGroup) parent).getWidth();
            this.njNibPNp.getWidth();
            float f10 = width - lineRight;
            this.vo5p9AUA.setText(wavr5b6k.AAnYcst.eszJ2B0a("<u>Click     here</u>", 0));
            LogUtil logUtil = LogUtil.INSTANCE;
            this.vo5p9AUA.getWidth();
            logUtil.getClass();
            if (f10 >= this.vo5p9AUA.getWidth() + 16.0f) {
                this.vo5p9AUA.setX(lineRight + 16.0f);
                this.vo5p9AUA.setY(this.njNibPNp.getY() + lineTop + 5.0f);
            } else {
                this.vo5p9AUA.setX(this.njNibPNp.getX());
                this.vo5p9AUA.setY(this.njNibPNp.getY() + this.njNibPNp.getHeight());
            }
            AppProtecttInteractorContract.VulnerabilityCallBack vulnerabilityCallBack = N5ObrQe.geak;
            if (vulnerabilityCallBack != null) {
                Intrinsics.checkNotNull(vulnerabilityCallBack);
                vulnerabilityCallBack.onAppProtecttNotify(this.gmzPK);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }
}

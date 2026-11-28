package com.travel.train.view;

import F9.N1vNRFSd;
import F9.XbU7b;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.travel.train.view.CustomBannerView;
import fc6oya3h.RFQ3AA8;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001/B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u0014R\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u00060"}, d2 = {"Lcom/travel/train/view/CustomBannerView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/app/Activity;", "activity", "", "message", "Lcom/travel/train/view/CustomBannerView$MY3jR;", "type", "", "oZ7qYn", "(Landroid/app/Activity;Ljava/lang/String;Lcom/travel/train/view/CustomBannerView$MY3jR;)V", "zDWsfFRp", "()V", "zPJpxWz", "(Landroid/app/Activity;Ljava/lang/String;)V", "qLLw0g", "osx7Pl0E", "(Landroid/content/Context;)V", "bannerColor", "eLbhX59K", "(I)V", "dUI84", "Landroid/widget/TextView;", "njNibPNp", "Landroid/widget/TextView;", "messageText", "Landroid/os/Handler;", "vo5p9AUA", "Landroid/os/Handler;", "autoHideHandler", "Ljava/lang/Runnable;", "gmzPK", "Ljava/lang/Runnable;", "autoHideRunnable", "zYD7SXW6", "Landroid/app/Activity;", "xINpNt2d", "Ljava/lang/Integer;", "originalStatusBarColor", "MY3jR", "train_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomBannerView extends LinearLayout {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Runnable autoHideRunnable;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public TextView messageText;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Handler autoHideHandler;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Integer originalStatusBarColor;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Activity activity;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[MY3jR.values().length];
            try {
                iArr[MY3jR.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MY3jR.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        SUCCESS,
        WARNING;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomBannerView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void ivfTYNl(CustomBannerView customBannerView) {
        customBannerView.setVisibility(8);
        customBannerView.dUI84();
    }

    public static final void rjljd6i(CustomBannerView customBannerView) {
        customBannerView.zDWsfFRp();
    }

    public final void dUI84() {
        Window window;
        Integer num = this.originalStatusBarColor;
        if (num != null) {
            int iIntValue = num.intValue();
            Activity activity = this.activity;
            if (activity == null || (window = activity.getWindow()) == null) {
                return;
            }
            window.setStatusBarColor(iIntValue);
        }
    }

    public final void eLbhX59K(int bannerColor) {
        Window window;
        Activity activity = this.activity;
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        if (this.originalStatusBarColor == null) {
            this.originalStatusBarColor = Integer.valueOf(window.getStatusBarColor());
        }
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(bannerColor);
    }

    public final void oZ7qYn(Activity activity, String message, MY3jR type) {
        int iELbhX59K;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(type, "type");
        this.activity = activity;
        TextView textView = this.messageText;
        if (textView != null) {
            textView.setText(message);
        }
        int i10 = AAnYcst.eszJ2B0a[type.ordinal()];
        if (i10 == 1) {
            iELbhX59K = RFQ3AA8.eLbhX59K(getContext(), F9.AAnYcst.color_1518939);
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            iELbhX59K = RFQ3AA8.eLbhX59K(getContext(), F9.AAnYcst.color_ffa905);
        }
        setBackgroundColor(iELbhX59K);
        eLbhX59K(iELbhX59K);
        Runnable runnable = this.autoHideRunnable;
        if (runnable != null) {
            this.autoHideHandler.removeCallbacks(runnable);
        }
        setVisibility(0);
        setTranslationY(-getHeight());
        animate().translationY(0.0f).setDuration(300L).start();
        Runnable runnable2 = new Runnable() { // from class: M9.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                CustomBannerView.rjljd6i(this.njNibPNp);
            }
        };
        this.autoHideRunnable = runnable2;
        Handler handler = this.autoHideHandler;
        Intrinsics.checkNotNull(runnable2);
        handler.postDelayed(runnable2, SFMiYa.ANIM_VIEWPAGER_DELAY);
    }

    public final void osx7Pl0E(Context context) {
        LayoutInflater.from(context).inflate(XbU7b.pre_t_custom_banner_layout, (ViewGroup) this, true);
        this.messageText = (TextView) findViewById(N1vNRFSd.tv_banner_message);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        setElevation(12.0f);
        setVisibility(8);
    }

    public final void qLLw0g(Activity activity, String message) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(message, "message");
        oZ7qYn(activity, message, MY3jR.WARNING);
    }

    public final void zDWsfFRp() {
        Runnable runnable = this.autoHideRunnable;
        if (runnable != null) {
            this.autoHideHandler.removeCallbacks(runnable);
        }
        animate().translationY(-getHeight()).setDuration(300L).withEndAction(new Runnable() { // from class: M9.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                CustomBannerView.ivfTYNl(this.njNibPNp);
            }
        }).start();
    }

    public final void zPJpxWz(Activity activity, String message) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(message, "message");
        oZ7qYn(activity, message, MY3jR.SUCCESS);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomBannerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CustomBannerView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomBannerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.autoHideHandler = new Handler(Looper.getMainLooper());
        osx7Pl0E(context);
    }
}

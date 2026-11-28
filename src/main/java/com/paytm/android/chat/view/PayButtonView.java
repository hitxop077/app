package com.paytm.android.chat.view;

import Kc.N1vNRFSd;
import M2.AliKj1I;
import Q2.RFQ3AA8;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.android.chat.AXWzg4r;
import com.paytm.android.chat.Bv3FS;
import com.paytm.android.chat.IMpOqqn;
import com.paytm.android.chat.LksRT6;
import com.paytm.android.chat.NUIvmoc;
import com.paytm.android.chat.utils.O5Z56VT6;
import com.paytm.android.chat.view.PayButtonView;
import com.paytm.utility.RoboTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import net.one97.storefront.utils.GAUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0004\u0083\u0001\u0084\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0012J/\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\f2\b\b\u0001\u0010 \u001a\u00020\t¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u000f¢\u0006\u0004\b$\u0010\u0012J\r\u0010%\u001a\u00020\f¢\u0006\u0004\b%\u0010\u000eJ\r\u0010&\u001a\u00020\f¢\u0006\u0004\b&\u0010\u000eJ\r\u0010'\u001a\u00020\f¢\u0006\u0004\b'\u0010\u000eJ\r\u0010(\u001a\u00020\f¢\u0006\u0004\b(\u0010\u000eJ\r\u0010)\u001a\u00020\f¢\u0006\u0004\b)\u0010\u000eJ\u0017\u0010,\u001a\u00020\f2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u0019\u00100\u001a\u00020*2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\f2\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b4\u00105J\u0019\u00106\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b6\u00107J9\u0010<\u001a\u00020\f2\b\b\u0001\u00108\u001a\u00020\t2\b\b\u0003\u00109\u001a\u00020\t2\u0014\b\u0002\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0:H\u0002¢\u0006\u0004\b<\u0010=R\"\u0010E\u001a\u00020>8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010M\u001a\u00020F8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010U\u001a\u00020N8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u0016\u0010X\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010Z\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010WR\u0018\u0010^\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010`\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010]R\u0018\u0010b\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010]R\u0018\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\"\u0010j\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010\"R\"\u0010n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010f\u001a\u0004\bl\u0010h\"\u0004\bm\u0010\"R\u0016\u0010p\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010fR\u0016\u0010s\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR \u0010v\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010x\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010WR\u0018\u0010|\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0016\u0010~\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010WR\u001d\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u0002020\u007f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001¨\u0006\u0085\u0001"}, d2 = {"Lcom/paytm/android/chat/view/PayButtonView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "setFullWidthPayBtn", "()V", "", "radius", "setCornerRadius", "(F)V", "setSecondaryBackgroundCornerRadius", "height", "setMinHeight", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "", "text", "setText", "(Ljava/lang/String;)V", "textColor", "setTextColor", "(I)V", "textSize", "setTextSize", "bsO5Vo", "sMxPLer", "oyaOvpOs", "jAM6dcNA", "yxejkub", "", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "setEnabled", "(Z)V", "Landroid/view/MotionEvent;", GAUtil.EVENT, "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Lcom/paytm/android/chat/view/PayButtonView$Type;", "ctaType", "setCTAType", "(Lcom/paytm/android/chat/view/PayButtonView$Type;)V", "rJCQt16", "(Landroid/util/AttributeSet;)V", "resId", "tintResId", "Lkotlin/Pair;", "size", "uTIfLNK0", "(IILkotlin/Pair;)V", "LQ2/RFQ3AA8;", "njNibPNp", "LQ2/RFQ3AA8;", "getAccessibilityManager", "()LQ2/RFQ3AA8;", "setAccessibilityManager", "(LQ2/RFQ3AA8;)V", "accessibilityManager", "Lcom/paytm/android/chat/data/MY3jR;", "vo5p9AUA", "Lcom/paytm/android/chat/data/MY3jR;", "getConfigStore", "()Lcom/paytm/android/chat/data/MY3jR;", "setConfigStore", "(Lcom/paytm/android/chat/data/MY3jR;)V", "configStore", "Lcom/paytm/android/chat/AAnYcst;", "gmzPK", "Lcom/paytm/android/chat/AAnYcst;", "getCommunicator", "()Lcom/paytm/android/chat/AAnYcst;", "setCommunicator", "(Lcom/paytm/android/chat/AAnYcst;)V", "communicator", "zYD7SXW6", "Z", "clickEnabled", "xINpNt2d", "showingNormalBG", "Landroid/graphics/drawable/Drawable;", "fdmP9GD", "Landroid/graphics/drawable/Drawable;", "normalBGDrawable", "vskcqLTQ", "secondaryBGDrawable", "pz7TsV", "tertiaryBGDrawable", "dNE3s", "Lcom/paytm/android/chat/view/PayButtonView$Type;", "i2VlO", "I", "getPayBtnWidth", "()I", "setPayBtnWidth", "payBtnWidth", "zigsCJW", "getPayBtnHeight", "setPayBtnHeight", "payBtnHeight", "ca3iT", "payTextSize", "bBHqyf", "Ljava/lang/String;", "buttonText", "xnFvJEz", "Lkotlin/Pair;", "UPI_RUPEE_SIZE", "cOkM2", "showRupeeIcon", "LM2/AliKj1I;", "sRtu3PUY", "LM2/AliKj1I;", "binding", "ytgMq", "autoWidthHeight", "", "lw3QOa", "Ljava/util/List;", "ctaTypesEligibleForShowingLoader", SFMiYa.KEY_TYPE, "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PayButtonView extends ConstraintLayout {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public String buttonText;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public boolean showRupeeIcon;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public int payTextSize;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public Type ctaType;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public Drawable normalBGDrawable;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public com.paytm.android.chat.AAnYcst communicator;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public int payBtnWidth;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final List ctaTypesEligibleForShowingLoader;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public RFQ3AA8 accessibilityManager;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public Drawable tertiaryBGDrawable;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public AliKj1I binding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public com.paytm.android.chat.data.MY3jR configStore;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public Drawable secondaryBGDrawable;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean showingNormalBG;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final Pair UPI_RUPEE_SIZE;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public boolean autoWidthHeight;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public boolean clickEnabled;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public int payBtnHeight;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Type.values().length];
            try {
                iArr[Type.SCAN_BUTTON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Type.PAY_BUTTON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Type.INLINE_PAY_BUTTON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Type.SELF_TRANSFER_BUTTON.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Type.EBD_BUTTON.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Type.PAY_BUTTON_BORDERED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Type.SPLIT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Type.SPLIT_PAY_BUTTON.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        PRIMARY,
        SECONDARY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000fj\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u0015"}, d2 = {"Lcom/paytm/android/chat/view/PayButtonView$Type;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "SCAN_BUTTON", "PAY_BUTTON", "EBD_BUTTON", "SELF_TRANSFER_BUTTON", "PAY_BUTTON_BORDERED", "SPLIT_PAY_BUTTON", "INLINE_PAY_BUTTON", "SPLIT", "NONE", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Type implements Parcelable {
        SCAN_BUTTON,
        PAY_BUTTON,
        EBD_BUTTON,
        SELF_TRANSFER_BUTTON,
        PAY_BUTTON_BORDERED,
        SPLIT_PAY_BUTTON,
        INLINE_PAY_BUTTON,
        SPLIT,
        NONE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        public static final Parcelable.Creator<Type> CREATOR = new MY3jR();

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public final Type[] newArray(int i10) {
                return new Type[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Type createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return Type.valueOf(parcel.readString());
            }
        }

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(name());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayButtonView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.clickEnabled = true;
        this.showingNormalBG = true;
        this.payBtnWidth = O5Z56VT6.aXYSYCVY(99.0f);
        this.payBtnHeight = O5Z56VT6.aXYSYCVY(36.0f);
        this.payTextSize = 14;
        this.UPI_RUPEE_SIZE = new Pair(20, 20);
        this.showRupeeIcon = true;
        this.binding = AliKj1I.eLbhX59K(LayoutInflater.from(getContext()), this, true);
        String string = getContext().getString(LksRT6.chat_module_pay);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.buttonText = string;
        this.ctaType = Type.NONE;
        N2.MY3jR.eszJ2B0a().yxejkub(this);
        this.accessibilityManager = new Q2.MY3jR();
        this.ctaTypesEligibleForShowingLoader = CollectionsKt.listOf((Object[]) new Type[]{Type.PAY_BUTTON, Type.PAY_BUTTON_BORDERED, Type.SPLIT_PAY_BUTTON, Type.INLINE_PAY_BUTTON});
        rJCQt16(null);
    }

    public static final void mTWLV(PayButtonView payButtonView) {
        AliKj1I aliKj1I;
        ImageView imageView;
        LottieAnimationView lottieAnimationView;
        RoboTextView roboTextView;
        payButtonView.clickEnabled = true;
        AliKj1I aliKj1I2 = payButtonView.binding;
        if (aliKj1I2 != null && (roboTextView = aliKj1I2.gmzPK) != null) {
            Bv3FS.nyeBEo(roboTextView);
        }
        AliKj1I aliKj1I3 = payButtonView.binding;
        if (aliKj1I3 != null && (lottieAnimationView = aliKj1I3.vo5p9AUA) != null) {
            Bv3FS.qLLw0g(lottieAnimationView);
        }
        if (!CollectionsKt.contains(payButtonView.ctaTypesEligibleForShowingLoader, payButtonView.ctaType) || (aliKj1I = payButtonView.binding) == null || (imageView = aliKj1I.zYD7SXW6) == null) {
            return;
        }
        Bv3FS.nyeBEo(imageView);
    }

    public static final void n84TFkA9(PayButtonView payButtonView) {
        ImageView imageView;
        RoboTextView roboTextView;
        LottieAnimationView lottieAnimationView;
        if (CollectionsKt.contains(payButtonView.ctaTypesEligibleForShowingLoader, payButtonView.ctaType)) {
            payButtonView.clickEnabled = false;
            AliKj1I aliKj1I = payButtonView.binding;
            if (aliKj1I != null && (lottieAnimationView = aliKj1I.vo5p9AUA) != null) {
                Bv3FS.nyeBEo(lottieAnimationView);
            }
            AliKj1I aliKj1I2 = payButtonView.binding;
            if (aliKj1I2 != null && (roboTextView = aliKj1I2.gmzPK) != null) {
                Bv3FS.uTIfLNK0(roboTextView);
            }
            AliKj1I aliKj1I3 = payButtonView.binding;
            if (aliKj1I3 == null || (imageView = aliKj1I3.zYD7SXW6) == null) {
                return;
            }
            Bv3FS.uTIfLNK0(imageView);
        }
    }

    private final void rJCQt16(AttributeSet attrs) {
        RoboTextView roboTextView;
        RoboTextView roboTextView2;
        ImageView imageView;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, IMpOqqn.PayButtonView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.payBtnWidth = MathKt.roundToInt(typedArrayObtainStyledAttributes.getDimension(IMpOqqn.PayButtonView_pay_width, this.payBtnWidth));
        this.payBtnHeight = MathKt.roundToInt(typedArrayObtainStyledAttributes.getDimension(IMpOqqn.PayButtonView_pay_height, this.payBtnHeight));
        float dimension = typedArrayObtainStyledAttributes.getDimension(IMpOqqn.PayButtonView_corner_radius, O5Z56VT6.aXYSYCVY(100.0f));
        this.showRupeeIcon = typedArrayObtainStyledAttributes.getBoolean(IMpOqqn.PayButtonView_show_rupee_icon, this.showRupeeIcon);
        String string = typedArrayObtainStyledAttributes.getString(IMpOqqn.PayButtonView_pay_text);
        if (string == null) {
            string = this.buttonText;
        }
        this.buttonText = string;
        this.payTextSize = MathKt.roundToInt(typedArrayObtainStyledAttributes.getFloat(IMpOqqn.PayButtonView_pay_text_size, this.payTextSize));
        this.autoWidthHeight = typedArrayObtainStyledAttributes.getBoolean(IMpOqqn.PayButtonView_autoWidthHeight, this.autoWidthHeight);
        typedArrayObtainStyledAttributes.recycle();
        AliKj1I aliKj1I = this.binding;
        if (aliKj1I != null && (imageView = aliKj1I.zYD7SXW6) != null) {
            Bv3FS.eTQUrp(imageView, this.showRupeeIcon);
        }
        AliKj1I aliKj1I2 = this.binding;
        if (aliKj1I2 != null && (roboTextView2 = aliKj1I2.gmzPK) != null) {
            roboTextView2.setText(this.buttonText);
        }
        AliKj1I aliKj1I3 = this.binding;
        if (aliKj1I3 != null && (roboTextView = aliKj1I3.gmzPK) != null) {
            roboTextView.setTextSize(this.payTextSize);
        }
        setCornerRadius(dimension);
    }

    public static final void rtsRj(PayButtonView payButtonView) {
        ImageView imageView;
        RoboTextView roboTextView;
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2;
        if (CollectionsKt.contains(payButtonView.ctaTypesEligibleForShowingLoader, payButtonView.ctaType)) {
            payButtonView.clickEnabled = false;
            AliKj1I aliKj1I = payButtonView.binding;
            if (aliKj1I != null && (lottieAnimationView2 = aliKj1I.vo5p9AUA) != null) {
                lottieAnimationView2.setAnimation("paytm_loader_brand.lottie");
            }
            AliKj1I aliKj1I2 = payButtonView.binding;
            if (aliKj1I2 != null && (lottieAnimationView = aliKj1I2.vo5p9AUA) != null) {
                Bv3FS.nyeBEo(lottieAnimationView);
            }
            AliKj1I aliKj1I3 = payButtonView.binding;
            if (aliKj1I3 != null && (roboTextView = aliKj1I3.gmzPK) != null) {
                Bv3FS.uTIfLNK0(roboTextView);
            }
            AliKj1I aliKj1I4 = payButtonView.binding;
            if (aliKj1I4 == null || (imageView = aliKj1I4.zYD7SXW6) == null) {
                return;
            }
            Bv3FS.uTIfLNK0(imageView);
        }
    }

    public static /* synthetic */ void uYRSwDm(PayButtonView payButtonView, int i10, int i11, Pair pair, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = Kc.AAnYcst.iconUniversalStrong;
        }
        if ((i12 & 4) != 0) {
            pair = payButtonView.UPI_RUPEE_SIZE;
        }
        payButtonView.uTIfLNK0(i10, i11, pair);
    }

    public final void bsO5Vo() {
        Type type;
        ConstraintLayout constraintLayout;
        Type type2 = this.ctaType;
        if (((type2 == null || true != type2.equals(Type.PAY_BUTTON)) && ((type = this.ctaType) == null || true != type.equals(Type.INLINE_PAY_BUTTON))) || this.showingNormalBG) {
            return;
        }
        this.showingNormalBG = true;
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{this.secondaryBGDrawable, this.normalBGDrawable});
        AliKj1I aliKj1I = this.binding;
        if (aliKj1I != null && (constraintLayout = aliKj1I.xINpNt2d) != null) {
            constraintLayout.setBackground(transitionDrawable);
        }
        transitionDrawable.startTransition(300);
    }

    public final RFQ3AA8 getAccessibilityManager() {
        return this.accessibilityManager;
    }

    public final com.paytm.android.chat.AAnYcst getCommunicator() {
        com.paytm.android.chat.AAnYcst aAnYcst = this.communicator;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        Intrinsics.throwUninitializedPropertyAccessException("communicator");
        return null;
    }

    public final com.paytm.android.chat.data.MY3jR getConfigStore() {
        com.paytm.android.chat.data.MY3jR mY3jR = this.configStore;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("configStore");
        return null;
    }

    public final int getPayBtnHeight() {
        return this.payBtnHeight;
    }

    public final int getPayBtnWidth() {
        return this.payBtnWidth;
    }

    public final void jAM6dcNA() {
        post(new Runnable() { // from class: m3.GU39Hcg
            @Override // java.lang.Runnable
            public final void run() {
                PayButtonView.rtsRj(this.njNibPNp);
            }
        });
    }

    @Override // android.view.View
    public void onSizeChanged(int w10, int h10, int oldw, int oldh) {
        super.onSizeChanged(w10, h10, oldw, oldh);
        if (this.autoWidthHeight) {
            this.payBtnWidth = w10;
            this.payBtnHeight = h10;
            setCTAType(this.ctaType);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (this.clickEnabled) {
            return super.onTouchEvent(event);
        }
        return true;
    }

    public final void oyaOvpOs() {
        post(new Runnable() { // from class: m3.W7Cnq5
            @Override // java.lang.Runnable
            public final void run() {
                PayButtonView.n84TFkA9(this.njNibPNp);
            }
        });
    }

    public final void sMxPLer() {
        Type type;
        ConstraintLayout constraintLayout;
        Type type2 = this.ctaType;
        if (((type2 == null || true != type2.equals(Type.PAY_BUTTON)) && ((type = this.ctaType) == null || true != type.equals(Type.INLINE_PAY_BUTTON))) || !this.showingNormalBG) {
            return;
        }
        this.showingNormalBG = false;
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{this.normalBGDrawable, this.secondaryBGDrawable});
        AliKj1I aliKj1I = this.binding;
        if (aliKj1I != null && (constraintLayout = aliKj1I.xINpNt2d) != null) {
            constraintLayout.setBackground(transitionDrawable);
        }
        transitionDrawable.startTransition(300);
    }

    public final void setAccessibilityManager(RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(rfq3aa8, "<set-?>");
        this.accessibilityManager = rfq3aa8;
    }

    public final void setCTAType(Type ctaType) {
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        Context context;
        ConstraintLayout constraintLayout3;
        ConstraintLayout constraintLayout4;
        RoboTextView roboTextView;
        ConstraintLayout constraintLayout5;
        ConstraintLayout constraintLayout6;
        ConstraintLayout constraintLayout7;
        AliKj1I aliKj1I;
        LottieAnimationView lottieAnimationView;
        RoboTextView roboTextView2;
        RoboTextView roboTextView3;
        ConstraintLayout constraintLayout8;
        ConstraintLayout constraintLayout9;
        ConstraintLayout constraintLayout10;
        RoboTextView roboTextView4;
        ImageView imageView;
        ConstraintLayout constraintLayout11;
        Context context2;
        ConstraintLayout constraintLayout12;
        ConstraintLayout constraintLayout13;
        RoboTextView roboTextView5;
        ImageView imageView2;
        ConstraintLayout constraintLayout14;
        Context context3;
        ConstraintLayout constraintLayout15;
        ConstraintLayout constraintLayout16;
        RoboTextView roboTextView6;
        RoboTextView roboTextView7;
        ImageView imageView3;
        ConstraintLayout constraintLayout17;
        ConstraintLayout constraintLayout18;
        RoboTextView roboTextView8;
        ImageView imageView4;
        ConstraintLayout constraintLayout19;
        ConstraintLayout constraintLayout20;
        ConstraintLayout constraintLayout21;
        this.ctaType = ctaType;
        AliKj1I aliKj1I2 = this.binding;
        if (aliKj1I2 != null && (constraintLayout21 = aliKj1I2.xINpNt2d) != null) {
            Bv3FS.nyeBEo(constraintLayout21);
        }
        Drawable drawableOsx7Pl0E = null;
        switch (ctaType == null ? -1 : AAnYcst.eszJ2B0a[ctaType.ordinal()]) {
            case -1:
            case 9:
                AliKj1I aliKj1I3 = this.binding;
                if (aliKj1I3 == null || (constraintLayout = aliKj1I3.xINpNt2d) == null) {
                    return;
                }
                Bv3FS.qLLw0g(constraintLayout);
                return;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                int i10 = AXWzg4r.chat_scan_cta_bg;
                uYRSwDm(this, AXWzg4r.scan_btn_v2, 0, null, 6, null);
                AliKj1I aliKj1I4 = this.binding;
                if (aliKj1I4 != null && (roboTextView = aliKj1I4.gmzPK) != null) {
                    roboTextView.setText(roboTextView.getContext().getString(LksRT6.chat_scan_qr));
                }
                RFQ3AA8 rfq3aa8 = this.accessibilityManager;
                String string = getContext().getString(LksRT6.chat_scan_qr_button);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = getContext().getString(LksRT6.chat_accessibility_txt_double_tap_to_scan_qr);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                RFQ3AA8.MY3jR.eszJ2B0a(rfq3aa8, this, string, string2, true, null, 16, null);
                AliKj1I aliKj1I5 = this.binding;
                if (aliKj1I5 != null && (constraintLayout4 = aliKj1I5.xINpNt2d) != null) {
                    constraintLayout4.setMinWidth(O5Z56VT6.aXYSYCVY(115.0f));
                }
                AliKj1I aliKj1I6 = this.binding;
                if (aliKj1I6 != null && (constraintLayout3 = aliKj1I6.xINpNt2d) != null) {
                    constraintLayout3.setMinHeight(O5Z56VT6.aXYSYCVY(36.0f));
                }
                AliKj1I aliKj1I7 = this.binding;
                if (aliKj1I7 == null || (constraintLayout2 = aliKj1I7.xINpNt2d) == null) {
                    return;
                }
                if (aliKj1I7 != null && constraintLayout2 != null && (context = constraintLayout2.getContext()) != null) {
                    drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, i10);
                }
                constraintLayout2.setBackground(drawableOsx7Pl0E);
                return;
            case 2:
            case 3:
                Pair pair = ctaType == Type.PAY_BUTTON ? new Pair(22, 22) : this.UPI_RUPEE_SIZE;
                AliKj1I aliKj1I8 = this.binding;
                if (aliKj1I8 != null && (roboTextView3 = aliKj1I8.gmzPK) != null) {
                    roboTextView3.setText(this.buttonText);
                }
                AliKj1I aliKj1I9 = this.binding;
                if (aliKj1I9 != null && (roboTextView2 = aliKj1I9.gmzPK) != null) {
                    Context context4 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    roboTextView2.setTextColor(Bv3FS.z3luKc(context4, Kc.AAnYcst.textUniversalLight));
                }
                if (this.showRupeeIcon && (aliKj1I = this.binding) != null && (lottieAnimationView = aliKj1I.vo5p9AUA) != null && !Bv3FS.rJCQt16(lottieAnimationView)) {
                    uTIfLNK0(N1vNRFSd.security_shield, Kc.AAnYcst.textUniversalLight, pair);
                }
                AliKj1I aliKj1I10 = this.binding;
                if (aliKj1I10 != null && (constraintLayout7 = aliKj1I10.xINpNt2d) != null) {
                    constraintLayout7.setBackground(this.normalBGDrawable);
                }
                RFQ3AA8 rfq3aa9 = this.accessibilityManager;
                String string3 = getContext().getString(LksRT6.chat_pay_button);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = getContext().getString(LksRT6.chat_accessibility_txt_double_tap_to_pay);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                RFQ3AA8.MY3jR.eszJ2B0a(rfq3aa9, this, string3, string4, true, null, 16, null);
                AliKj1I aliKj1I11 = this.binding;
                if (aliKj1I11 != null && (constraintLayout6 = aliKj1I11.xINpNt2d) != null) {
                    constraintLayout6.setMinWidth(this.payBtnWidth);
                }
                AliKj1I aliKj1I12 = this.binding;
                if (aliKj1I12 == null || (constraintLayout5 = aliKj1I12.xINpNt2d) == null) {
                    return;
                }
                constraintLayout5.setMinHeight(this.payBtnHeight);
                return;
            case 4:
                String strGA0EO = Bv3FS.gA0EO(getCommunicator().zDWsfFRp(getConfigStore().n84TFkA9().getLocalisedKey()));
                if (strGA0EO == null && (strGA0EO = Bv3FS.gA0EO(getConfigStore().n84TFkA9().getCtaText())) == null) {
                    strGA0EO = getContext().getString(LksRT6.chat_self_transfer);
                    Intrinsics.checkNotNullExpressionValue(strGA0EO, "getString(...)");
                }
                String str = strGA0EO;
                AliKj1I aliKj1I13 = this.binding;
                if (aliKj1I13 != null && (imageView = aliKj1I13.zYD7SXW6) != null) {
                    Bv3FS.qLLw0g(imageView);
                }
                AliKj1I aliKj1I14 = this.binding;
                if (aliKj1I14 != null && (roboTextView4 = aliKj1I14.gmzPK) != null) {
                    roboTextView4.setText(str);
                    roboTextView4.setTextColor(roboTextView4.getContext().getColor(NUIvmoc.white));
                }
                RFQ3AA8 rfq3aa10 = this.accessibilityManager;
                String string5 = getContext().getString(LksRT6.chat_accessibility_txt_double_tap_to_self_account);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                RFQ3AA8.MY3jR.eszJ2B0a(rfq3aa10, this, str, string5, true, null, 16, null);
                AliKj1I aliKj1I15 = this.binding;
                if (aliKj1I15 != null && (constraintLayout10 = aliKj1I15.xINpNt2d) != null) {
                    constraintLayout10.setMinWidth(O5Z56VT6.aXYSYCVY(115.0f));
                }
                AliKj1I aliKj1I16 = this.binding;
                if (aliKj1I16 != null && (constraintLayout9 = aliKj1I16.xINpNt2d) != null) {
                    constraintLayout9.setMinHeight(this.payBtnHeight);
                }
                AliKj1I aliKj1I17 = this.binding;
                if (aliKj1I17 == null || (constraintLayout8 = aliKj1I17.xINpNt2d) == null) {
                    return;
                }
                constraintLayout8.setBackground(this.normalBGDrawable);
                return;
            case 5:
                int i11 = AXWzg4r.chat_rounded_rectangle_stroke_sky_blue;
                AliKj1I aliKj1I18 = this.binding;
                if (aliKj1I18 != null && (imageView2 = aliKj1I18.zYD7SXW6) != null) {
                    Bv3FS.qLLw0g(imageView2);
                }
                AliKj1I aliKj1I19 = this.binding;
                if (aliKj1I19 != null && (roboTextView5 = aliKj1I19.gmzPK) != null) {
                    roboTextView5.setText(roboTextView5.getContext().getString(LksRT6.chat_module_ebd_button));
                    Context context5 = roboTextView5.getContext();
                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                    roboTextView5.setTextColor(Bv3FS.z3luKc(context5, Kc.AAnYcst.textPrimaryStrong));
                }
                RFQ3AA8 rfq3aa11 = this.accessibilityManager;
                String string6 = getContext().getString(LksRT6.chat_module_ebd_button);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                String string7 = getContext().getString(LksRT6.chat_accessibility_txt_double_tap_to_pay);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                RFQ3AA8.MY3jR.eszJ2B0a(rfq3aa11, this, string6, string7, true, null, 16, null);
                AliKj1I aliKj1I20 = this.binding;
                if (aliKj1I20 != null && (constraintLayout13 = aliKj1I20.xINpNt2d) != null) {
                    constraintLayout13.setMinWidth(O5Z56VT6.aXYSYCVY(125.0f));
                }
                AliKj1I aliKj1I21 = this.binding;
                if (aliKj1I21 != null && (constraintLayout12 = aliKj1I21.xINpNt2d) != null) {
                    constraintLayout12.setMinHeight(this.payBtnHeight);
                }
                AliKj1I aliKj1I22 = this.binding;
                if (aliKj1I22 == null || (constraintLayout11 = aliKj1I22.xINpNt2d) == null) {
                    return;
                }
                Drawable drawable = this.tertiaryBGDrawable;
                if (drawable != null) {
                    drawableOsx7Pl0E = drawable;
                } else if (aliKj1I22 != null && constraintLayout11 != null && (context2 = constraintLayout11.getContext()) != null) {
                    drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context2, i11);
                }
                constraintLayout11.setBackground(drawableOsx7Pl0E);
                return;
            case 6:
                AliKj1I aliKj1I23 = this.binding;
                if (aliKj1I23 != null && (imageView3 = aliKj1I23.zYD7SXW6) != null) {
                    Bv3FS.qLLw0g(imageView3);
                }
                int i12 = AXWzg4r.chat_rounded_rectangle_stroke_sky_blue;
                AliKj1I aliKj1I24 = this.binding;
                if (aliKj1I24 != null && (roboTextView7 = aliKj1I24.gmzPK) != null) {
                    roboTextView7.setText(this.buttonText);
                }
                AliKj1I aliKj1I25 = this.binding;
                if (aliKj1I25 != null && (roboTextView6 = aliKj1I25.gmzPK) != null) {
                    Context context6 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                    roboTextView6.setTextColor(Bv3FS.z3luKc(context6, Kc.AAnYcst.textPrimaryStrong));
                }
                RFQ3AA8 rfq3aa12 = this.accessibilityManager;
                Context context7 = getContext();
                int i13 = LksRT6.chat_send_rupee_1;
                String string8 = context7.getString(i13);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                String string9 = getContext().getString(i13);
                Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                RFQ3AA8.MY3jR.eszJ2B0a(rfq3aa12, this, string8, string9, true, null, 16, null);
                AliKj1I aliKj1I26 = this.binding;
                if (aliKj1I26 != null && (constraintLayout16 = aliKj1I26.xINpNt2d) != null) {
                    constraintLayout16.setMinWidth(this.payBtnWidth);
                }
                AliKj1I aliKj1I27 = this.binding;
                if (aliKj1I27 != null && (constraintLayout15 = aliKj1I27.xINpNt2d) != null) {
                    constraintLayout15.setMinHeight(this.payBtnHeight);
                }
                AliKj1I aliKj1I28 = this.binding;
                if (aliKj1I28 == null || (constraintLayout14 = aliKj1I28.xINpNt2d) == null) {
                    return;
                }
                Drawable drawable2 = this.tertiaryBGDrawable;
                if (drawable2 != null) {
                    drawableOsx7Pl0E = drawable2;
                } else if (aliKj1I28 != null && constraintLayout14 != null && (context3 = constraintLayout14.getContext()) != null) {
                    drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context3, i12);
                }
                constraintLayout14.setBackground(drawableOsx7Pl0E);
                return;
            case 7:
                AliKj1I aliKj1I29 = this.binding;
                if (aliKj1I29 != null && (imageView4 = aliKj1I29.zYD7SXW6) != null) {
                    Bv3FS.qLLw0g(imageView4);
                }
                AliKj1I aliKj1I30 = this.binding;
                if (aliKj1I30 != null && (roboTextView8 = aliKj1I30.gmzPK) != null) {
                    roboTextView8.setText(roboTextView8.getContext().getString(LksRT6.chat_split_bill_2));
                }
                RFQ3AA8 rfq3aa13 = this.accessibilityManager;
                String string10 = getContext().getString(LksRT6.chat_spill_bill_button);
                Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                String string11 = getContext().getString(LksRT6.chat_accessibility_txt_double_tap_to_split);
                Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                RFQ3AA8.MY3jR.eszJ2B0a(rfq3aa13, this, string10, string11, true, null, 16, null);
                AliKj1I aliKj1I31 = this.binding;
                if (aliKj1I31 != null && (constraintLayout18 = aliKj1I31.xINpNt2d) != null) {
                    constraintLayout18.setMinWidth(this.payBtnWidth);
                }
                AliKj1I aliKj1I32 = this.binding;
                if (aliKj1I32 == null || (constraintLayout17 = aliKj1I32.xINpNt2d) == null) {
                    return;
                }
                constraintLayout17.setMinHeight(this.payBtnHeight);
                return;
            case 8:
                AliKj1I aliKj1I33 = this.binding;
                if (aliKj1I33 != null && (constraintLayout20 = aliKj1I33.xINpNt2d) != null) {
                    constraintLayout20.setMinWidth(this.payBtnWidth);
                }
                AliKj1I aliKj1I34 = this.binding;
                if (aliKj1I34 == null || (constraintLayout19 = aliKj1I34.xINpNt2d) == null) {
                    return;
                }
                constraintLayout19.setMinHeight(this.payBtnHeight);
                return;
        }
    }

    public final void setCommunicator(com.paytm.android.chat.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<set-?>");
        this.communicator = aAnYcst;
    }

    public final void setConfigStore(com.paytm.android.chat.data.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        this.configStore = mY3jR;
    }

    public final void setCornerRadius(float radius) {
        ConstraintLayout constraintLayout;
        GradientDrawable gradientDrawable = new GradientDrawable();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        gradientDrawable.setColor(Bv3FS.z3luKc(context, Kc.AAnYcst.backgroundPrimaryStrong));
        gradientDrawable.setCornerRadius(radius);
        this.normalBGDrawable = gradientDrawable;
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        gradientDrawable2.setColor(Bv3FS.z3luKc(context2, Kc.AAnYcst.brandSecondaryStrong));
        gradientDrawable2.setCornerRadius(radius);
        this.secondaryBGDrawable = gradientDrawable2;
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        gradientDrawable3.setColor(Bv3FS.z3luKc(context3, Kc.AAnYcst.surface1));
        int iAXYSYCVY = O5Z56VT6.aXYSYCVY(1.0f);
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        gradientDrawable3.setStroke(iAXYSYCVY, Bv3FS.z3luKc(context4, Kc.AAnYcst.borderPrimaryStrong));
        gradientDrawable3.setCornerRadius(radius);
        this.tertiaryBGDrawable = gradientDrawable3;
        AliKj1I aliKj1I = this.binding;
        if (aliKj1I == null || (constraintLayout = aliKj1I.xINpNt2d) == null) {
            return;
        }
        constraintLayout.setBackground(this.normalBGDrawable);
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        this.clickEnabled = enabled;
    }

    public final void setFullWidthPayBtn() {
        ConstraintLayout constraintLayout;
        AliKj1I aliKj1I = this.binding;
        if (aliKj1I == null || (constraintLayout = aliKj1I.xINpNt2d) == null) {
            return;
        }
        constraintLayout.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
    }

    public final void setMinHeight(float height) {
        ConstraintLayout constraintLayout;
        int iAXYSYCVY = O5Z56VT6.aXYSYCVY(height);
        this.payBtnHeight = iAXYSYCVY;
        AliKj1I aliKj1I = this.binding;
        if (aliKj1I == null || (constraintLayout = aliKj1I.xINpNt2d) == null) {
            return;
        }
        constraintLayout.setMinHeight(iAXYSYCVY);
    }

    public final void setPayBtnHeight(int i10) {
        this.payBtnHeight = i10;
    }

    public final void setPayBtnWidth(int i10) {
        this.payBtnWidth = i10;
    }

    public final void setSecondaryBackgroundCornerRadius(float radius) {
        ConstraintLayout constraintLayout;
        GradientDrawable gradientDrawable = new GradientDrawable();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        gradientDrawable.setColor(Bv3FS.z3luKc(context, Kc.AAnYcst.backgroundPrimaryStrong));
        gradientDrawable.setCornerRadius(radius);
        this.secondaryBGDrawable = gradientDrawable;
        AliKj1I aliKj1I = this.binding;
        if (aliKj1I == null || (constraintLayout = aliKj1I.xINpNt2d) == null) {
            return;
        }
        constraintLayout.setBackground(gradientDrawable);
    }

    public final void setText(String text) {
        RoboTextView roboTextView;
        Intrinsics.checkNotNullParameter(text, "text");
        this.buttonText = text;
        AliKj1I aliKj1I = this.binding;
        if (aliKj1I == null || (roboTextView = aliKj1I.gmzPK) == null) {
            return;
        }
        roboTextView.setText(text);
    }

    public final void setTextColor(int textColor) {
        RoboTextView roboTextView;
        AliKj1I aliKj1I = this.binding;
        if (aliKj1I == null || (roboTextView = aliKj1I.gmzPK) == null) {
            return;
        }
        roboTextView.setTextColor(getContext().getColor(textColor));
    }

    public final void setTextSize(float textSize) {
        RoboTextView roboTextView;
        AliKj1I aliKj1I = this.binding;
        if (aliKj1I == null || (roboTextView = aliKj1I.gmzPK) == null) {
            return;
        }
        roboTextView.setTextSize(textSize);
    }

    public final void uTIfLNK0(int resId, int tintResId, Pair size) {
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), resId);
        if (drawableOsx7Pl0E != null) {
            Context context = getContext();
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            drawableOsx7Pl0E.setTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context, Bv3FS.egsKh(context2, tintResId)));
        } else {
            drawableOsx7Pl0E = null;
        }
        AliKj1I aliKj1I = this.binding;
        if (aliKj1I != null && (imageView3 = aliKj1I.zYD7SXW6) != null) {
            Bv3FS.nyeBEo(imageView3);
        }
        AliKj1I aliKj1I2 = this.binding;
        if (aliKj1I2 != null && (imageView2 = aliKj1I2.zYD7SXW6) != null) {
            Bv3FS.mK94T(imageView2, O5Z56VT6.aXYSYCVY(((Number) size.getFirst()).intValue()), O5Z56VT6.aXYSYCVY(((Number) size.getSecond()).intValue()));
        }
        AliKj1I aliKj1I3 = this.binding;
        if (aliKj1I3 == null || (imageView = aliKj1I3.zYD7SXW6) == null) {
            return;
        }
        imageView.setImageDrawable(drawableOsx7Pl0E);
    }

    public final void yxejkub() {
        post(new Runnable() { // from class: m3.XbU7b
            @Override // java.lang.Runnable
            public final void run() {
                PayButtonView.mTWLV(this.njNibPNp);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.clickEnabled = true;
        this.showingNormalBG = true;
        this.payBtnWidth = O5Z56VT6.aXYSYCVY(99.0f);
        this.payBtnHeight = O5Z56VT6.aXYSYCVY(36.0f);
        this.payTextSize = 14;
        this.UPI_RUPEE_SIZE = new Pair(20, 20);
        this.showRupeeIcon = true;
        this.binding = AliKj1I.eLbhX59K(LayoutInflater.from(getContext()), this, true);
        String string = getContext().getString(LksRT6.chat_module_pay);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.buttonText = string;
        this.ctaType = Type.NONE;
        N2.MY3jR.eszJ2B0a().yxejkub(this);
        this.accessibilityManager = new Q2.MY3jR();
        this.ctaTypesEligibleForShowingLoader = CollectionsKt.listOf((Object[]) new Type[]{Type.PAY_BUTTON, Type.PAY_BUTTON_BORDERED, Type.SPLIT_PAY_BUTTON, Type.INLINE_PAY_BUTTON});
        rJCQt16(attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayButtonView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.clickEnabled = true;
        this.showingNormalBG = true;
        this.payBtnWidth = O5Z56VT6.aXYSYCVY(99.0f);
        this.payBtnHeight = O5Z56VT6.aXYSYCVY(36.0f);
        this.payTextSize = 14;
        this.UPI_RUPEE_SIZE = new Pair(20, 20);
        this.showRupeeIcon = true;
        this.binding = AliKj1I.eLbhX59K(LayoutInflater.from(getContext()), this, true);
        String string = getContext().getString(LksRT6.chat_module_pay);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.buttonText = string;
        this.ctaType = Type.NONE;
        N2.MY3jR.eszJ2B0a().yxejkub(this);
        this.accessibilityManager = new Q2.MY3jR();
        this.ctaTypesEligibleForShowingLoader = CollectionsKt.listOf((Object[]) new Type[]{Type.PAY_BUTTON, Type.PAY_BUTTON_BORDERED, Type.SPLIT_PAY_BUTTON, Type.INLINE_PAY_BUTTON});
        rJCQt16(attributeSet);
    }
}

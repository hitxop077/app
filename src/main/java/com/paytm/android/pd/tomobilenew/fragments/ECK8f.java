package com.paytm.android.pd.tomobilenew.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.paytm.android.pd.tomobilenew.viewmodels.VPDNewRecents;
import com.paytm.android.pd.tomobilenew.viewmodels.VPDNewRecentsContainer;
import com.paytm.network.utils.RedirectTrail;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000W\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b*\u00015\b\u0007\u0018\u0000 A2\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001:\u0002BCB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0006J\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0006J\u000f\u0010\u0011\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0013\u0010\u0006J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0006J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u001c\u0010\u001dR\u001b\u0010\"\u001a\u00020\u00048TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001b\u0010'\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010&R+\u00100\u001a\u00020(2\u0006\u0010)\u001a\u00020(8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\f018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001b\u0010=\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010\u001f\u001a\u0004\b;\u0010<R\u001b\u0010@\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010\u001f\u001a\u0004\b?\u0010\u001a¨\u0006D"}, d2 = {"Lcom/paytm/android/pd/tomobilenew/fragments/ECK8f;", "Lcom/paytm/android/pd/base/fragment/XbU7b;", "Lcom/paytm/android/pd/databinding/N1vNRFSd;", "Lx4/MY3jR;", "Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewRecentsContainer;", "<init>", "()V", "", "nXpFZpm", "ydWkWRd", "aIDER", "yCg4C59z", "", "newQuery", "bglEEIR", "(Ljava/lang/String;)V", "yuVF0a", "l9JoL", "()Lcom/paytm/android/pd/databinding/N1vNRFSd;", "inject", "binding", "yx4qN1St", "(Lcom/paytm/android/pd/databinding/N1vNRFSd;)V", "yhZm6", "", "zLvhw", "()Z", "state", "hYBrF", "(Lx4/MY3jR;)V", "zigsCJW", "Lkotlin/Lazy;", "hTBFqFPh", "()Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewRecentsContainer;", "viewModel", "Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewRecents;", "ca3iT", "hKDYFgjB", "()Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewRecents;", "recentsViewModel", "Landroidx/compose/ui/text/input/CWlPQz9u;", "<set-?>", "bBHqyf", "Landroidx/compose/runtime/FjjWA4N;", "o5jRF", "()Landroidx/compose/ui/text/input/CWlPQz9u;", "vpxfL5", "(Landroidx/compose/ui/text/input/CWlPQz9u;)V", "searchFieldText", "Lkotlinx/coroutines/flow/ItX6BnZf;", "xnFvJEz", "Lkotlinx/coroutines/flow/ItX6BnZf;", "searchFieldTextChangeListener", "com/paytm/android/pd/tomobilenew/fragments/ECK8f$LNd998w", "cOkM2", "Lcom/paytm/android/pd/tomobilenew/fragments/ECK8f$LNd998w;", "analyticsData", "Lcom/paytm/android/pd/tomobilenew/fragments/ECK8f$AAnYcst;", "sRtu3PUY", "r3XKhbvb", "()Lcom/paytm/android/pd/tomobilenew/fragments/ECK8f$AAnYcst;", "config", "ytgMq", "jMuFaJ", "isContactIconGtmEnabled", "lw3QOa", "AAnYcst", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ECK8f extends com.paytm.android.pd.base.fragment.XbU7b<com.paytm.android.pd.databinding.N1vNRFSd, p703x4.MY3jR, VPDNewRecentsContainer> {

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int qLTwSRg = 8;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final Lazy viewModel = new androidx.lifecycle.D4KLUvX(Reflection.getOrCreateKotlinClass(VPDNewRecentsContainer.class), new com.paytm.android.pd.base.fragment.W7Cnq5(this), new com.paytm.android.pd.base.fragment.GU39Hcg(this), null, 8, null);

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final Lazy recentsViewModel = new androidx.lifecycle.D4KLUvX(Reflection.getOrCreateKotlinClass(VPDNewRecents.class), new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.QLaNltKD
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ECK8f.qi41xwp();
        }
    }, new com.paytm.android.pd.base.fragment.GU39Hcg(this), null, 8, null);

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final androidx.compose.runtime.FjjWA4N searchFieldText = AWBQ0Hz.ivfTYNl(new androidx.compose.ui.text.input.CWlPQz9u("", 0, (androidx.compose.ui.text.Kuh1mAB7) null, 6, (DefaultConstructorMarker) null), null, 2, null);

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final kotlinx.coroutines.flow.ItX6BnZf searchFieldTextChangeListener = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(o5jRF().oZ7qYn());

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final LNd998w analyticsData = new LNd998w();

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final Lazy config = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.YcaGN
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ECK8f.eeNMl(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final Lazy isContactIconGtmEnabled = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.CWlPQz9u
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(ECK8f.lJbmTkk(this.njNibPNp));
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements IJRDataModel {
        public static final int $stable = 8;
        private final p524r4.GU39Hcg filterType;
        private final p524r4.JQAVH keyboardState;
        private final p524r4.Lx1jI keyboardType;
        private final String pulseCategory;
        private final String sfUrl;
        private final String source;
        private final MPCChatSourceTracker sourceTracker;
        private final String subtitleImage;
        private final int subtitleRes;
        private final int tabIndex;
        private final int titleRes;

        public AAnYcst(String source, MPCChatSourceTracker sourceTracker, String sfUrl, p524r4.JQAVH keyboardState, p524r4.Lx1jI keyboardType, p524r4.GU39Hcg filterType, int i10, int i11, String str, int i12, String pulseCategory) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
            Intrinsics.checkNotNullParameter(sfUrl, "sfUrl");
            Intrinsics.checkNotNullParameter(keyboardState, "keyboardState");
            Intrinsics.checkNotNullParameter(keyboardType, "keyboardType");
            Intrinsics.checkNotNullParameter(filterType, "filterType");
            Intrinsics.checkNotNullParameter(pulseCategory, "pulseCategory");
            this.source = source;
            this.sourceTracker = sourceTracker;
            this.sfUrl = sfUrl;
            this.keyboardState = keyboardState;
            this.keyboardType = keyboardType;
            this.filterType = filterType;
            this.titleRes = i10;
            this.subtitleRes = i11;
            this.subtitleImage = str;
            this.tabIndex = i12;
            this.pulseCategory = pulseCategory;
        }

        public static /* synthetic */ AAnYcst copy$default(AAnYcst aAnYcst, String str, MPCChatSourceTracker mPCChatSourceTracker, String str2, p524r4.JQAVH jqavh, p524r4.Lx1jI lx1jI, p524r4.GU39Hcg gU39Hcg, int i10, int i11, String str3, int i12, String str4, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                str = aAnYcst.source;
            }
            if ((i13 & 2) != 0) {
                mPCChatSourceTracker = aAnYcst.sourceTracker;
            }
            if ((i13 & 4) != 0) {
                str2 = aAnYcst.sfUrl;
            }
            if ((i13 & 8) != 0) {
                jqavh = aAnYcst.keyboardState;
            }
            if ((i13 & 16) != 0) {
                lx1jI = aAnYcst.keyboardType;
            }
            if ((i13 & 32) != 0) {
                gU39Hcg = aAnYcst.filterType;
            }
            if ((i13 & 64) != 0) {
                i10 = aAnYcst.titleRes;
            }
            if ((i13 & 128) != 0) {
                i11 = aAnYcst.subtitleRes;
            }
            if ((i13 & 256) != 0) {
                str3 = aAnYcst.subtitleImage;
            }
            if ((i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                i12 = aAnYcst.tabIndex;
            }
            if ((i13 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                str4 = aAnYcst.pulseCategory;
            }
            int i14 = i12;
            String str5 = str4;
            int i15 = i11;
            String str6 = str3;
            p524r4.GU39Hcg gU39Hcg2 = gU39Hcg;
            int i16 = i10;
            p524r4.Lx1jI lx1jI2 = lx1jI;
            String str7 = str2;
            return aAnYcst.copy(str, mPCChatSourceTracker, str7, jqavh, lx1jI2, gU39Hcg2, i16, i15, str6, i14, str5);
        }

        public final String component1() {
            return this.source;
        }

        public final int component10() {
            return this.tabIndex;
        }

        public final String component11() {
            return this.pulseCategory;
        }

        public final MPCChatSourceTracker component2() {
            return this.sourceTracker;
        }

        public final String component3() {
            return this.sfUrl;
        }

        public final p524r4.JQAVH component4() {
            return this.keyboardState;
        }

        public final p524r4.Lx1jI component5() {
            return this.keyboardType;
        }

        public final p524r4.GU39Hcg component6() {
            return this.filterType;
        }

        public final int component7() {
            return this.titleRes;
        }

        public final int component8() {
            return this.subtitleRes;
        }

        public final String component9() {
            return this.subtitleImage;
        }

        public final AAnYcst copy(String source, MPCChatSourceTracker sourceTracker, String sfUrl, p524r4.JQAVH keyboardState, p524r4.Lx1jI keyboardType, p524r4.GU39Hcg filterType, int i10, int i11, String str, int i12, String pulseCategory) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
            Intrinsics.checkNotNullParameter(sfUrl, "sfUrl");
            Intrinsics.checkNotNullParameter(keyboardState, "keyboardState");
            Intrinsics.checkNotNullParameter(keyboardType, "keyboardType");
            Intrinsics.checkNotNullParameter(filterType, "filterType");
            Intrinsics.checkNotNullParameter(pulseCategory, "pulseCategory");
            return new AAnYcst(source, sourceTracker, sfUrl, keyboardState, keyboardType, filterType, i10, i11, str, i12, pulseCategory);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.source, aAnYcst.source) && Intrinsics.areEqual(this.sourceTracker, aAnYcst.sourceTracker) && Intrinsics.areEqual(this.sfUrl, aAnYcst.sfUrl) && this.keyboardState == aAnYcst.keyboardState && this.keyboardType == aAnYcst.keyboardType && this.filterType == aAnYcst.filterType && this.titleRes == aAnYcst.titleRes && this.subtitleRes == aAnYcst.subtitleRes && Intrinsics.areEqual(this.subtitleImage, aAnYcst.subtitleImage) && this.tabIndex == aAnYcst.tabIndex && Intrinsics.areEqual(this.pulseCategory, aAnYcst.pulseCategory);
        }

        public final p524r4.GU39Hcg getFilterType() {
            return this.filterType;
        }

        public final p524r4.JQAVH getKeyboardState() {
            return this.keyboardState;
        }

        public final p524r4.Lx1jI getKeyboardType() {
            return this.keyboardType;
        }

        public final String getPulseCategory() {
            return this.pulseCategory;
        }

        public final String getSfUrl() {
            return this.sfUrl;
        }

        public final String getSource() {
            return this.source;
        }

        public final MPCChatSourceTracker getSourceTracker() {
            return this.sourceTracker;
        }

        public final String getSubtitleImage() {
            return this.subtitleImage;
        }

        public final int getSubtitleRes() {
            return this.subtitleRes;
        }

        public final int getTabIndex() {
            return this.tabIndex;
        }

        public final int getTitleRes() {
            return this.titleRes;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((this.source.hashCode() * 31) + this.sourceTracker.hashCode()) * 31) + this.sfUrl.hashCode()) * 31) + this.keyboardState.hashCode()) * 31) + this.keyboardType.hashCode()) * 31) + this.filterType.hashCode()) * 31) + Integer.hashCode(this.titleRes)) * 31) + Integer.hashCode(this.subtitleRes)) * 31;
            String str = this.subtitleImage;
            return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.tabIndex)) * 31) + this.pulseCategory.hashCode();
        }

        public String toString() {
            return "Config(source=" + this.source + ", sourceTracker=" + this.sourceTracker + ", sfUrl=" + this.sfUrl + ", keyboardState=" + this.keyboardState + ", keyboardType=" + this.keyboardType + ", filterType=" + this.filterType + ", titleRes=" + this.titleRes + ", subtitleRes=" + this.subtitleRes + ", subtitleImage=" + this.subtitleImage + ", tabIndex=" + this.tabIndex + ", pulseCategory=" + this.pulseCategory + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public final String eszJ2B0a = G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName();

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.fragments.ECK8f$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ECK8f eszJ2B0a(AAnYcst config) {
            Intrinsics.checkNotNullParameter(config, "config");
            ECK8f eCK8f = new ECK8f();
            Bundle bundle = new Bundle();
            bundle.putSerializable("config", config);
            eCK8f.setArguments(bundle);
            return eCK8f;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            N1vNRFSd n1vNRFSd = ECK8f.this.new N1vNRFSd(continuation);
            n1vNRFSd.L$0 = obj;
            return n1vNRFSd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ECK8f.this.bglEEIR((String) this.L$0);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function2 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ ECK8f njNibPNp;

            /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.fragments.ECK8f$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public /* synthetic */ class C1119MY3jR {
                public static final /* synthetic */ int[] eszJ2B0a;

                static {
                    int[] iArr = new int[p524r4.Lx1jI.values().length];
                    try {
                        iArr[p524r4.Lx1jI.ALPHABET.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[p524r4.Lx1jI.NUMERIC.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    eszJ2B0a = iArr;
                }
            }

            public MY3jR(ECK8f eCK8f) {
                this.njNibPNp = eCK8f;
            }

            public static final Unit q1ORKN(ECK8f eCK8f) {
                eCK8f.yuVF0a();
                eCK8f.searchFieldTextChangeListener.eLbhX59K("");
                return Unit.INSTANCE;
            }

            public static final Unit qLLw0g(ECK8f eCK8f) {
                Context context = eCK8f.getContext();
                if (context != null) {
                    eCK8f.kizXFy().ivfTYNl(new G3.XbU7b(eCK8f.r3XKhbvb().getPulseCategory(), G3.LNd998w.TO_MOBILE_CONTACT_ICON_CLICKED.getValue(), eCK8f.analyticsData.eszJ2B0a(), String.valueOf(eCK8f.r3XKhbvb().getTabIndex()), null, null, null, null, null, null, p524r4.VI3TfJlk.SOURCE_CONTACT_ICON_CLICKED, null, 3056, null));
                    eCK8f.awwDYus().osx7Pl0E(context, p760z3.RFQ3AA8.eszJ2B0a().aXYSYCVY().z3luKc());
                }
                return Unit.INSTANCE;
            }

            public static final Unit rjljd6i(ECK8f eCK8f, androidx.compose.ui.text.input.CWlPQz9u newTextValue) {
                Intrinsics.checkNotNullParameter(newTextValue, "newTextValue");
                androidx.compose.ui.text.input.CWlPQz9u cWlPQz9uIvfTYNl = C3.RFQ3AA8.ivfTYNl(eCK8f.o5jRF(), newTextValue);
                eCK8f.vpxfL5(cWlPQz9uIvfTYNl);
                eCK8f.searchFieldTextChangeListener.eLbhX59K(cWlPQz9uIvfTYNl.oZ7qYn());
                return Unit.INSTANCE;
            }

            public static final Unit uTIfLNK0(ECK8f eCK8f, String vpaHandle) {
                Intrinsics.checkNotNullParameter(vpaHandle, "vpaHandle");
                eCK8f.kizXFy().ivfTYNl(new G3.XbU7b(eCK8f.r3XKhbvb().getPulseCategory(), G3.LNd998w.TO_MOBILE_REVAMP_VPA_HANDLE_CLICK.getValue(), eCK8f.analyticsData.eszJ2B0a(), String.valueOf(eCK8f.r3XKhbvb().getTabIndex()), vpaHandle, null, null, null, null, null, null, null, 4064, null));
                return Unit.INSTANCE;
            }

            public static final Unit uYRSwDm(ECK8f eCK8f, p524r4.Lx1jI type) {
                String str;
                Intrinsics.checkNotNullParameter(type, "type");
                int i10 = C1119MY3jR.eszJ2B0a[type.ordinal()];
                if (i10 == 1) {
                    str = "Alphabet_to_Numeric";
                } else {
                    if (i10 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str = "Numeric_to_Alphabet";
                }
                String str2 = str;
                eCK8f.kizXFy().ivfTYNl(new G3.XbU7b(eCK8f.r3XKhbvb().getPulseCategory(), G3.LNd998w.TO_MOBILE_REVAMP_MOBILE_KEYBOARD_SWITCH.getValue(), eCK8f.analyticsData.eszJ2B0a(), String.valueOf(eCK8f.r3XKhbvb().getTabIndex()), str2, null, null, null, null, null, eCK8f.r3XKhbvb().getFilterType() == p524r4.GU39Hcg.ALL ? "search" : eCK8f.r3XKhbvb().getSource(), null, 3040, null));
                return Unit.INSTANCE;
            }

            public static final Unit yxejkub(ECK8f eCK8f) {
                ECK8f.eLTtT(eCK8f).vo5p9AUA.setExpanded(false, true);
                eCK8f.nXpFZpm();
                return Unit.INSTANCE;
            }

            public static final Unit zPJpxWz(ECK8f eCK8f) {
                eCK8f.nXpFZpm();
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                oZ7qYn((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void oZ7qYn(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(453012516, i10, -1, "com.paytm.android.pd.tomobilenew.fragments.FPDNewRecentsContainer.afterViewCreation.<anonymous>.<anonymous> (FPDNewRecentsContainer.kt:115)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.text.input.CWlPQz9u cWlPQz9uO5jRF = this.njNibPNp.o5jRF();
                p524r4.JQAVH keyboardState = this.njNibPNp.r3XKhbvb().getKeyboardState();
                p524r4.Lx1jI keyboardType = this.njNibPNp.r3XKhbvb().getKeyboardType();
                boolean zAXYSYCVY = this.njNibPNp.awwDYus().aXYSYCVY("tmSearchBarClearCta");
                boolean z10 = this.njNibPNp.jMuFaJ() && this.njNibPNp.r3XKhbvb().getFilterType() != p524r4.GU39Hcg.CONTACTS_ONLY;
                sFMiYa.rJCQt16(-664451567);
                boolean zANB31q = sFMiYa.aNB31q(this.njNibPNp);
                final ECK8f eCK8f = this.njNibPNp;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.pd.tomobilenew.fragments.ZTkvew3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ECK8f.RFQ3AA8.MY3jR.rjljd6i(eCK8f, (androidx.compose.ui.text.input.CWlPQz9u) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                Function1 function1 = (Function1) objSgXstV;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(-664441638);
                boolean zANB31q2 = sFMiYa.aNB31q(this.njNibPNp);
                final ECK8f eCK8f2 = this.njNibPNp;
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.ZQB7k
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ECK8f.RFQ3AA8.MY3jR.q1ORKN(eCK8f2);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                }
                Function0 function0 = (Function0) objSgXstV2;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(-664435613);
                boolean zANB31q3 = sFMiYa.aNB31q(this.njNibPNp);
                final ECK8f eCK8f3 = this.njNibPNp;
                Object objSgXstV3 = sFMiYa.sgXstV();
                if (zANB31q3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.fragments.AL02fFI
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ECK8f.RFQ3AA8.MY3jR.uTIfLNK0(eCK8f3, (String) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV3);
                }
                Function1 function2 = (Function1) objSgXstV3;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(-664417134);
                boolean zANB31q4 = sFMiYa.aNB31q(this.njNibPNp);
                final ECK8f eCK8f4 = this.njNibPNp;
                Object objSgXstV4 = sFMiYa.sgXstV();
                if (zANB31q4 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.fragments.VX4rr
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ECK8f.RFQ3AA8.MY3jR.uYRSwDm(eCK8f4, (p524r4.Lx1jI) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV4);
                }
                Function1 function3 = (Function1) objSgXstV4;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(-664388122);
                boolean zANB31q5 = sFMiYa.aNB31q(this.njNibPNp);
                final ECK8f eCK8f5 = this.njNibPNp;
                Object objSgXstV5 = sFMiYa.sgXstV();
                if (zANB31q5 || objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV5 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.ZnYtB8l
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ECK8f.RFQ3AA8.MY3jR.yxejkub(eCK8f5);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV5);
                }
                Function0 function4 = (Function0) objSgXstV5;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(-664381842);
                boolean zANB31q6 = sFMiYa.aNB31q(this.njNibPNp);
                final ECK8f eCK8f6 = this.njNibPNp;
                Object objSgXstV6 = sFMiYa.sgXstV();
                if (zANB31q6 || objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV6 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.DrXCNOo9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ECK8f.RFQ3AA8.MY3jR.zPJpxWz(eCK8f6);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV6);
                }
                Function0 function5 = (Function0) objSgXstV6;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(-664345792);
                boolean zANB31q7 = sFMiYa.aNB31q(this.njNibPNp);
                final ECK8f eCK8f7 = this.njNibPNp;
                Object objSgXstV7 = sFMiYa.sgXstV();
                if (zANB31q7 || objSgXstV7 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV7 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.B7egvu
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ECK8f.RFQ3AA8.MY3jR.qLLw0g(eCK8f7);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV7);
                }
                sFMiYa.uYRSwDm();
                com.paytm.android.pd.tomobilenew.compose.ui.VaiTyLF.jAM6dcNA(mY3jR, zAXYSYCVY, cWlPQz9uO5jRF, keyboardState, keyboardType, null, function1, function0, function2, function3, function4, function5, z10, (Function0) objSgXstV7, 0, sFMiYa, 6, 0, 16416);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        public RFQ3AA8() {
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1679109097, i10, -1, "com.paytm.android.pd.tomobilenew.fragments.FPDNewRecentsContainer.afterViewCreation.<anonymous> (FPDNewRecentsContainer.kt:114)");
            }
            Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
            Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
            com.paytm.android.pd.common.compose.ZKBAd.aXYSYCVY(boolAkPTh9t.booleanValue(), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(453012516, true, new MY3jR(ECK8f.this), sFMiYa, 54), sFMiYa, 48, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ECK8f.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(100L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ECK8f.eLTtT(ECK8f.this).bBHqyf.setExpanded(false, true);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void ag50RLn1(ECK8f eCK8f) {
        ImageView backButton = ((com.paytm.android.pd.databinding.N1vNRFSd) eCK8f.nZA6mbkU()).gmzPK;
        Intrinsics.checkNotNullExpressionValue(backButton, "backButton");
        TextView expandedTitle = ((com.paytm.android.pd.databinding.N1vNRFSd) eCK8f.nZA6mbkU()).vskcqLTQ;
        Intrinsics.checkNotNullExpressionValue(expandedTitle, "expandedTitle");
        TextView expandedSubtitle = ((com.paytm.android.pd.databinding.N1vNRFSd) eCK8f.nZA6mbkU()).fdmP9GD;
        Intrinsics.checkNotNullExpressionValue(expandedSubtitle, "expandedSubtitle");
        ((com.paytm.android.pd.databinding.N1vNRFSd) eCK8f.nZA6mbkU()).vo5p9AUA.zDWsfFRp(new p494q4.MY3jR(backButton, expandedTitle, expandedSubtitle, null, null, null, 56, null));
        if (eCK8f.r3XKhbvb().getFilterType() == p524r4.GU39Hcg.RECENTS_ONLY || eCK8f.r3XKhbvb().getFilterType() == p524r4.GU39Hcg.CONTACTS_ONLY) {
            ((com.paytm.android.pd.databinding.N1vNRFSd) eCK8f.nZA6mbkU()).vo5p9AUA.setExpanded(eCK8f.r3XKhbvb().getKeyboardState() != p524r4.JQAVH.OPEN, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bglEEIR(String newQuery) {
        Object value;
        if (newQuery.length() > 0) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new XbU7b(null), 3, null);
        }
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZfCC1u7 = hKDYFgjB().getSearchQueryFlow();
        do {
            value = itX6BnZfCC1u7.getValue();
        } while (!itX6BnZfCC1u7.compareAndSet(value, StringsKt.trim((CharSequence) newQuery).toString()));
    }

    public static final androidx.core.view.HTDmd bnJzqfq(View view, androidx.core.view.HTDmd insets) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(insets, "insets");
        view.setPadding(view.getPaddingLeft(), insets.osx7Pl0E(androidx.core.view.HTDmd.VI3TfJlk.aXYSYCVY() | androidx.core.view.HTDmd.VI3TfJlk.oZ7qYn()).aXYSYCVY, view.getPaddingRight(), view.getPaddingBottom());
        return insets;
    }

    public static final /* synthetic */ com.paytm.android.pd.databinding.N1vNRFSd eLTtT(ECK8f eCK8f) {
        return (com.paytm.android.pd.databinding.N1vNRFSd) eCK8f.nZA6mbkU();
    }

    public static final AAnYcst eeNMl(ECK8f eCK8f) {
        Bundle arguments = eCK8f.getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("config") : null;
        AAnYcst aAnYcst = serializable instanceof AAnYcst ? (AAnYcst) serializable : null;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        throw new IllegalArgumentException("Startup data is required");
    }

    public static final long hmKWj3(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return StringsKt.isBlank(it2) ? 0L : 300L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean jMuFaJ() {
        return ((Boolean) this.isContactIconGtmEnabled.getValue()).booleanValue();
    }

    public static final boolean lJbmTkk(ECK8f eCK8f) {
        return eCK8f.awwDYus().rrOpSI("tmContactIcon", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final androidx.compose.ui.text.input.CWlPQz9u o5jRF() {
        return (androidx.compose.ui.text.input.CWlPQz9u) this.searchFieldText.getValue();
    }

    public static final void qCGxj(ECK8f eCK8f, View view) {
        FragmentActivity activity = eCK8f.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public static final androidx.lifecycle.PNhZ1c qi41xwp() {
        return com.paytm.android.pd.tomobilenew.viewmodels.RFQ3AA8.njNibPNp.getViewModelStore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void vpxfL5(androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u) {
        this.searchFieldText.setValue(cWlPQz9u);
    }

    private final void yCg4C59z() {
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this.searchFieldTextChangeListener;
        androidx.lifecycle.VI3TfJlk lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(kotlinx.coroutines.flow.Lx1jI.rrOpSI(kotlinx.coroutines.flow.Lx1jI.mTWLV(androidx.lifecycle.JQAVH.eszJ2B0a(itX6BnZf, lifecycle, androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED), new Function1() { // from class: com.paytm.android.pd.tomobilenew.fragments.Kuh1mAB7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Long.valueOf(ECK8f.hmKWj3((String) obj));
            }
        }), new N1vNRFSd(null)), androidx.lifecycle.IMpOqqn.eszJ2B0a(this));
    }

    private final void ydWkWRd() {
        ((com.paytm.android.pd.databinding.N1vNRFSd) nZA6mbkU()).vskcqLTQ.post(new Runnable() { // from class: com.paytm.android.pd.tomobilenew.fragments.O0DWnU
            @Override // java.lang.Runnable
            public final void run() {
                ECK8f.ag50RLn1(this.njNibPNp);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void yuVF0a() {
        vpxfL5(new androidx.compose.ui.text.input.CWlPQz9u("", 0L, (androidx.compose.ui.text.Kuh1mAB7) null, 6, (DefaultConstructorMarker) null));
    }

    public final void aIDER() {
        GAJbYy gAJbYyEszJ2B0a = GAJbYy.INSTANCE.eszJ2B0a(r3XKhbvb().getSfUrl());
        UvR31Td uvR31TdEszJ2B0a = UvR31Td.INSTANCE.eszJ2B0a(new p524r4.VI3TfJlk(com.paytm.android.pd.tomobilenew.viewmodels.RFQ3AA8.njNibPNp.aXYSYCVY(), r3XKhbvb().getPulseCategory(), r3XKhbvb().getTabIndex(), G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), r3XKhbvb().getFilterType() == p524r4.GU39Hcg.CONTACTS_ONLY ? r4.VI3TfJlk.AAnYcst.ONLY_CONTACTS : r4.VI3TfJlk.AAnYcst.ONLY_RECENTS, r3XKhbvb().getFilterType() == p524r4.GU39Hcg.ALL ? "search" : r3XKhbvb().getSource(), eYV4OT().vY04b(), false, r3XKhbvb().getSourceTracker(), false, false, r3XKhbvb().getSource(), false, 5760, null));
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        androidx.fragment.app.UvR31Td uvR31TdRtsRj = childFragmentManager.rtsRj();
        uvR31TdRtsRj.n84TFkA9(((com.paytm.android.pd.databinding.N1vNRFSd) nZA6mbkU()).dNE3s.getId(), gAJbYyEszJ2B0a, "fragFS");
        uvR31TdRtsRj.n84TFkA9(((com.paytm.android.pd.databinding.N1vNRFSd) nZA6mbkU()).pz7TsV.getId(), uvR31TdEszJ2B0a, "fragRecent");
        uvR31TdRtsRj.qLLw0g();
    }

    public final VPDNewRecents hKDYFgjB() {
        return (VPDNewRecents) this.recentsViewModel.getValue();
    }

    @Override // com.paytm.android.pd.base.fragment.XbU7b
    /* JADX INFO: renamed from: hTBFqFPh, reason: merged with bridge method [inline-methods] */
    public VPDNewRecentsContainer eYV4OT() {
        return (VPDNewRecentsContainer) this.viewModel.getValue();
    }

    public void hYBrF(p703x4.MY3jR state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // com.paytm.android.pd.base.fragment.XbU7b
    public void inject() {
        p760z3.RFQ3AA8.eszJ2B0a().d3penA(this);
    }

    @Override // com.paytm.android.pd.base.fragment.XbU7b
    public /* bridge */ /* synthetic */ void k5jtefQd(B3.MY3jR mY3jR) {
        android.support.v4.media.MY3jR.eszJ2B0a(mY3jR);
        hYBrF(null);
    }

    @Override // com.paytm.android.pd.base.fragment.XbU7b
    /* JADX INFO: renamed from: l9JoL, reason: merged with bridge method [inline-methods] */
    public com.paytm.android.pd.databinding.N1vNRFSd sxFvHXY() {
        com.paytm.android.pd.databinding.N1vNRFSd n1vNRFSdELbhX59K = com.paytm.android.pd.databinding.N1vNRFSd.eLbhX59K(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdELbhX59K, "inflate(...)");
        return n1vNRFSdELbhX59K;
    }

    public final void nXpFZpm() {
        kizXFy().ivfTYNl(new G3.XbU7b(r3XKhbvb().getPulseCategory(), G3.LNd998w.TO_MOBILE_REVAMP_MOBILE_SEARCH_BAR_CLICK.getValue(), this.analyticsData.eszJ2B0a(), String.valueOf(r3XKhbvb().getTabIndex()), null, null, null, null, null, null, r3XKhbvb().getFilterType() == p524r4.GU39Hcg.ALL ? "search" : r3XKhbvb().getSource(), null, 3056, null));
    }

    public final AAnYcst r3XKhbvb() {
        return (AAnYcst) this.config.getValue();
    }

    @Override // com.paytm.android.pd.base.fragment.XbU7b
    public void yhZm6() {
        ((com.paytm.android.pd.databinding.N1vNRFSd) nZA6mbkU()).ca3iT.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1679109097, true, new RFQ3AA8()));
        yCg4C59z();
        ydWkWRd();
        aIDER();
    }

    @Override // com.paytm.android.pd.base.fragment.XbU7b
    /* JADX INFO: renamed from: yx4qN1St, reason: merged with bridge method [inline-methods] */
    public void cHqesYC(com.paytm.android.pd.databinding.N1vNRFSd binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        androidx.core.view.B7egvu.oG3PNj(binding.vo5p9AUA, new androidx.core.view.RNKsLmd() { // from class: com.paytm.android.pd.tomobilenew.fragments.BgOcqi
            @Override // androidx.core.view.RNKsLmd
            public final androidx.core.view.HTDmd onApplyWindowInsets(View view, androidx.core.view.HTDmd hTDmd) {
                return ECK8f.bnJzqfq(view, hTDmd);
            }
        });
        binding.vskcqLTQ.setText(r3XKhbvb().getTitleRes());
        binding.fdmP9GD.setText(r3XKhbvb().getSubtitleRes());
        binding.fdmP9GD.setVisibility(8);
        binding.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.pd.tomobilenew.fragments.FsJiNjAN
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ECK8f.qCGxj(this.njNibPNp, view);
            }
        });
        ImageView poweredByUpiLogo = binding.zigsCJW;
        Intrinsics.checkNotNullExpressionValue(poweredByUpiLogo, "poweredByUpiLogo");
        Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
        Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
        p373m4.RFQ3AA8.eszJ2B0a(poweredByUpiLogo, boolAkPTh9t.booleanValue());
    }

    public final boolean zLvhw() {
        kizXFy().ivfTYNl(new G3.XbU7b(r3XKhbvb().getPulseCategory(), G3.LNd998w.TO_MOBILE_REVAMP_BACK_BUTTON_CLICK.getValue(), this.analyticsData.eszJ2B0a(), String.valueOf(r3XKhbvb().getTabIndex()), null, null, null, null, null, null, r3XKhbvb().getFilterType() == p524r4.GU39Hcg.ALL ? "search" : r3XKhbvb().getSource(), null, 3056, null));
        return false;
    }
}

package com.paytm.android.pd.tomobilenew.fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.appbar.AppBarLayout;
import com.paytm.android.pd.tomobile.entity.ContactDetail;
import com.paytm.android.pd.tomobilenew.viewmodels.VPDNewRecents;
import com.paytm.android.pd.tomobilenew.viewmodels.VPDNewSearchSheet;
import com.paytm.network.CJRCommonNetworkCall;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.pd.MPDSearchConfig;
import p554s4.ContactDetails;
import p554s4.CustIdDetails;
import p554s4.MidDetails;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 i2\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u0005:\u0001jB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0007J\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0007J\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0007J\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0007J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u0007J\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u0007J\u000f\u0010\u001b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001d\u0010\u0007J\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b&\u0010!J\u0017\u0010'\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b'\u0010!J\u0017\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u0002H\u0014¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\nH\u0016¢\u0006\u0004\b+\u0010\u0007J\r\u0010-\u001a\u00020,¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\n2\u0006\u0010/\u001a\u00020\u0003H\u0014¢\u0006\u0004\b0\u00101R\u001b\u00106\u001a\u00020\u00048TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001b\u0010;\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00103\u001a\u0004\b9\u0010:R+\u0010D\u001a\u00020<2\u0006\u0010=\u001a\u00020<8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR+\u0010L\u001a\u00020E2\u0006\u0010=\u001a\u00020E8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020\r0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001b\u0010U\u001a\u00020Q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u00103\u001a\u0004\bS\u0010TR\u001b\u0010X\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u00103\u001a\u0004\bW\u0010.R\u001b\u0010[\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u00103\u001a\u0004\bZ\u0010.R\u001b\u0010^\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u00103\u001a\u0004\b]\u0010.R\u001b\u0010c\u001a\u00020_8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b`\u00103\u001a\u0004\ba\u0010bR\u001b\u0010h\u001a\u00020d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\be\u00103\u001a\u0004\bf\u0010g¨\u0006k"}, d2 = {"Lcom/paytm/android/pd/tomobilenew/fragments/BcXKTU;", "Lcom/paytm/android/pd/base/fragment/XbU7b;", "Lcom/paytm/android/pd/databinding/XbU7b;", "Lx4/RFQ3AA8;", "Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewSearchSheet;", "Lcom/paytm/android/pd/tomobile/fragments/N1vNRFSd;", "<init>", "()V", "Ls4/O5Z56VT6;", "result", "", "hTBFqFPh", "(Ls4/O5Z56VT6;)V", "", "customMessage", "flowName", "ot8ywK", "(Ljava/lang/String;Ljava/lang/String;)V", "gqSXcI", "bdisc7a", "hKDYFgjB", "k3ZBqHt3", "newQuery", "qxaeMne0", "(Ljava/lang/String;)V", "o5jRF", "pI1P8L2", "hmKWj3", "()Lcom/paytm/android/pd/databinding/XbU7b;", "inject", "Lcom/paytm/android/pd/tomobile/entity/AAnYcst;", p497q7.SFMiYa.CONTACT_MSG, "nTsRtF9", "(Lcom/paytm/android/pd/tomobile/entity/AAnYcst;)V", "Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;", "channel", "tV9jQB5", "(Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;)V", "pjLCAo", "xaBTL6e", "binding", "hYBrF", "(Lcom/paytm/android/pd/databinding/XbU7b;)V", "yhZm6", "", "qi41xwp", "()Z", "state", "xpUQKT", "(Lx4/RFQ3AA8;)V", "zigsCJW", "Lkotlin/Lazy;", "bglEEIR", "()Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewSearchSheet;", "viewModel", "Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewRecents;", "ca3iT", "yx4qN1St", "()Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewRecents;", "recentsViewModel", "Landroidx/compose/ui/text/input/CWlPQz9u;", "<set-?>", "bBHqyf", "Landroidx/compose/runtime/FjjWA4N;", "qCGxj", "()Landroidx/compose/ui/text/input/CWlPQz9u;", "yhHcx", "(Landroidx/compose/ui/text/input/CWlPQz9u;)V", "searchFieldText", "", "xnFvJEz", "Landroidx/compose/runtime/BcXKTU;", "yCg4C59z", "()F", "gVPJ4", "(F)V", "toolbarProgress", "Lkotlinx/coroutines/flow/ItX6BnZf;", "cOkM2", "Lkotlinx/coroutines/flow/ItX6BnZf;", "searchFieldTextChangeListener", "Lnet/one97/paytm/common/entity/pd/MPDSearchConfig;", "sRtu3PUY", "bnJzqfq", "()Lnet/one97/paytm/common/entity/pd/MPDSearchConfig;", "searchContainerConfig", "ytgMq", "ag50RLn1", "isLaunchedForResult", "lw3QOa", "lJbmTkk", "showContactIcon", "qLTwSRg", "zLvhw", "contactsEnabled", "Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;", "kEFka3", "nXpFZpm", "()Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;", "sourceTracker", "Lr4/VI3TfJlk;", "nhkrxQ", "jMuFaJ", "()Lr4/VI3TfJlk;", "searchListConfig", "gzG2nSGx", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BcXKTU extends com.paytm.android.pd.base.fragment.XbU7b<com.paytm.android.pd.databinding.XbU7b, p703x4.RFQ3AA8, VPDNewSearchSheet> implements com.paytm.android.pd.tomobile.fragments.N1vNRFSd {

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int aunfN = 8;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final Lazy viewModel = new androidx.lifecycle.D4KLUvX(Reflection.getOrCreateKotlinClass(VPDNewSearchSheet.class), new com.paytm.android.pd.base.fragment.W7Cnq5(this), new com.paytm.android.pd.base.fragment.GU39Hcg(this), null, 8, null);

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final Lazy recentsViewModel = new androidx.lifecycle.D4KLUvX(Reflection.getOrCreateKotlinClass(VPDNewRecents.class), new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.IJQvNt
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BcXKTU.m4NIP(this.njNibPNp);
        }
    }, new com.paytm.android.pd.base.fragment.GU39Hcg(this), null, 8, null);

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final androidx.compose.runtime.FjjWA4N searchFieldText = AWBQ0Hz.ivfTYNl(new androidx.compose.ui.text.input.CWlPQz9u("", 0, (androidx.compose.ui.text.Kuh1mAB7) null, 6, (DefaultConstructorMarker) null), null, 2, null);

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final androidx.compose.runtime.BcXKTU toolbarProgress = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(1.0f);

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final kotlinx.coroutines.flow.ItX6BnZf searchFieldTextChangeListener = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(qCGxj().oZ7qYn());

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final Lazy searchContainerConfig = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.D4KLUvX
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BcXKTU.hjl7J(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final Lazy isLaunchedForResult = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.KpPYc30
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(BcXKTU.s6YWl(this.njNibPNp));
        }
    });

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final Lazy showContactIcon = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.FtRxP0tp
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(BcXKTU.mCGnzV2j(this.njNibPNp));
        }
    });

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final Lazy contactsEnabled = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.PNhZ1c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(BcXKTU.l9JoL(this.njNibPNp));
        }
    });

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final Lazy sourceTracker = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.VaiTyLF
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BcXKTU.oc8Tbfa(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public final Lazy searchListConfig = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.ROakya
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BcXKTU.fXhhr6w(this.njNibPNp);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ BcXKTU njNibPNp;

            /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.fragments.BcXKTU$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public /* synthetic */ class C1118MY3jR {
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

            public MY3jR(BcXKTU bcXKTU) {
                this.njNibPNp = bcXKTU;
            }

            public static final Unit q1ORKN(BcXKTU bcXKTU) {
                bcXKTU.o5jRF();
                bcXKTU.searchFieldTextChangeListener.eLbhX59K("");
                return Unit.INSTANCE;
            }

            public static final Unit qLLw0g(BcXKTU bcXKTU) {
                FragmentActivity activity = bcXKTU.getActivity();
                if (activity != null) {
                    bcXKTU.kizXFy().ivfTYNl(new G3.XbU7b(bcXKTU.bnJzqfq().getCategory(), G3.LNd998w.TO_MOBILE_CONTACT_ICON_CLICKED.getValue(), bcXKTU.bnJzqfq().getScreenName(), "-1", null, null, null, null, null, null, p524r4.VI3TfJlk.SOURCE_CONTACT_ICON_CLICKED, null, 3056, null));
                    bcXKTU.awwDYus().osx7Pl0E(activity, p760z3.RFQ3AA8.eszJ2B0a().aXYSYCVY().z3luKc());
                }
                return Unit.INSTANCE;
            }

            public static final Unit rjljd6i(BcXKTU bcXKTU, androidx.compose.ui.text.input.CWlPQz9u newTextValue) {
                Intrinsics.checkNotNullParameter(newTextValue, "newTextValue");
                androidx.compose.ui.text.input.CWlPQz9u cWlPQz9uIvfTYNl = C3.RFQ3AA8.ivfTYNl(bcXKTU.qCGxj(), newTextValue);
                bcXKTU.yhHcx(cWlPQz9uIvfTYNl);
                bcXKTU.searchFieldTextChangeListener.eLbhX59K(cWlPQz9uIvfTYNl.oZ7qYn());
                return Unit.INSTANCE;
            }

            public static final Unit uTIfLNK0(BcXKTU bcXKTU, String vpaHandle) {
                Intrinsics.checkNotNullParameter(vpaHandle, "vpaHandle");
                bcXKTU.kizXFy().ivfTYNl(new G3.XbU7b(bcXKTU.bnJzqfq().getCategory(), G3.LNd998w.TO_MOBILE_REVAMP_VPA_HANDLE_CLICK.getValue(), bcXKTU.bnJzqfq().getScreenName(), "-1", vpaHandle, null, null, null, null, null, null, null, 4064, null));
                return Unit.INSTANCE;
            }

            public static final Unit uYRSwDm(BcXKTU bcXKTU, p524r4.Lx1jI type) {
                String str;
                Intrinsics.checkNotNullParameter(type, "type");
                int i10 = C1118MY3jR.eszJ2B0a[type.ordinal()];
                if (i10 == 1) {
                    str = "Alphabet_to_Numeric";
                } else {
                    if (i10 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str = "Numeric_to_Alphabet";
                }
                String str2 = str;
                bcXKTU.kizXFy().ivfTYNl(new G3.XbU7b(bcXKTU.bnJzqfq().getCategory(), G3.LNd998w.TO_MOBILE_REVAMP_MOBILE_KEYBOARD_SWITCH.getValue(), bcXKTU.bnJzqfq().getScreenName(), "-1", str2, null, null, null, null, null, bcXKTU.bnJzqfq().getDeeplinkSource(), null, 3040, null));
                return Unit.INSTANCE;
            }

            public static final Unit yxejkub(BcXKTU bcXKTU) {
                BcXKTU.bbm3Ae8Q(bcXKTU).vo5p9AUA.setExpanded(false, true);
                bcXKTU.gqSXcI();
                return Unit.INSTANCE;
            }

            public static final Unit zPJpxWz(BcXKTU bcXKTU) {
                bcXKTU.gqSXcI();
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
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1665004524, i10, -1, "com.paytm.android.pd.tomobilenew.fragments.FPDNewSearchSheet.afterViewCreation.<anonymous>.<anonymous> (FPDNewSearchSheet.kt:315)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.text.input.CWlPQz9u cWlPQz9uQCGxj = this.njNibPNp.qCGxj();
                p524r4.JQAVH jqavh = p524r4.JQAVH.OPEN;
                p524r4.Lx1jI lx1jI = p524r4.Lx1jI.ALPHABET;
                String searchHintText = this.njNibPNp.bnJzqfq().getSearchHintText();
                boolean zAXYSYCVY = this.njNibPNp.awwDYus().aXYSYCVY("tmSearchBarClearCta");
                boolean zLJbmTkk = this.njNibPNp.lJbmTkk();
                sFMiYa.rJCQt16(-321320475);
                boolean zANB31q = sFMiYa.aNB31q(this.njNibPNp);
                final BcXKTU bcXKTU = this.njNibPNp;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.pd.tomobilenew.fragments.AjKBk
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BcXKTU.AAnYcst.MY3jR.rjljd6i(bcXKTU, (androidx.compose.ui.text.input.CWlPQz9u) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                Function1 function1 = (Function1) objSgXstV;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(-321310546);
                boolean zANB31q2 = sFMiYa.aNB31q(this.njNibPNp);
                final BcXKTU bcXKTU2 = this.njNibPNp;
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.Wg91SLQ
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BcXKTU.AAnYcst.MY3jR.q1ORKN(bcXKTU2);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                }
                Function0 function0 = (Function0) objSgXstV2;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(-321304486);
                boolean zANB31q3 = sFMiYa.aNB31q(this.njNibPNp);
                final BcXKTU bcXKTU3 = this.njNibPNp;
                Object objSgXstV3 = sFMiYa.sgXstV();
                if (zANB31q3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.fragments.ZIAa4n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BcXKTU.AAnYcst.MY3jR.uTIfLNK0(bcXKTU3, (String) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV3);
                }
                Function1 function2 = (Function1) objSgXstV3;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(-321284929);
                boolean zANB31q4 = sFMiYa.aNB31q(this.njNibPNp);
                final BcXKTU bcXKTU4 = this.njNibPNp;
                Object objSgXstV4 = sFMiYa.sgXstV();
                if (zANB31q4 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.fragments.FjjWA4N
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BcXKTU.AAnYcst.MY3jR.uYRSwDm(bcXKTU4, (p524r4.Lx1jI) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV4);
                }
                Function1 function3 = (Function1) objSgXstV4;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(-321256134);
                boolean zANB31q5 = sFMiYa.aNB31q(this.njNibPNp);
                final BcXKTU bcXKTU5 = this.njNibPNp;
                Object objSgXstV5 = sFMiYa.sgXstV();
                if (zANB31q5 || objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV5 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.Ctz0A
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BcXKTU.AAnYcst.MY3jR.yxejkub(bcXKTU5);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV5);
                }
                Function0 function4 = (Function0) objSgXstV5;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(-321250252);
                boolean zANB31q6 = sFMiYa.aNB31q(this.njNibPNp);
                final BcXKTU bcXKTU6 = this.njNibPNp;
                Object objSgXstV6 = sFMiYa.sgXstV();
                if (zANB31q6 || objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV6 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.OhhnIqrf
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BcXKTU.AAnYcst.MY3jR.zPJpxWz(bcXKTU6);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV6);
                }
                Function0 function5 = (Function0) objSgXstV6;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(-321234088);
                boolean zANB31q7 = sFMiYa.aNB31q(this.njNibPNp);
                final BcXKTU bcXKTU7 = this.njNibPNp;
                Object objSgXstV7 = sFMiYa.sgXstV();
                if (zANB31q7 || objSgXstV7 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV7 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.MCUSO
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BcXKTU.AAnYcst.MY3jR.qLLw0g(bcXKTU7);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV7);
                }
                sFMiYa.uYRSwDm();
                com.paytm.android.pd.tomobilenew.compose.ui.VaiTyLF.jAM6dcNA(mY3jR, zAXYSYCVY, cWlPQz9uQCGxj, jqavh, lx1jI, searchHintText, function1, function0, function2, function3, function4, function5, zLJbmTkk, (Function0) objSgXstV7, 0, sFMiYa, 27654, 0, p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        public AAnYcst() {
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(92092359, i10, -1, "com.paytm.android.pd.tomobilenew.fragments.FPDNewSearchSheet.afterViewCreation.<anonymous> (FPDNewSearchSheet.kt:314)");
            }
            Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
            Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
            com.paytm.android.pd.common.compose.ZKBAd.aXYSYCVY(boolAkPTh9t.booleanValue(), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1665004524, true, new MY3jR(BcXKTU.this), sFMiYa, 54), sFMiYa, 48, 0);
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
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BcXKTU.this.new LNd998w(continuation);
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
            BcXKTU.bbm3Ae8Q(BcXKTU.this).dNE3s.setExpanded(false, true);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.fragments.BcXKTU$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BcXKTU eszJ2B0a(MPDSearchConfig searchContainerConfig, boolean z10, boolean z11, boolean z12) {
            Intrinsics.checkNotNullParameter(searchContainerConfig, "searchContainerConfig");
            BcXKTU bcXKTU = new BcXKTU();
            Bundle bundle = new Bundle();
            bundle.putSerializable("search_container_config", searchContainerConfig);
            bundle.putBoolean("is_launched_for_result", z10);
            bundle.putBoolean("arg_show_contact_icon", z11);
            bundle.putBoolean("arg_contacts_enabled", z12);
            bcXKTU.setArguments(bundle);
            return bcXKTU;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Function2 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ BcXKTU njNibPNp;

            public MY3jR(BcXKTU bcXKTU) {
                this.njNibPNp = bcXKTU;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit ivfTYNl() {
                return Unit.INSTANCE;
            }

            public static final Unit zDWsfFRp(BcXKTU bcXKTU) {
                FragmentActivity activity = bcXKTU.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
                return Unit.INSTANCE;
            }

            public final void eLbhX59K(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-341974990, i10, -1, "com.paytm.android.pd.tomobilenew.fragments.FPDNewSearchSheet.setupCollapsingToolbar.<anonymous>.<anonymous> (FPDNewSearchSheet.kt:435)");
                }
                String headerTitle = this.njNibPNp.bnJzqfq().getHeaderTitle();
                sFMiYa.rJCQt16(-1735318797);
                if (headerTitle == null) {
                    headerTitle = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_new_search_default_title, sFMiYa, 0);
                }
                String str = headerTitle;
                sFMiYa.uYRSwDm();
                float fYCg4C59z = this.njNibPNp.yCg4C59z();
                float f10 = ANa7XE.eszJ2B0a;
                float f11 = ANa7XE.aXYSYCVY;
                String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_new_tomobile_back_desc, sFMiYa, 0);
                float f12 = ANa7XE.eszJ2B0a;
                float fELbhX59K = fxz8mb.HicDZW.eLbhX59K(fxz8mb.GU39Hcg.qLLw0g(ANa7XE.eszJ2B0a - ANa7XE.aXYSYCVY), fxz8mb.GU39Hcg.qLLw0g(0), this.njNibPNp.yCg4C59z());
                sFMiYa.rJCQt16(-1735303167);
                boolean zANB31q = sFMiYa.aNB31q(this.njNibPNp);
                final BcXKTU bcXKTU = this.njNibPNp;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.HUwff
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BcXKTU.N1vNRFSd.MY3jR.zDWsfFRp(bcXKTU);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                Function0 function0 = (Function0) objSgXstV;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(-1735297208);
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.LzHtV
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BcXKTU.N1vNRFSd.MY3jR.ivfTYNl();
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                }
                sFMiYa.uYRSwDm();
                com.paytm.android.pd.common.compose.NUIvmoc.rjljd6i(null, fYCg4C59z, f10, f11, null, str, false, function0, (Function0) objSgXstV2, "searchSheetHeader", "searchSheetBackIcon", strAXYSYCVY, "", "", fELbhX59K, f12, sFMiYa, 907570560, 200070, 1);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eLbhX59K((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        public N1vNRFSd() {
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1368984671, i10, -1, "com.paytm.android.pd.tomobilenew.fragments.FPDNewSearchSheet.setupCollapsingToolbar.<anonymous> (FPDNewSearchSheet.kt:434)");
            }
            Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
            Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
            com.paytm.android.pd.common.compose.ZKBAd.aXYSYCVY(boolAkPTh9t.booleanValue(), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-341974990, true, new MY3jR(BcXKTU.this), sFMiYa, 54), sFMiYa, 48, 0);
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
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = BcXKTU.this.new RFQ3AA8(continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BcXKTU.this.qxaeMne0((String) this.L$0);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static /* synthetic */ void aI4k8(BcXKTU bcXKTU, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "CreateReminderSelectionError";
        }
        bcXKTU.ot8ywK(str, str2);
    }

    private final boolean ag50RLn1() {
        return ((Boolean) this.isLaunchedForResult.getValue()).booleanValue();
    }

    public static final /* synthetic */ com.paytm.android.pd.databinding.XbU7b bbm3Ae8Q(BcXKTU bcXKTU) {
        return (com.paytm.android.pd.databinding.XbU7b) bcXKTU.nZA6mbkU();
    }

    private final void bdisc7a() {
        ((com.paytm.android.pd.databinding.XbU7b) nZA6mbkU()).vo5p9AUA.zDWsfFRp(new AppBarLayout.N1vNRFSd() { // from class: com.paytm.android.pd.tomobilenew.fragments.Q5YIo
            @Override // com.google.android.material.appbar.AppBarLayout.AAnYcst
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i10) {
                BcXKTU.fHcjTPEy(this.njNibPNp, appBarLayout, i10);
            }
        });
        ((com.paytm.android.pd.databinding.XbU7b) nZA6mbkU()).i2VlO.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1368984671, true, new N1vNRFSd()));
        ((com.paytm.android.pd.databinding.XbU7b) nZA6mbkU()).vo5p9AUA.setExpanded(false, true);
    }

    public static final void fHcjTPEy(BcXKTU bcXKTU, AppBarLayout appBarLayout, int i10) {
        int totalScrollRange = appBarLayout.getTotalScrollRange();
        bcXKTU.gVPJ4(totalScrollRange != 0 ? RangesKt.coerceIn((i10 / totalScrollRange) + 1.0f, 0.0f, 1.0f) : 1.0f);
    }

    public static final p524r4.VI3TfJlk fXhhr6w(BcXKTU bcXKTU) {
        return new p524r4.VI3TfJlk(com.paytm.android.pd.tomobilenew.viewmodels.N1vNRFSd.DEFAULT, bcXKTU.bnJzqfq().getCategory(), -1, bcXKTU.bnJzqfq().getScreenName(), r4.VI3TfJlk.AAnYcst.ALL, "search", bcXKTU.bnJzqfq().getCustomTypes(), false, bcXKTU.nXpFZpm(), bcXKTU.ag50RLn1(), !bcXKTU.bnJzqfq().isFromChat(), null, bcXKTU.zLvhw(), 2176, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void gqSXcI() {
        kizXFy().ivfTYNl(new G3.XbU7b(bnJzqfq().getCategory(), G3.LNd998w.TO_MOBILE_REVAMP_MOBILE_SEARCH_BAR_CLICK.getValue(), bnJzqfq().getScreenName(), "-1", null, null, null, null, null, null, bnJzqfq().getDeeplinkSource(), null, 3056, null));
    }

    private final void hKDYFgjB() {
        GAJbYy.Companion mY3jR = GAJbYy.INSTANCE;
        String sfUrl = bnJzqfq().getSfUrl();
        if (sfUrl == null) {
            sfUrl = "";
        }
        GAJbYy gAJbYyEszJ2B0a = mY3jR.eszJ2B0a(sfUrl);
        UvR31Td uvR31TdEszJ2B0a = UvR31Td.INSTANCE.eszJ2B0a(jMuFaJ());
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        androidx.fragment.app.UvR31Td uvR31TdRtsRj = childFragmentManager.rtsRj();
        uvR31TdRtsRj.n84TFkA9(((com.paytm.android.pd.databinding.XbU7b) nZA6mbkU()).xINpNt2d.getId(), gAJbYyEszJ2B0a, "fragSF");
        uvR31TdRtsRj.n84TFkA9(((com.paytm.android.pd.databinding.XbU7b) nZA6mbkU()).zYD7SXW6.getId(), uvR31TdEszJ2B0a, "FPDNewRecents");
        uvR31TdRtsRj.qLLw0g();
    }

    public static final MPDSearchConfig hjl7J(BcXKTU bcXKTU) {
        Bundle arguments = bcXKTU.getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("search_container_config") : null;
        MPDSearchConfig mPDSearchConfig = serializable instanceof MPDSearchConfig ? (MPDSearchConfig) serializable : null;
        if (mPDSearchConfig != null) {
            return mPDSearchConfig;
        }
        throw new IllegalArgumentException("Search container config is required");
    }

    private final p524r4.VI3TfJlk jMuFaJ() {
        return (p524r4.VI3TfJlk) this.searchListConfig.getValue();
    }

    private final void k3ZBqHt3() {
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this.searchFieldTextChangeListener;
        androidx.lifecycle.VI3TfJlk lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(kotlinx.coroutines.flow.Lx1jI.rrOpSI(kotlinx.coroutines.flow.Lx1jI.mTWLV(androidx.lifecycle.JQAVH.eszJ2B0a(itX6BnZf, lifecycle, androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED), new Function1() { // from class: com.paytm.android.pd.tomobilenew.fragments.CPitRVD
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Long.valueOf(BcXKTU.oUtADv((String) obj));
            }
        }), new RFQ3AA8(null)), androidx.lifecycle.IMpOqqn.eszJ2B0a(this));
    }

    public static final boolean l9JoL(BcXKTU bcXKTU) {
        Bundle arguments = bcXKTU.getArguments();
        if (arguments != null) {
            return arguments.getBoolean("arg_contacts_enabled", true);
        }
        return true;
    }

    public static final androidx.lifecycle.PNhZ1c m4NIP(BcXKTU bcXKTU) {
        return bcXKTU.requireActivity().getViewModelStore();
    }

    public static final boolean mCGnzV2j(BcXKTU bcXKTU) {
        Bundle arguments = bcXKTU.getArguments();
        if (arguments != null) {
            return arguments.getBoolean("arg_show_contact_icon", true);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o5jRF() {
        yhHcx(new androidx.compose.ui.text.input.CWlPQz9u("", 0L, (androidx.compose.ui.text.Kuh1mAB7) null, 6, (DefaultConstructorMarker) null));
    }

    public static final long oUtADv(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return StringsKt.isBlank(it2) ? 0L : 300L;
    }

    public static final MPCChatSourceTracker oc8Tbfa(BcXKTU bcXKTU) {
        MPCChatSourceTracker source = bcXKTU.bnJzqfq().getSource();
        return source == null ? new MPCChatSourceTracker(bcXKTU.bnJzqfq().getScreenName(), CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY, null, null, 12, null) : source;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final androidx.compose.ui.text.input.CWlPQz9u qCGxj() {
        return (androidx.compose.ui.text.input.CWlPQz9u) this.searchFieldText.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void qxaeMne0(String newQuery) {
        Object value;
        if (newQuery.length() > 0) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new LNd998w(null), 3, null);
        }
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZfCC1u7 = yx4qN1St().getSearchQueryFlow();
        do {
            value = itX6BnZfCC1u7.getValue();
        } while (!itX6BnZfCC1u7.compareAndSet(value, StringsKt.trim((CharSequence) newQuery).toString()));
    }

    public static final boolean s6YWl(BcXKTU bcXKTU) {
        Bundle arguments = bcXKTU.getArguments();
        if (arguments != null) {
            return arguments.getBoolean("is_launched_for_result", false);
        }
        return false;
    }

    public static final androidx.core.view.HTDmd vpxfL5(View view, androidx.core.view.HTDmd insets) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(insets, "insets");
        view.setPadding(view.getPaddingLeft(), insets.osx7Pl0E(androidx.core.view.HTDmd.VI3TfJlk.aXYSYCVY() | androidx.core.view.HTDmd.VI3TfJlk.oZ7qYn()).aXYSYCVY, view.getPaddingRight(), view.getPaddingBottom());
        return insets;
    }

    public static final androidx.core.view.HTDmd ydWkWRd(com.paytm.android.pd.databinding.XbU7b xbU7b, int i10, int i11, View view, androidx.core.view.HTDmd insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        int i12 = insets.osx7Pl0E(androidx.core.view.HTDmd.VI3TfJlk.oZ7qYn()).zDWsfFRp;
        LinearLayout poweredByUpiFooter = xbU7b.fdmP9GD;
        Intrinsics.checkNotNullExpressionValue(poweredByUpiFooter, "poweredByUpiFooter");
        poweredByUpiFooter.setPadding(poweredByUpiFooter.getPaddingLeft(), poweredByUpiFooter.getPaddingTop(), poweredByUpiFooter.getPaddingRight(), i10 + i12);
        FragmentContainerView fragRecent = xbU7b.zYD7SXW6;
        Intrinsics.checkNotNullExpressionValue(fragRecent, "fragRecent");
        fragRecent.setPadding(fragRecent.getPaddingLeft(), fragRecent.getPaddingTop(), fragRecent.getPaddingRight(), i11 + i12);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void yhHcx(androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u) {
        this.searchFieldText.setValue(cWlPQz9u);
    }

    private final VPDNewRecents yx4qN1St() {
        return (VPDNewRecents) this.recentsViewModel.getValue();
    }

    @Override // com.paytm.android.pd.base.fragment.XbU7b
    /* JADX INFO: renamed from: bglEEIR, reason: merged with bridge method [inline-methods] */
    public VPDNewSearchSheet eYV4OT() {
        return (VPDNewSearchSheet) this.viewModel.getValue();
    }

    public final MPDSearchConfig bnJzqfq() {
        return (MPDSearchConfig) this.searchContainerConfig.getValue();
    }

    public final void gVPJ4(float f10) {
        this.toolbarProgress.mTWLV(f10);
    }

    public final void hTBFqFPh(p554s4.O5Z56VT6 result) {
        Intent intent = new Intent();
        intent.putExtra("result", result);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(-1, intent);
            activity.finish();
        }
    }

    @Override // com.paytm.android.pd.base.fragment.XbU7b
    /* JADX INFO: renamed from: hYBrF, reason: merged with bridge method [inline-methods] */
    public void cHqesYC(final com.paytm.android.pd.databinding.XbU7b binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        androidx.core.view.B7egvu.oG3PNj(binding.vo5p9AUA, new androidx.core.view.RNKsLmd() { // from class: com.paytm.android.pd.tomobilenew.fragments.TPlO3
            @Override // androidx.core.view.RNKsLmd
            public final androidx.core.view.HTDmd onApplyWindowInsets(View view, androidx.core.view.HTDmd hTDmd) {
                return BcXKTU.vpxfL5(view, hTDmd);
            }
        });
        final int paddingBottom = binding.fdmP9GD.getPaddingBottom();
        final int paddingBottom2 = binding.zYD7SXW6.getPaddingBottom();
        androidx.core.view.B7egvu.oG3PNj(binding.getRoot(), new androidx.core.view.RNKsLmd() { // from class: com.paytm.android.pd.tomobilenew.fragments.CuakH3s9
            @Override // androidx.core.view.RNKsLmd
            public final androidx.core.view.HTDmd onApplyWindowInsets(View view, androidx.core.view.HTDmd hTDmd) {
                return BcXKTU.ydWkWRd(binding, paddingBottom, paddingBottom2, view, hTDmd);
            }
        });
        ImageView poweredByUpiLogo = binding.vskcqLTQ;
        Intrinsics.checkNotNullExpressionValue(poweredByUpiLogo, "poweredByUpiLogo");
        Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
        Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
        p373m4.RFQ3AA8.eszJ2B0a(poweredByUpiLogo, boolAkPTh9t.booleanValue());
        bdisc7a();
    }

    @Override // com.paytm.android.pd.base.fragment.XbU7b
    /* JADX INFO: renamed from: hmKWj3, reason: merged with bridge method [inline-methods] */
    public com.paytm.android.pd.databinding.XbU7b sxFvHXY() {
        com.paytm.android.pd.databinding.XbU7b xbU7bELbhX59K = com.paytm.android.pd.databinding.XbU7b.eLbhX59K(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(xbU7bELbhX59K, "inflate(...)");
        return xbU7bELbhX59K;
    }

    @Override // com.paytm.android.pd.base.fragment.XbU7b
    public void inject() {
        p760z3.RFQ3AA8.eszJ2B0a().ivfTYNl(this);
    }

    @Override // com.paytm.android.pd.base.fragment.XbU7b
    public /* bridge */ /* synthetic */ void k5jtefQd(B3.MY3jR mY3jR) {
        android.support.v4.media.MY3jR.eszJ2B0a(mY3jR);
        xpUQKT(null);
    }

    public final boolean lJbmTkk() {
        return ((Boolean) this.showContactIcon.getValue()).booleanValue();
    }

    @Override // com.paytm.android.pd.tomobile.fragments.N1vNRFSd
    public void nTsRtF9(ContactDetail contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        String primaryPhoneNumber = contact.getPrimaryPhoneNumber();
        if (primaryPhoneNumber == null || primaryPhoneNumber.length() == 0) {
            aI4k8(this, "onContactSelected: Primary phone number is null or empty", null, 2, null);
        } else {
            String displayName = contact.getDisplayName();
            hTBFqFPh(new s4.O5Z56VT6.AAnYcst(new ContactDetails(primaryPhoneNumber, displayName == null ? primaryPhoneNumber : displayName, null, null, null, 28, null)));
        }
    }

    public final MPCChatSourceTracker nXpFZpm() {
        return (MPCChatSourceTracker) this.sourceTracker.getValue();
    }

    public final void ot8ywK(String customMessage, String flowName) {
        Context context = getContext();
        if (context != null) {
            O3.RFQ3AA8.MY3jR.aXYSYCVY(awwDYus(), context, customMessage, "FPDNewSearchSheet", flowName, null, 16, null);
        }
    }

    public final void pI1P8L2() {
        kizXFy().ivfTYNl(new G3.XbU7b(bnJzqfq().getCategory(), G3.LNd998w.TO_MOBILE_REVAMP_SEARCH_SCREEN_OPENED.getValue(), bnJzqfq().getScreenName(), bnJzqfq().getDeeplinkSource(), "-1", null, null, null, null, null, null, null, 4064, null));
    }

    @Override // com.paytm.android.pd.tomobile.fragments.N1vNRFSd
    public void pjLCAo(ContactDetail contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        String vpa = contact.getVpa();
        if (vpa == null || vpa.length() == 0) {
            aI4k8(this, "onVpaSelected: VPA is null or empty", null, 2, null);
            return;
        }
        String displayName = contact.getDisplayName();
        if (displayName == null && (displayName = contact.getContactName()) == null && (displayName = contact.getPrimaryPhoneNumber()) == null) {
            displayName = "";
        }
        hTBFqFPh(new s4.O5Z56VT6.XbU7b(new p554s4.Jg4Z0Io9(vpa, displayName, null, null, null, null, 60, null)));
    }

    public final boolean qi41xwp() {
        kizXFy().ivfTYNl(new G3.XbU7b(bnJzqfq().getCategory(), G3.LNd998w.TO_MOBILE_REVAMP_BACK_BUTTON_CLICK.getValue(), bnJzqfq().getScreenName(), "-1", null, null, null, null, null, null, bnJzqfq().getDeeplinkSource(), null, 3056, null));
        return false;
    }

    @Override // com.paytm.android.pd.tomobile.fragments.N1vNRFSd
    public void tV9jQB5(MPCChatChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        p554s4.O5Z56VT6 o5z56vt6EszJ2B0a = p554s4.AXWzg4r.eszJ2B0a(channel);
        if (o5z56vt6EszJ2B0a == null) {
            aI4k8(this, "onChannelSelected: selectionType is null", null, 2, null);
        } else {
            o5z56vt6EszJ2B0a.getSearchSelectionData().getClass();
            hTBFqFPh(o5z56vt6EszJ2B0a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fa  */
    @Override // com.paytm.android.pd.tomobile.fragments.N1vNRFSd
    public void xaBTL6e(ContactDetail contact) {
        p554s4.O5Z56VT6 o5z56vt6;
        p554s4.O5Z56VT6 aAnYcst;
        String str;
        Intrinsics.checkNotNullParameter(contact, "contact");
        String customerId = contact.getCustomerId();
        String merchantId = contact.getMerchantId();
        String vpa = contact.getVpa();
        String primaryPhoneNumber = contact.getPrimaryPhoneNumber();
        String str2 = null;
        String str3 = "";
        if (StringsKt.equals(p219h4.RFQ3AA8.TYPE_PERSON, contact.getReceiverType(), true) && customerId != null && !StringsKt.isBlank(customerId)) {
            String displayName = contact.getDisplayName();
            if (displayName != null || (displayName = contact.getContactName()) != null) {
                str3 = displayName;
            } else if (primaryPhoneNumber != null) {
                str3 = primaryPhoneNumber;
            }
            aAnYcst = new s4.O5Z56VT6.RFQ3AA8(new CustIdDetails(customerId, str3, null, null, null, primaryPhoneNumber, 28, null));
        } else {
            if (!StringsKt.equals("MERCHANT", contact.getReceiverType(), true) || merchantId == null || StringsKt.isBlank(merchantId)) {
                if (vpa != null && !StringsKt.isBlank(vpa)) {
                    String displayName2 = contact.getDisplayName();
                    aAnYcst = new s4.O5Z56VT6.XbU7b(new p554s4.Jg4Z0Io9(vpa, (displayName2 == null && (displayName2 = contact.getContactName()) == null && (displayName2 = contact.getPrimaryPhoneNumber()) == null) ? "" : displayName2, null, null, null, primaryPhoneNumber, 28, null));
                } else if (primaryPhoneNumber == null || primaryPhoneNumber.length() == 0) {
                    str2 = null;
                    o5z56vt6 = null;
                } else {
                    String displayName3 = contact.getDisplayName();
                    aAnYcst = new s4.O5Z56VT6.AAnYcst(new ContactDetails(primaryPhoneNumber, (displayName3 == null && (displayName3 = contact.getContactName()) == null) ? primaryPhoneNumber : displayName3, null, null, null, 28, null));
                    o5z56vt6 = aAnYcst;
                }
                if (o5z56vt6 != null) {
                    hTBFqFPh(o5z56vt6);
                } else {
                    aI4k8(this, "onMapperSelected: Did not find any valid data from mapper result", str2, 2, str2);
                }
            }
            String displayName4 = contact.getDisplayName();
            if (displayName4 == null && (displayName4 = contact.getContactName()) == null) {
                str = primaryPhoneNumber == null ? "" : primaryPhoneNumber;
            } else {
                str = displayName4;
            }
            aAnYcst = new s4.O5Z56VT6.LNd998w(new MidDetails(merchantId, str, null, null, null, primaryPhoneNumber, 28, null));
        }
        o5z56vt6 = aAnYcst;
        if (o5z56vt6 != null) {
            hTBFqFPh(o5z56vt6);
        } else {
            aI4k8(this, "onMapperSelected: Did not find any valid data from mapper result", str2, 2, str2);
        }
    }

    public void xpUQKT(p703x4.RFQ3AA8 state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    public final float yCg4C59z() {
        return this.toolbarProgress.eszJ2B0a();
    }

    @Override // com.paytm.android.pd.base.fragment.XbU7b
    public void yhZm6() {
        ((com.paytm.android.pd.databinding.XbU7b) nZA6mbkU()).pz7TsV.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(92092359, true, new AAnYcst()));
        k3ZBqHt3();
        hKDYFgjB();
        pI1P8L2();
    }

    public final boolean zLvhw() {
        return ((Boolean) this.contactsEnabled.getValue()).booleanValue();
    }
}

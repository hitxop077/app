package com.paytm.android.pd.tomobilenew.reminders.viewmodel;

import android.content.Context;
import androidx.lifecycle.CuakH3s9;
import com.google.android.exoplayer2.OTtpwH;
import com.google.gson.Gson;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytm.android.pd.base.viewmodel.VPDBaseComposeViewModel;
import com.paytm.android.pd.base.viewmodel.VPDBaseViewModel;
import com.paytm.android.pd.tobank.states.ComposeList;
import com.paytm.android.pd.tomobilenew.reminders.usecase.ReminderPulseData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.Qq2TyU2J;
import kotlinx.coroutines.flow.RNKsLmd;
import n6gcj6.sMYe.vCeOCsg;
import net.one97.storefront.utils.GAUtil;
import p554s4.ReminderApiData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u0097\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006\u0098\u0001\u0099\u0001\u009a\u0001Bm\b\u0007\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010\u001fJ\u0018\u0010#\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020!H\u0082@¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u001dH\u0002¢\u0006\u0004\b%\u0010\u001fJ\u000f\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u001dH\u0082@¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u001dH\u0002¢\u0006\u0004\b/\u0010\u001fJ\u000f\u00100\u001a\u00020\u001dH\u0002¢\u0006\u0004\b0\u0010\u001fJ\u0017\u00103\u001a\u00020\u001d2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u001dH\u0002¢\u0006\u0004\b5\u0010\u001fJ\u0015\u00108\u001a\u00020\u001d2\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\u001d¢\u0006\u0004\b:\u0010\u001fJ\r\u0010;\u001a\u00020\u001d¢\u0006\u0004\b;\u0010\u001fJ\u0018\u0010=\u001a\u00020\u001d2\u0006\u0010<\u001a\u00020&H\u0086@¢\u0006\u0004\b=\u0010>J\u0018\u0010A\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020?H\u0086@¢\u0006\u0004\bA\u0010BJ \u0010G\u001a\u00020\u001d2\u0006\u0010D\u001a\u00020C2\u0006\u0010F\u001a\u00020EH\u0086@¢\u0006\u0004\bG\u0010HJ \u0010J\u001a\u00020\u001d2\u0006\u00107\u001a\u00020I2\u0006\u0010D\u001a\u00020CH\u0086@¢\u0006\u0004\bJ\u0010KJ\u0015\u0010M\u001a\u00020\u001d2\u0006\u0010L\u001a\u00020&¢\u0006\u0004\bM\u0010NJ\u0081\u0001\u0010Z\u001a\u00020\u001d2\u0006\u0010P\u001a\u00020O2\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010R\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010S\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010T\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010U\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010V\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010W\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010X\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010&¢\u0006\u0004\bZ\u0010[J\r\u0010\\\u001a\u00020\u001d¢\u0006\u0004\b\\\u0010\u001fJ\u000f\u0010]\u001a\u00020\u001dH\u0014¢\u0006\u0004\b]\u0010\u001fJ\u001d\u0010a\u001a\u00020\u001d2\u0006\u0010^\u001a\u00020&2\u0006\u0010`\u001a\u00020_¢\u0006\u0004\ba\u0010bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\u0014\u0010{\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010~\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0017\u0010\u0080\u0001\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010}R\u0018\u0010\u0082\u0001\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010}R\u0018\u0010\u0084\u0001\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010}R)\u0010\u0089\u0001\u001a\u0014\u0012\u0004\u0012\u00020&0\u0085\u0001j\t\u0012\u0004\u0012\u00020&`\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001a\u0010\u008b\u0001\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010zR\u001f\u0010\u0090\u0001\u001a\n\u0012\u0005\u0012\u00030\u008d\u00010\u008c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R$\u0010\u0096\u0001\u001a\n\u0012\u0005\u0012\u00030\u008d\u00010\u0091\u00018\u0006¢\u0006\u0010\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001¨\u0006\u009b\u0001"}, d2 = {"Lcom/paytm/android/pd/tomobilenew/reminders/viewmodel/VPDReminders;", "Lcom/paytm/android/pd/base/viewmodel/VPDBaseComposeViewModel;", "Lu4/AAnYcst;", "Lcom/paytm/android/pd/tomobilenew/reminders/viewmodel/VPDReminders$MY3jR;", "fields", "LO3/RFQ3AA8;", "communicator", "Lcom/paytm/android/pd/common/repo/MY3jR;", "pdRepo", "LG3/MY3jR;", "analyticsManager", "Lkotlinx/coroutines/UjGBKKw;", "ioDispatcher", "Lcom/paytm/android/pd/tomobilenew/reminders/usecase/LNd998w;", "getDeltaForReminders", "Lcom/paytm/android/pd/tomobilenew/reminders/usecase/JmXmcSi;", "syncRemindersWithComs", "Lcom/paytm/android/pd/tomobilenew/reminders/usecase/W7Cnq5;", "launchH5ForSetReminder", "Lcom/google/gson/Gson;", "gson", "LK3/MY3jR;", "prefs", "LH3/MY3jR;", "configStore", "Lcom/paytm/android/pd/common/manager/utility/MY3jR;", "utility", "<init>", "(Lcom/paytm/android/pd/tomobilenew/reminders/viewmodel/VPDReminders$MY3jR;LO3/RFQ3AA8;Lcom/paytm/android/pd/common/repo/MY3jR;LG3/MY3jR;Lkotlinx/coroutines/UjGBKKw;Lcom/paytm/android/pd/tomobilenew/reminders/usecase/LNd998w;Lcom/paytm/android/pd/tomobilenew/reminders/usecase/JmXmcSi;Lcom/paytm/android/pd/tomobilenew/reminders/usecase/W7Cnq5;Lcom/google/gson/Gson;LK3/MY3jR;LH3/MY3jR;Lcom/paytm/android/pd/common/manager/utility/MY3jR;)V", "", "sjlceay", "()V", "wbdsoq", "Ls4/GU39Hcg;", "apiData", "eeGvX4e", "(Ls4/GU39Hcg;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "jG8vLKI", "", "mtvoSHYx", "()Ljava/lang/String;", "j7Fl83", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lw4/GU39Hcg;", "data", "kD6QDVn", "(Lw4/GU39Hcg;)V", "ygu2r", "aJzbOa5L", "", "expanded", "mpAwBV", "(Z)V", "ytuWpJ", "Lcom/paytm/android/pd/tomobilenew/reminders/viewmodel/MY3jR;", GAUtil.EVENT, "pOWyalWZ", "(Lcom/paytm/android/pd/tomobilenew/reminders/viewmodel/MY3jR;)V", "lfkSI", "b1ka9", "recPayId", "uGNMI", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lw4/LNd998w;", "reminderData", "yFlnvGrD", "(Lw4/LNd998w;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "activityContext", "Ls4/O5Z56VT6;", p497q7.SFMiYa.SELECTION_TYPE_KEY, "xh7Miikf", "(Landroid/content/Context;Ls4/O5Z56VT6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/paytm/android/pd/tomobilenew/reminders/ui/fragment/U080F$GU39Hcg;", "ywA25jds", "(Lcom/paytm/android/pd/tomobilenew/reminders/ui/fragment/U080F$GU39Hcg;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userName", "mam7B", "(Ljava/lang/String;)V", "LG3/LNd998w;", "eventAction", "label1", "label2", "label3", "label4", "label5", "label6", "value1", "value2", "value3", "mnnFu", "(LG3/LNd998w;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "rjEcYLh", "onCleared", "message", "LM3/W7Cnq5;", "snackBarVariant", "ahxwvx7", "(Ljava/lang/String;LM3/W7Cnq5;)V", "fdmP9GD", "Lcom/paytm/android/pd/tomobilenew/reminders/viewmodel/VPDReminders$MY3jR;", "vskcqLTQ", "Lcom/paytm/android/pd/common/repo/MY3jR;", "pz7TsV", "LG3/MY3jR;", "dNE3s", "Lkotlinx/coroutines/UjGBKKw;", "i2VlO", "Lcom/paytm/android/pd/tomobilenew/reminders/usecase/LNd998w;", "zigsCJW", "Lcom/paytm/android/pd/tomobilenew/reminders/usecase/JmXmcSi;", "ca3iT", "Lcom/paytm/android/pd/tomobilenew/reminders/usecase/W7Cnq5;", "bBHqyf", "Lcom/google/gson/Gson;", "xnFvJEz", "LK3/MY3jR;", "cOkM2", "LH3/MY3jR;", "sRtu3PUY", "Lcom/paytm/android/pd/common/manager/utility/MY3jR;", "ytgMq", "Ljava/lang/String;", "vmName", "lw3QOa", "Z", "screenRenderedEventAlreadyFired", "qLTwSRg", "screenLoadedEventAlreadyFired", "kEFka3", "isInResumedState", "nhkrxQ", "remindersAlreadyLoaded", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "gzG2nSGx", "Ljava/util/ArrayList;", "newlyAddedReminderIDs", "aunfN", "latestAddedReminderID", "Lkotlinx/coroutines/flow/AliKj1I;", "LM3/N1vNRFSd;", "lxTJQA", "Lkotlinx/coroutines/flow/AliKj1I;", "_snackBarEvent", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "c7YX1WU9", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "xtQACAHT", "()Lkotlinx/coroutines/flow/Qq2TyU2J;", "snackBarEvent", "unpHX", "RFQ3AA8", "MY3jR", "AAnYcst", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VPDReminders extends VPDBaseComposeViewModel<p615u4.AAnYcst> {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public String latestAddedReminderID;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final Gson gson;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public final Qq2TyU2J snackBarEvent;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final H3.MY3jR configStore;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final com.paytm.android.pd.tomobilenew.reminders.usecase.W7Cnq5 launchH5ForSetReminder;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final UjGBKKw ioDispatcher;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final MY3jR fields;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final ArrayList newlyAddedReminderIDs;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final com.paytm.android.pd.tomobilenew.reminders.usecase.LNd998w getDeltaForReminders;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public boolean isInResumedState;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public boolean screenRenderedEventAlreadyFired;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public final AliKj1I _snackBarEvent;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public boolean remindersAlreadyLoaded;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final G3.MY3jR analyticsManager;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public boolean screenLoadedEventAlreadyFired;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final com.paytm.android.pd.common.manager.utility.MY3jR utility;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final com.paytm.android.pd.common.repo.MY3jR pdRepo;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final K3.MY3jR prefs;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final String vmName;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final com.paytm.android.pd.tomobilenew.reminders.usecase.JmXmcSi syncRemindersWithComs;
    public static final int jac3rpKK = 8;
    public static final List egwiL = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        final /* synthetic */ String $recPayId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(String str, Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
            this.$recPayId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDReminders.this.new Bv3FS(this.$recPayId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.pd.common.repo.MY3jR mY3jR = VPDReminders.this.pdRepo;
                String str = this.$recPayId;
                String strMtvoSHYx = VPDReminders.this.mtvoSHYx();
                this.label = 1;
                if (mY3jR.uYRSwDm(str, strMtvoSHYx, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        int label;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDReminders.this.new GU39Hcg(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x006b, code lost:
        
            if (r7.j7Fl83(r6) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x007f, code lost:
        
            if (r7.j7Fl83(r6) == r0) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 3
                r3 = 1
                r4 = 2
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1e
                if (r1 == r4) goto L1a
                if (r1 != r2) goto L12
                goto L1a
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L82
            L1e:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L42
            L22:
                kotlin.ResultKt.throwOnFailure(r7)
                com.paytm.android.pd.tomobilenew.reminders.viewmodel.VPDReminders r7 = com.paytm.android.pd.tomobilenew.reminders.viewmodel.VPDReminders.this
                com.paytm.android.pd.tomobilenew.reminders.usecase.LNd998w r7 = com.paytm.android.pd.tomobilenew.reminders.viewmodel.VPDReminders.dQccS3(r7)
                org.json.JSONArray r1 = new org.json.JSONArray
                r1.<init>()
                r1.put(r3)
                com.paytm.android.pd.tomobilenew.reminders.viewmodel.VPDReminders r5 = com.paytm.android.pd.tomobilenew.reminders.viewmodel.VPDReminders.this
                java.lang.String r5 = com.paytm.android.pd.tomobilenew.reminders.viewmodel.VPDReminders.lJEvO(r5)
                r6.label = r3
                java.lang.Object r7 = r7.eszJ2B0a(r1, r5, r6)
                if (r7 != r0) goto L42
                goto L81
            L42:
                com.paytm.android.pd.common.network.N1vNRFSd r7 = (com.paytm.android.pd.common.network.N1vNRFSd) r7
                boolean r1 = r7 instanceof com.paytm.android.pd.common.network.N1vNRFSd.MY3jR
                r3 = 0
                if (r1 == 0) goto L6e
                com.paytm.android.pd.common.network.N1vNRFSd$MY3jR r7 = (com.paytm.android.pd.common.network.N1vNRFSd.MY3jR) r7
                java.lang.String r7 = r7.eLbhX59K()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "Error fetching reminders: "
                r1.append(r2)
                r1.append(r7)
                java.lang.String r7 = r1.toString()
                com.paytm.android.pd.tomobilenew.reminders.viewmodel.AXWzg4r.eLbhX59K(r7, r3, r4, r3)
                com.paytm.android.pd.tomobilenew.reminders.viewmodel.VPDReminders r7 = com.paytm.android.pd.tomobilenew.reminders.viewmodel.VPDReminders.this
                r6.label = r4
                java.lang.Object r7 = com.paytm.android.pd.tomobilenew.reminders.viewmodel.VPDReminders.nTsRtF9(r7, r6)
                if (r7 != r0) goto L82
                goto L81
            L6e:
                boolean r7 = r7 instanceof com.paytm.android.pd.common.network.N1vNRFSd.AAnYcst
                if (r7 == 0) goto L85
                java.lang.String r7 = "Fetched reminders successfully"
                com.paytm.android.pd.tomobilenew.reminders.viewmodel.AXWzg4r.eLbhX59K(r7, r3, r4, r3)
                com.paytm.android.pd.tomobilenew.reminders.viewmodel.VPDReminders r7 = com.paytm.android.pd.tomobilenew.reminders.viewmodel.VPDReminders.this
                r6.label = r2
                java.lang.Object r7 = com.paytm.android.pd.tomobilenew.reminders.viewmodel.VPDReminders.nTsRtF9(r7, r6)
                if (r7 != r0) goto L82
            L81:
                return r0
            L82:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L85:
                kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
                r7.<init>()
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.tomobilenew.reminders.viewmodel.VPDReminders.GU39Hcg.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ VPDReminders njNibPNp;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst implements Comparator {
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return ComparisonsKt.compareValues(((p674w4.LNd998w) obj2).ivfTYNl(), ((p674w4.LNd998w) obj).ivfTYNl());
                }
            }

            /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.reminders.viewmodel.VPDReminders$HicDZW$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1141MY3jR implements Comparator {
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return ComparisonsKt.compareValues(((p674w4.LNd998w) obj).dUI84(), ((p674w4.LNd998w) obj2).dUI84());
                }
            }

            public MY3jR(VPDReminders vPDReminders) {
                this.njNibPNp = vPDReminders;
            }

            public static final p615u4.AAnYcst dUI84(List list, p674w4.LNd998w lNd998w, p615u4.AAnYcst setState) {
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return p615u4.AAnYcst.aXYSYCVY(setState, false, ComposeList.INSTANCE.eszJ2B0a(list), true, null, false, null, false, false, lNd998w, false, false, 1784, null);
            }

            public static final p615u4.AAnYcst oZ7qYn(p615u4.AAnYcst setState) {
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return p615u4.AAnYcst.aXYSYCVY(setState, true, ComposeList.INSTANCE.eszJ2B0a(CollectionsKt.emptyList()), true, null, false, null, false, false, null, false, false, 1784, null);
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
            public final Object emit(List list, Continuation continuation) {
                Object next;
                List list2 = list;
                com.paytm.android.pd.tomobile.GU39Hcg.eszJ2B0a.rjljd6i(MapsKt.hashMapOf(TuplesKt.to("hasItems", String.valueOf(!list2.isEmpty())), TuplesKt.to(p497q7.SFMiYa.INSURANCE_VARIENT, this.njNibPNp.fields.eszJ2B0a().getEventValue()), TuplesKt.to("isBulkCallSuccess", String.valueOf(this.njNibPNp.prefs.zPJpxWz()))));
                if (list2.isEmpty()) {
                    VPDReminders.kwniG(this.njNibPNp, new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.viewmodel.O5Z56VT6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VPDReminders.HicDZW.MY3jR.oZ7qYn((p615u4.AAnYcst) obj);
                        }
                    });
                } else {
                    ArrayList<p584t4.MY3jR> arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (((p584t4.MY3jR) obj).bsO5Vo() != null) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (p584t4.MY3jR mY3jR : arrayList) {
                        com.paytm.android.pd.tomobilenew.reminders.XbU7b xbU7b = com.paytm.android.pd.tomobilenew.reminders.XbU7b.eszJ2B0a;
                        Integer numBsO5Vo = mY3jR.bsO5Vo();
                        int iIntValue = numBsO5Vo != null ? numBsO5Vo.intValue() : 1;
                        Long lZPJpxWz = mY3jR.zPJpxWz();
                        Long lOsx7Pl0E = mY3jR.osx7Pl0E();
                        p674w4.LNd998w lNd998wAXYSYCVY = p554s4.SFMiYa.aXYSYCVY(mY3jR, com.paytm.android.pd.tomobilenew.reminders.XbU7b.zDWsfFRp(xbU7b, iIntValue, lZPJpxWz, lOsx7Pl0E != null ? lOsx7Pl0E.longValue() : System.currentTimeMillis(), null, 8, null));
                        if (lNd998wAXYSYCVY != null) {
                            arrayList2.add(lNd998wAXYSYCVY);
                        }
                    }
                    List listSortedWith = CollectionsKt.sortedWith(arrayList2, new C1141MY3jR());
                    VPDReminders vPDReminders = this.njNibPNp;
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj2 : listSortedWith) {
                        if (vPDReminders.newlyAddedReminderIDs.contains(((p674w4.LNd998w) obj2).yxejkub())) {
                            arrayList3.add(obj2);
                        } else {
                            arrayList4.add(obj2);
                        }
                    }
                    Pair pair = new Pair(arrayList3, arrayList4);
                    final List listPlus = CollectionsKt.plus((Collection) CollectionsKt.sortedWith((List) pair.component1(), new AAnYcst()), (Iterable) pair.component2());
                    VPDReminders vPDReminders2 = this.njNibPNp;
                    Iterator it2 = listPlus.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!Intrinsics.areEqual(((p674w4.LNd998w) next).yxejkub(), vPDReminders2.latestAddedReminderID));
                    final p674w4.LNd998w lNd998w = (p674w4.LNd998w) next;
                    this.njNibPNp.latestAddedReminderID = null;
                    VPDReminders.kwniG(this.njNibPNp, new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.viewmodel.NUIvmoc
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return VPDReminders.HicDZW.MY3jR.dUI84(listPlus, lNd998w, (p615u4.AAnYcst) obj3);
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        }

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDReminders.this.new HicDZW(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException(lLImZ.MFDQH);
                }
            } else {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWELbhX59K = VPDReminders.this.pdRepo.eLbhX59K();
                MY3jR mY3jR = new MY3jR(VPDReminders.this);
                this.label = 1;
                if (hicDZWELbhX59K.collect(mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VPDReminders.this.yFlnvGrD(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VPDReminders.this.uGNMI(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ VPDReminders njNibPNp;

            /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.reminders.viewmodel.VPDReminders$Lx1jI$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1142MY3jR extends ContinuationImpl {
                int label;
                /* synthetic */ Object result;

                public C1142MY3jR(Continuation<? super C1142MY3jR> continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(VPDReminders vPDReminders) {
                this.njNibPNp = vPDReminders;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(O3.MY3jR mY3jR, Continuation continuation) {
                C1142MY3jR c1142MY3jR;
                if (continuation instanceof C1142MY3jR) {
                    c1142MY3jR = (C1142MY3jR) continuation;
                    int i10 = c1142MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c1142MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c1142MY3jR = new C1142MY3jR(continuation);
                    }
                } else {
                    c1142MY3jR = new C1142MY3jR(continuation);
                }
                Object obj = c1142MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c1142MY3jR.label;
                try {
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj);
                        if (mY3jR instanceof O3.MY3jR.AAnYcst.C0134MY3jR) {
                            O3.MY3jR.AAnYcst.C0134MY3jR c0134MY3jR = (O3.MY3jR.AAnYcst.C0134MY3jR) mY3jR;
                            AXWzg4r.eLbhX59K("Received AddReminderModel event: " + mY3jR + " data: " + c0134MY3jR.eszJ2B0a(), null, 2, null);
                            ReminderApiData reminderApiData = (ReminderApiData) this.njNibPNp.gson.fromJson(c0134MY3jR.eszJ2B0a(), ReminderApiData.class);
                            if (reminderApiData != null) {
                                VPDReminders vPDReminders = this.njNibPNp;
                                c1142MY3jR.label = 1;
                                if (vPDReminders.eeGvX4e(reminderApiData, c1142MY3jR) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                AXWzg4r.eLbhX59K("Error parsing reminder data", null, 2, null);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e10) {
                    AXWzg4r.eLbhX59K("Error parsing reminder data: " + e10.getMessage(), null, 2, null);
                }
                return Unit.INSTANCE;
            }
        }

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDReminders.this.new Lx1jI(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWZgyCN88q = VPDReminders.this.getCommunicator().zgyCN88q();
                MY3jR mY3jR = new MY3jR(VPDReminders.this);
                this.label = 1;
                if (hicDZWZgyCN88q.collect(mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements R3.LNd998w {
        public final com.paytm.android.pd.tomobilenew.reminders.ui.fragment.XbU7b.AAnYcst eszJ2B0a;

        public MY3jR(com.paytm.android.pd.tomobilenew.reminders.ui.fragment.XbU7b.AAnYcst config) {
            Intrinsics.checkNotNullParameter(config, "config");
            this.eszJ2B0a = config;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
        }

        public final com.paytm.android.pd.tomobilenew.reminders.ui.fragment.XbU7b.AAnYcst eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "AssistedFields(config=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ String $message;
        final /* synthetic */ M3.W7Cnq5 $snackBarVariant;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(String str, M3.W7Cnq5 w7Cnq5, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$message = str;
            this.$snackBarVariant = w7Cnq5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDReminders.this.new N1vNRFSd(this.$message, this.$snackBarVariant, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AliKj1I aliKj1I = VPDReminders.this._snackBarEvent;
                M3.N1vNRFSd n1vNRFSd = new M3.N1vNRFSd(this.$message, this.$snackBarVariant);
                this.label = 1;
                if (aliKj1I.emit(n1vNRFSd, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 extends R3.MY3jR {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VPDReminders.this.ywA25jds(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements kotlinx.coroutines.flow.JQAVH {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Comparator {
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ComparisonsKt.compareValues(((p584t4.MY3jR) obj2).eImdmIyv(), ((p584t4.MY3jR) obj).eImdmIyv());
            }
        }

        public XbU7b() {
        }

        public static final p615u4.AAnYcst dUI84(p674w4.HicDZW hicDZW, List list, p615u4.AAnYcst setState) {
            Intrinsics.checkNotNullParameter(setState, "$this$setState");
            ComposeList.Companion companion = ComposeList.INSTANCE;
            return p615u4.AAnYcst.aXYSYCVY(setState, false, null, false, companion.eszJ2B0a(list), true, p674w4.HicDZW.aXYSYCVY(hicDZW, null, false, companion.eszJ2B0a(list), false, null, 25, null), false, false, null, false, false, p497q7.SFMiYa.REQUEST_CODE_AUTHENTICATE_SAVED_SELECTED_CARED_GOLD, null);
        }

        public static final p615u4.AAnYcst oZ7qYn(p674w4.HicDZW hicDZW, p615u4.AAnYcst setState) {
            Intrinsics.checkNotNullParameter(setState, "$this$setState");
            return p615u4.AAnYcst.aXYSYCVY(setState, false, null, false, null, true, hicDZW, false, false, null, false, false, 1999, null);
        }

        @Override // kotlinx.coroutines.flow.JQAVH
        /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
        public final Object emit(List list, Continuation continuation) {
            VPDReminders.this.remindersAlreadyLoaded = true;
            if (list.isEmpty()) {
                final p674w4.HicDZW hicDZWAXYSYCVY = p674w4.HicDZW.aXYSYCVY(((p615u4.AAnYcst) VPDReminders.this.getState().getValue()).ivfTYNl(), null, false, null, false, null, 29, null);
                VPDReminders.kwniG(VPDReminders.this, new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.viewmodel.Gyx10a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VPDReminders.XbU7b.oZ7qYn(hicDZWAXYSYCVY, (p615u4.AAnYcst) obj);
                    }
                });
            } else {
                List listSortedWith = CollectionsKt.sortedWith(list, new MY3jR());
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
                Iterator it2 = listSortedWith.iterator();
                while (it2.hasNext()) {
                    arrayList.add(new p674w4.XbU7b(p554s4.SFMiYa.osx7Pl0E((p584t4.MY3jR) it2.next()), null, 2, null));
                }
                final List listPlus = CollectionsKt.plus((Collection) arrayList, (Iterable) CollectionsKt.listOf(new p674w4.XbU7b(null, p674w4.W7Cnq5.CREATION_CARD)));
                final p674w4.HicDZW hicDZWIvfTYNl = ((p615u4.AAnYcst) VPDReminders.this.getState().getValue()).ivfTYNl();
                VPDReminders.kwniG(VPDReminders.this, new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.viewmodel.VI3TfJlk
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VPDReminders.XbU7b.dUI84(hicDZWIvfTYNl, listPlus, (p615u4.AAnYcst) obj);
                    }
                });
            }
            if (VPDReminders.this.isInResumedState) {
                VPDReminders.this.aJzbOa5L();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VPDReminders(MY3jR fields, O3.RFQ3AA8 communicator, com.paytm.android.pd.common.repo.MY3jR pdRepo, G3.MY3jR analyticsManager, UjGBKKw ioDispatcher, com.paytm.android.pd.tomobilenew.reminders.usecase.LNd998w getDeltaForReminders, com.paytm.android.pd.tomobilenew.reminders.usecase.JmXmcSi syncRemindersWithComs, com.paytm.android.pd.tomobilenew.reminders.usecase.W7Cnq5 launchH5ForSetReminder, Gson gson, K3.MY3jR prefs, H3.MY3jR configStore, com.paytm.android.pd.common.manager.utility.MY3jR utility) {
        super(new p615u4.AAnYcst(false, null, false, null, false, null, false, false, null, false, false, 2047, null), communicator);
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(pdRepo, "pdRepo");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(getDeltaForReminders, "getDeltaForReminders");
        Intrinsics.checkNotNullParameter(syncRemindersWithComs, "syncRemindersWithComs");
        Intrinsics.checkNotNullParameter(launchH5ForSetReminder, "launchH5ForSetReminder");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(utility, "utility");
        this.fields = fields;
        this.pdRepo = pdRepo;
        this.analyticsManager = analyticsManager;
        this.ioDispatcher = ioDispatcher;
        this.getDeltaForReminders = getDeltaForReminders;
        this.syncRemindersWithComs = syncRemindersWithComs;
        this.launchH5ForSetReminder = launchH5ForSetReminder;
        this.gson = gson;
        this.prefs = prefs;
        this.configStore = configStore;
        this.utility = utility;
        String string = toString();
        this.vmName = string;
        this.newlyAddedReminderIDs = new ArrayList();
        AliKj1I aliKj1IAXYSYCVY = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._snackBarEvent = aliKj1IAXYSYCVY;
        this.snackBarEvent = kotlinx.coroutines.flow.Lx1jI.eszJ2B0a(aliKj1IAXYSYCVY);
        final boolean zAXYSYCVY = communicator.aXYSYCVY("rmndTbCta");
        final boolean zAXYSYCVY2 = communicator.aXYSYCVY("rmndFltCta");
        ueK9oLv(new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.viewmodel.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPDReminders.lAA5v0F(zAXYSYCVY, zAXYSYCVY2, (p615u4.AAnYcst) obj);
            }
        });
        egwiL.add(string);
        sjlceay();
        jG8vLKI();
        wbdsoq();
    }

    public static final p615u4.AAnYcst c8t6q(VPDReminders vPDReminders, List list, p615u4.AAnYcst setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return p615u4.AAnYcst.aXYSYCVY(setState, false, null, false, null, false, p674w4.HicDZW.aXYSYCVY(((p615u4.AAnYcst) vPDReminders.getState().getValue()).ivfTYNl(), null, false, null, false, ComposeList.INSTANCE.eszJ2B0a(list), 15, null), false, false, null, false, false, 2015, null);
    }

    public static final p615u4.AAnYcst cSLNcU(p615u4.AAnYcst setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return p615u4.AAnYcst.aXYSYCVY(setState, false, null, false, null, false, null, false, !setState.eLbhX59K(), null, false, false, 1919, null);
    }

    public static final p615u4.AAnYcst e6rmnLZn(List list, p615u4.AAnYcst setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return p615u4.AAnYcst.aXYSYCVY(setState, false, ComposeList.INSTANCE.eszJ2B0a(list), false, null, false, null, false, false, null, false, false, 2045, null);
    }

    public static final p615u4.AAnYcst hLnhOuCL(p615u4.AAnYcst setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return p615u4.AAnYcst.aXYSYCVY(setState, false, null, false, null, false, null, false, false, null, false, false, 1919, null);
    }

    public static final p615u4.AAnYcst jcL6PiUV(Ref.BooleanRef booleanRef, p674w4.LNd998w lNd998w, List list, p674w4.HicDZW hicDZW, p615u4.AAnYcst setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return p615u4.AAnYcst.aXYSYCVY(setState, list.isEmpty(), ComposeList.INSTANCE.eszJ2B0a(list), false, null, false, hicDZW, false, false, booleanRef.element ? null : lNd998w, false, false, 1756, null);
    }

    public static final /* synthetic */ p615u4.AAnYcst kwniG(VPDReminders vPDReminders, Function1 function1) {
        return (p615u4.AAnYcst) vPDReminders.ueK9oLv(function1);
    }

    public static final p615u4.AAnYcst lAA5v0F(boolean z10, boolean z11, p615u4.AAnYcst setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return p615u4.AAnYcst.aXYSYCVY(setState, false, null, false, null, false, null, false, false, null, z10, z11, 511, null);
    }

    public static final p615u4.AAnYcst m9CVKvQy(p674w4.HicDZW hicDZW, List list, p615u4.AAnYcst setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        ComposeList.Companion companion = ComposeList.INSTANCE;
        return p615u4.AAnYcst.aXYSYCVY(setState, false, null, false, companion.eszJ2B0a(list), false, p674w4.HicDZW.aXYSYCVY(hicDZW, null, false, companion.eszJ2B0a(list), false, null, 27, null), false, false, null, false, false, OTtpwH.ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED, null);
    }

    public static /* synthetic */ void mbqfW(VPDReminders vPDReminders, G3.LNd998w lNd998w, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        if ((i10 & 16) != 0) {
            str4 = null;
        }
        if ((i10 & 32) != 0) {
            str5 = null;
        }
        if ((i10 & 64) != 0) {
            str6 = null;
        }
        if ((i10 & 128) != 0) {
            str7 = null;
        }
        if ((i10 & 256) != 0) {
            str8 = null;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str9 = null;
        }
        vPDReminders.mnnFu(lNd998w, str, str2, str3, str4, str5, str6, str7, str8, str9);
    }

    public static final p615u4.AAnYcst nMgzJAb(List list, p615u4.AAnYcst setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return p615u4.AAnYcst.aXYSYCVY(setState, false, ComposeList.INSTANCE.eszJ2B0a(list), false, null, false, null, false, false, null, false, false, 2045, null);
    }

    public static final p615u4.AAnYcst nuVNgEgU(p615u4.AAnYcst setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return p615u4.AAnYcst.aXYSYCVY(setState, false, null, false, null, false, null, false, false, null, false, false, 1983, null);
    }

    public static final boolean o8XBpFs(String str, p674w4.LNd998w it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Intrinsics.areEqual(it2.yxejkub(), str);
    }

    public static final void rFPiQv6(VPDReminders vPDReminders, com.paytm.android.pd.tomobilenew.reminders.ui.fragment.U080F.GU39Hcg gU39Hcg, String str) {
        mbqfW(vPDReminders, G3.LNd998w.REMINDER_CREATE_REMINDER_FROM_SUGGESTION_CARD, String.valueOf(gU39Hcg.aXYSYCVY()), null, str, vPDReminders.fields.eszJ2B0a().getSource(), null, null, vPDReminders.fields.eszJ2B0a().getEventValue(), null, null, 868, null);
    }

    public static final p615u4.AAnYcst roOlr(List list, p615u4.AAnYcst setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return p615u4.AAnYcst.aXYSYCVY(setState, false, ComposeList.INSTANCE.eszJ2B0a(list), false, null, false, null, false, false, null, false, false, 2045, null);
    }

    public static final p615u4.AAnYcst smw6jwGK(p615u4.AAnYcst setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return p615u4.AAnYcst.aXYSYCVY(setState, false, null, false, null, false, null, true, false, null, false, false, 1983, null);
    }

    public static final boolean zqwV0(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public final void aJzbOa5L() {
        if (this.remindersAlreadyLoaded && !this.screenRenderedEventAlreadyFired) {
            this.screenRenderedEventAlreadyFired = true;
            p615u4.AAnYcst aAnYcst = (p615u4.AAnYcst) pRC4y();
            int size = aAnYcst.q1ORKN().size();
            int i10 = size > 1 ? size - 1 : 0;
            mbqfW(this, G3.LNd998w.REMINDER_SCREEN_RENDERED, String.valueOf(i10), String.valueOf(aAnYcst.osx7Pl0E().size()), aAnYcst.eLbhX59K() ? "expanded" : "collapsed", this.fields.eszJ2B0a().getSource(), null, null, this.fields.eszJ2B0a().getEventValue(), null, null, 864, null);
        }
    }

    public final void ahxwvx7(String message, M3.W7Cnq5 snackBarVariant) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(snackBarVariant, "snackBarVariant");
        VPDBaseViewModel.mdZSo(this, null, new N1vNRFSd(message, snackBarVariant, null), 1, null);
    }

    public final void b1ka9() {
        ueK9oLv(new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.viewmodel.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPDReminders.smw6jwGK((p615u4.AAnYcst) obj);
            }
        });
    }

    public final Object eeGvX4e(ReminderApiData reminderApiData, Continuation continuation) {
        if (!Intrinsics.areEqual(CollectionsKt.lastOrNull(egwiL), this.vmName)) {
            AXWzg4r.eLbhX59K("addReminderAtTop this VM is not at the TOP, " + this, null, 2, null);
            String recPayId = reminderApiData.getRecPayId();
            if (recPayId != null) {
                Boxing.boxBoolean(this.newlyAddedReminderIDs.add(recPayId));
            }
            return Unit.INSTANCE;
        }
        AXWzg4r.eLbhX59K("addReminderAtTop this VM is at the TOP, " + this, null, 2, null);
        String recPayId2 = reminderApiData.getRecPayId();
        if (recPayId2 != null) {
            this.newlyAddedReminderIDs.add(recPayId2);
            this.latestAddedReminderID = recPayId2;
        }
        Object objEszJ2B0a = this.syncRemindersWithComs.eszJ2B0a(CollectionsKt.listOf(p554s4.SFMiYa.zDWsfFRp(reminderApiData)), continuation);
        return objEszJ2B0a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEszJ2B0a : Unit.INSTANCE;
    }

    public final Object j7Fl83(Continuation continuation) {
        Object objCollect = this.pdRepo.mTWLV().collect(new XbU7b(), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final void jG8vLKI() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new GU39Hcg(null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), this.ioDispatcher, null, new HicDZW(null), 2, null);
    }

    public final void kD6QDVn(p674w4.GU39Hcg data) {
        ComposeList composeListQ1ORKN = ((p615u4.AAnYcst) getState().getValue()).q1ORKN();
        final p674w4.HicDZW hicDZWIvfTYNl = ((p615u4.AAnYcst) getState().getValue()).ivfTYNl();
        final ArrayList arrayList = new ArrayList();
        for (Object obj : composeListQ1ORKN) {
            if (!Intrinsics.areEqual(((p674w4.XbU7b) obj).eszJ2B0a(), data)) {
                arrayList.add(obj);
            }
        }
        ueK9oLv(new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.viewmodel.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return VPDReminders.m9CVKvQy(hicDZWIvfTYNl, arrayList, (p615u4.AAnYcst) obj2);
            }
        });
        p674w4.AAnYcst aAnYcstZDWsfFRp = data.zDWsfFRp();
        String strOsx7Pl0E = aAnYcstZDWsfFRp != null ? aAnYcstZDWsfFRp.osx7Pl0E() : null;
        if (strOsx7Pl0E != null) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), this.ioDispatcher, null, new Bv3FS(strOsx7Pl0E, null), 2, null);
        }
        ytuWpJ();
    }

    public final void lfkSI() {
        ueK9oLv(new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.viewmodel.Bv3FS
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPDReminders.nuVNgEgU((p615u4.AAnYcst) obj);
            }
        });
    }

    public final void mam7B(String userName) {
        Intrinsics.checkNotNullParameter(userName, "userName");
        final p674w4.HicDZW hicDZWAXYSYCVY = p674w4.HicDZW.aXYSYCVY(((p615u4.AAnYcst) getState().getValue()).ivfTYNl(), userName, false, null, false, null, 30, null);
        ueK9oLv(new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.viewmodel.U080F
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPDReminders.rJf1uA1G(hicDZWAXYSYCVY, (p615u4.AAnYcst) obj);
            }
        });
    }

    public final void mnnFu(G3.LNd998w eventAction, String label1, String label2, String label3, String label4, String label5, String label6, String value1, String value2, String value3) {
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        this.analyticsManager.ivfTYNl(new G3.XbU7b("mt_reminder", eventAction.getValue(), "mt_reminder_screen", label1, label2, label3, label4, label5, label6, value1, value2, value3));
    }

    public final void mpAwBV(boolean expanded) {
        mbqfW(this, G3.LNd998w.REMINDER_SUGGESTIONS_CHEVRON_CLICKED, expanded ? "expanded" : "collapsed", null, null, this.fields.eszJ2B0a().getSource(), null, null, this.fields.eszJ2B0a().getEventValue(), null, null, 876, null);
    }

    public final String mtvoSHYx() {
        return Intrinsics.areEqual(this.fields.eszJ2B0a().getSource(), "chat_channel") ? "chat_channel" : "to_mobile";
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        egwiL.remove(this.vmName);
        super.onCleared();
    }

    public final void pOWyalWZ(com.paytm.android.pd.tomobilenew.reminders.viewmodel.MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, com.paytm.android.pd.tomobilenew.reminders.viewmodel.MY3jR.LNd998w.eszJ2B0a)) {
            ueK9oLv(new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.viewmodel.VVpVRy
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VPDReminders.cSLNcU((p615u4.AAnYcst) obj);
                }
            });
            mpAwBV(((p615u4.AAnYcst) pRC4y()).eLbhX59K());
            return;
        }
        if (Intrinsics.areEqual(event, com.paytm.android.pd.tomobilenew.reminders.viewmodel.MY3jR.AAnYcst.eszJ2B0a)) {
            lfkSI();
            mbqfW(this, G3.LNd998w.REMINDER_NOTIFICATION_DISMISSED, null, null, null, this.fields.eszJ2B0a().getSource(), null, null, this.fields.eszJ2B0a().getEventValue(), null, null, 878, null);
        } else if (event instanceof com.paytm.android.pd.tomobilenew.reminders.viewmodel.MY3jR.RFQ3AA8) {
            kD6QDVn(((com.paytm.android.pd.tomobilenew.reminders.viewmodel.MY3jR.RFQ3AA8) event).eszJ2B0a());
        } else {
            if (!Intrinsics.areEqual(event, com.paytm.android.pd.tomobilenew.reminders.viewmodel.MY3jR.C1140MY3jR.eszJ2B0a)) {
                throw new NoWhenBranchMatchedException();
            }
            if (((p615u4.AAnYcst) getState().getValue()).eLbhX59K()) {
                ueK9oLv(new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.viewmodel.SFMiYa
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VPDReminders.hLnhOuCL((p615u4.AAnYcst) obj);
                    }
                });
            }
        }
    }

    public final void rjEcYLh() {
        this.isInResumedState = true;
        ygu2r();
        aJzbOa5L();
    }

    public final void sjlceay() {
        List listAkPTh9t = this.configStore.akPTh9t();
        final ArrayList arrayList = new ArrayList(3);
        int i10 = 0;
        while (i10 < 3) {
            arrayList.add(i10 < listAkPTh9t.size() ? (String) listAkPTh9t.get(i10) : null);
            i10++;
        }
        ueK9oLv(new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.viewmodel.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPDReminders.c8t6q(this.njNibPNp, arrayList, (p615u4.AAnYcst) obj);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0138, code lost:
    
        if (r2.f4bPf(r1, r3) == r4) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object uGNMI(java.lang.String r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instruction units count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.tomobilenew.reminders.viewmodel.VPDReminders.uGNMI(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void wbdsoq() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new Lx1jI(null), 3, null);
    }

    public final Object xh7Miikf(Context context, p554s4.O5Z56VT6 o5z56vt6, Continuation continuation) {
        Object objEszJ2B0a = this.launchH5ForSetReminder.eszJ2B0a(context, o5z56vt6, new ReminderPulseData(this.fields.eszJ2B0a().getSource(), this.fields.eszJ2B0a().getEventValue()), continuation);
        return objEszJ2B0a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEszJ2B0a : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: xtQACAHT, reason: from getter */
    public final Qq2TyU2J getSnackBarEvent() {
        return this.snackBarEvent;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0111 A[Catch: all -> 0x003c, TryCatch #0 {all -> 0x003c, blocks: (B:13:0x0036, B:39:0x010a, B:41:0x0111, B:45:0x01eb, B:42:0x0199, B:44:0x019d, B:46:0x01ef, B:47:0x01f4, B:20:0x0051, B:35:0x00f0, B:23:0x0059, B:24:0x006e, B:26:0x0074, B:31:0x008c, B:29:0x0089), top: B:51:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0199 A[Catch: all -> 0x003c, TryCatch #0 {all -> 0x003c, blocks: (B:13:0x0036, B:39:0x010a, B:41:0x0111, B:45:0x01eb, B:42:0x0199, B:44:0x019d, B:46:0x01ef, B:47:0x01f4, B:20:0x0051, B:35:0x00f0, B:23:0x0059, B:24:0x006e, B:26:0x0074, B:31:0x008c, B:29:0x0089), top: B:51:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x019d A[Catch: all -> 0x003c, TryCatch #0 {all -> 0x003c, blocks: (B:13:0x0036, B:39:0x010a, B:41:0x0111, B:45:0x01eb, B:42:0x0199, B:44:0x019d, B:46:0x01ef, B:47:0x01f4, B:20:0x0051, B:35:0x00f0, B:23:0x0059, B:24:0x006e, B:26:0x0074, B:31:0x008c, B:29:0x0089), top: B:51:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x01ef A[Catch: all -> 0x003c, TryCatch #0 {all -> 0x003c, blocks: (B:13:0x0036, B:39:0x010a, B:41:0x0111, B:45:0x01eb, B:42:0x0199, B:44:0x019d, B:46:0x01ef, B:47:0x01f4, B:20:0x0051, B:35:0x00f0, B:23:0x0059, B:24:0x006e, B:26:0x0074, B:31:0x008c, B:29:0x0089), top: B:51:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x0111, please report this as an issue */
    public final Object yFlnvGrD(p674w4.LNd998w lNd998w, Continuation continuation) {
        JQAVH jqavh;
        int i10;
        p674w4.LNd998w lNd998w2;
        VPDReminders vPDReminders;
        VPDReminders vPDReminders2;
        com.paytm.android.pd.common.network.N1vNRFSd n1vNRFSd;
        Object objUeK9oLv;
        if (continuation instanceof JQAVH) {
            jqavh = (JQAVH) continuation;
            int i11 = jqavh.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                jqavh.label = i11 - Integer.MIN_VALUE;
            } else {
                jqavh = new JQAVH(continuation);
            }
        } else {
            jqavh = new JQAVH(continuation);
        }
        Object objRjljd6i = jqavh.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = jqavh.label;
        try {
            if (i12 == 0) {
                ResultKt.throwOnFailure(objRjljd6i);
                Result.Companion companion = Result.INSTANCE;
                Iterator<T> it2 = ((p615u4.AAnYcst) getState().getValue()).osx7Pl0E().iterator();
                int i13 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i13 = -1;
                        break;
                    }
                    if (Intrinsics.areEqual(((p674w4.LNd998w) it2.next()).yxejkub(), lNd998w.yxejkub())) {
                        break;
                    }
                    i13++;
                }
                final List mutableList = CollectionsKt.toMutableList((Collection) ((p615u4.AAnYcst) getState().getValue()).osx7Pl0E());
                mutableList.set(i13, p674w4.LNd998w.aXYSYCVY(lNd998w, null, null, null, null, null, null, null, null, false, p674w4.RFQ3AA8.MarkAsPaidLoading, null, null, null, null, null, null, null, null, 261631, null));
                ueK9oLv(new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.viewmodel.GU39Hcg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VPDReminders.roOlr(mutableList, (p615u4.AAnYcst) obj);
                    }
                });
                O3.RFQ3AA8 communicator = getCommunicator();
                List listListOf = CollectionsKt.listOf(lNd998w.yxejkub());
                jqavh.L$0 = lNd998w;
                jqavh.L$1 = this;
                jqavh.I$0 = i13;
                jqavh.label = 1;
                if (communicator.f4bPf(listListOf, jqavh) != coroutine_suspended) {
                    i10 = i13;
                    lNd998w2 = lNd998w;
                    vPDReminders = this;
                }
                return coroutine_suspended;
            }
            if (i12 == 1) {
                i10 = jqavh.I$0;
                vPDReminders = (VPDReminders) jqavh.L$1;
                lNd998w2 = (p674w4.LNd998w) jqavh.L$0;
                ResultKt.throwOnFailure(objRjljd6i);
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = jqavh.I$0;
                vPDReminders2 = (VPDReminders) jqavh.L$1;
                p674w4.LNd998w lNd998w3 = (p674w4.LNd998w) jqavh.L$0;
                ResultKt.throwOnFailure(objRjljd6i);
                lNd998w2 = lNd998w3;
            }
            n1vNRFSd = (com.paytm.android.pd.common.network.N1vNRFSd) objRjljd6i;
            if (n1vNRFSd instanceof com.paytm.android.pd.common.network.N1vNRFSd.MY3jR) {
                AXWzg4r.eLbhX59K("Error marking reminder as paid: " + ((com.paytm.android.pd.common.network.N1vNRFSd.MY3jR) n1vNRFSd).eLbhX59K(), null, 2, null);
                final List mutableList2 = CollectionsKt.toMutableList((Collection) ((p615u4.AAnYcst) vPDReminders2.getState().getValue()).osx7Pl0E());
                mutableList2.set(i10, p674w4.LNd998w.aXYSYCVY(lNd998w2, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, 261631, null));
                vPDReminders2.ueK9oLv(new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.viewmodel.HicDZW
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VPDReminders.e6rmnLZn(mutableList2, (p615u4.AAnYcst) obj);
                    }
                });
                vPDReminders2.analyticsManager.ivfTYNl(new G3.XbU7b("mt_reminder", G3.LNd998w.REMINDER_API_ERROR.getValue(), "mt_reminder_screen", "updateState", ((com.paytm.android.pd.common.network.N1vNRFSd.MY3jR) n1vNRFSd).eszJ2B0a(), null, null, null, null, null, null, null, 4064, null));
                objUeK9oLv = Unit.INSTANCE;
            } else {
                if (n1vNRFSd instanceof com.paytm.android.pd.common.network.N1vNRFSd.AAnYcst) {
                    throw new NoWhenBranchMatchedException();
                }
                AXWzg4r.eLbhX59K("Reminder marked as paid successfully", null, 2, null);
                final List mutableList3 = CollectionsKt.toMutableList((Collection) ((p615u4.AAnYcst) vPDReminders2.getState().getValue()).osx7Pl0E());
                mutableList3.set(i10, p674w4.LNd998w.aXYSYCVY(lNd998w2, null, null, null, null, null, null, null, null, false, p674w4.RFQ3AA8.MarkAsPaidSuccess, null, null, null, Boxing.boxLong(System.currentTimeMillis()), null, null, null, null, 253439, null));
                objUeK9oLv = vPDReminders2.ueK9oLv(new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.viewmodel.JQAVH
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VPDReminders.nMgzJAb(mutableList3, (p615u4.AAnYcst) obj);
                    }
                });
            }
            Result.m429constructorimpl(objUeK9oLv);
            return Unit.INSTANCE;
            com.paytm.android.pd.common.repo.MY3jR mY3jR = vPDReminders.pdRepo;
            String strYxejkub = lNd998w2.yxejkub();
            String strMtvoSHYx = vPDReminders.mtvoSHYx();
            jqavh.L$0 = lNd998w2;
            jqavh.L$1 = vPDReminders;
            jqavh.I$0 = i10;
            jqavh.label = 2;
            objRjljd6i = mY3jR.rjljd6i(strYxejkub, strMtvoSHYx, jqavh);
            if (objRjljd6i != coroutine_suspended) {
                vPDReminders2 = vPDReminders;
                n1vNRFSd = (com.paytm.android.pd.common.network.N1vNRFSd) objRjljd6i;
                if (n1vNRFSd instanceof com.paytm.android.pd.common.network.N1vNRFSd.MY3jR) {
                    AXWzg4r.eLbhX59K("Error marking reminder as paid: " + ((com.paytm.android.pd.common.network.N1vNRFSd.MY3jR) n1vNRFSd).eLbhX59K(), null, 2, null);
                    final List mutableList4 = CollectionsKt.toMutableList((Collection) ((p615u4.AAnYcst) vPDReminders2.getState().getValue()).osx7Pl0E());
                    mutableList4.set(i10, p674w4.LNd998w.aXYSYCVY(lNd998w2, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, 261631, null));
                    vPDReminders2.ueK9oLv(new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.viewmodel.HicDZW
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VPDReminders.e6rmnLZn(mutableList4, (p615u4.AAnYcst) obj);
                        }
                    });
                    vPDReminders2.analyticsManager.ivfTYNl(new G3.XbU7b("mt_reminder", G3.LNd998w.REMINDER_API_ERROR.getValue(), "mt_reminder_screen", "updateState", ((com.paytm.android.pd.common.network.N1vNRFSd.MY3jR) n1vNRFSd).eszJ2B0a(), null, null, null, null, null, null, null, 4064, null));
                    objUeK9oLv = Unit.INSTANCE;
                } else {
                    if (n1vNRFSd instanceof com.paytm.android.pd.common.network.N1vNRFSd.AAnYcst) {
                        throw new NoWhenBranchMatchedException();
                    }
                    AXWzg4r.eLbhX59K("Reminder marked as paid successfully", null, 2, null);
                    final List mutableList5 = CollectionsKt.toMutableList((Collection) ((p615u4.AAnYcst) vPDReminders2.getState().getValue()).osx7Pl0E());
                    mutableList5.set(i10, p674w4.LNd998w.aXYSYCVY(lNd998w2, null, null, null, null, null, null, null, null, false, p674w4.RFQ3AA8.MarkAsPaidSuccess, null, null, null, Boxing.boxLong(System.currentTimeMillis()), null, null, null, null, 253439, null));
                    objUeK9oLv = vPDReminders2.ueK9oLv(new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.viewmodel.JQAVH
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VPDReminders.nMgzJAb(mutableList5, (p615u4.AAnYcst) obj);
                        }
                    });
                }
                Result.m429constructorimpl(objUeK9oLv);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final void ygu2r() {
        if (this.screenLoadedEventAlreadyFired) {
            return;
        }
        this.screenLoadedEventAlreadyFired = true;
        mbqfW(this, G3.LNd998w.REMINDER_SCREEN_LOADED, null, null, null, this.fields.eszJ2B0a().getSource(), null, null, this.fields.eszJ2B0a().getEventValue(), null, null, 878, null);
    }

    public final void ytuWpJ() {
        mbqfW(this, G3.LNd998w.REMINDER_SUGGESTIONS_CROSS_ICON_CLICKED, null, null, null, this.fields.eszJ2B0a().getSource(), null, null, this.fields.eszJ2B0a().getEventValue(), null, null, 878, null);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:40:0x0237 A[PHI: r2 r7
  0x0237: PHI (r2v8 android.content.Context) = (r2v4 android.content.Context), (r2v10 android.content.Context) binds: [B:39:0x0233, B:25:0x00a1] A[DONT_GENERATE, DONT_INLINE]
  0x0237: PHI (r7v14 com.paytm.android.pd.tomobilenew.reminders.viewmodel.VPDReminders) = 
  (r7v1 com.paytm.android.pd.tomobilenew.reminders.viewmodel.VPDReminders)
  (r7v16 com.paytm.android.pd.tomobilenew.reminders.viewmodel.VPDReminders)
 binds: [B:39:0x0233, B:25:0x00a1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x023a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0249  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0246, code lost:
    
        if (r7.xh7Miikf(r2, r5, r3) == r4) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ywA25jds(com.paytm.android.pd.tomobilenew.reminders.ui.fragment.U080F.GU39Hcg r39, android.content.Context r40, kotlin.coroutines.Continuation r41) {
        /*
            Method dump skipped, instruction units count: 597
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.tomobilenew.reminders.viewmodel.VPDReminders.ywA25jds(com.paytm.android.pd.tomobilenew.reminders.ui.fragment.U080F$GU39Hcg, android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final p615u4.AAnYcst rJf1uA1G(p674w4.HicDZW hicDZW, p615u4.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(aAnYcst, vCeOCsg.QlMm);
        return p615u4.AAnYcst.aXYSYCVY(aAnYcst, false, null, false, null, false, hicDZW, false, false, null, false, false, 2015, null);
    }
}

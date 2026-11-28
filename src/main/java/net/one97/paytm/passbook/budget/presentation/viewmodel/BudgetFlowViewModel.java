package net.one97.paytm.passbook.budget.presentation.viewmodel;

import Qg.BudgetApiResponse;
import Qg.BudgetPayload;
import Qg.CategoryBudgetItem;
import android.content.Context;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import dagger.hilt.android.qualifiers.ApplicationContext;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.Lx1jI;
import kotlinx.coroutines.flow.Qq2TyU2J;
import kotlinx.coroutines.flow.RNKsLmd;
import net.one97.paytm.passbook.Gyx10a;
import net.one97.storefront.modal.sfcommon.Item;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 \u009d\u00012\u00020\u0001:\u0002\u009e\u0001B;\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00020\u00132\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u0018J\u0017\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010\"\u001a\u00020\u0010*\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u0010H\u0002¢\u0006\u0004\b%\u0010\u001eJ\u0017\u0010(\u001a\u00020\u00102\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u0010¢\u0006\u0004\b+\u0010\u001eJ\r\u0010,\u001a\u00020\u0016¢\u0006\u0004\b,\u0010\u0018J\r\u0010-\u001a\u00020\u0016¢\u0006\u0004\b-\u0010\u0018J\u0017\u0010/\u001a\u00020\u00132\b\b\u0002\u0010.\u001a\u00020\u0010¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u00020\u00162\u0006\u00101\u001a\u00020\u0010¢\u0006\u0004\b2\u0010\u001eJ\r\u00103\u001a\u00020\u0016¢\u0006\u0004\b3\u0010\u0018J\u0015\u00105\u001a\u00020\u00162\u0006\u00104\u001a\u00020\u0013¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0016¢\u0006\u0004\b7\u0010\u0018J\r\u00108\u001a\u00020\u0016¢\u0006\u0004\b8\u0010\u0018J\u0015\u0010:\u001a\u00020\u00162\u0006\u00109\u001a\u00020\u0010¢\u0006\u0004\b:\u0010\u001eJ\r\u0010;\u001a\u00020\u0016¢\u0006\u0004\b;\u0010\u0018J\u0015\u0010<\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u0010¢\u0006\u0004\b<\u0010\u001eJ\u0015\u0010=\u001a\u00020\u00162\u0006\u00101\u001a\u00020\u0010¢\u0006\u0004\b=\u0010\u001eJ\r\u0010>\u001a\u00020\u0016¢\u0006\u0004\b>\u0010\u0018J\r\u0010?\u001a\u00020\u0016¢\u0006\u0004\b?\u0010\u0018J\r\u0010@\u001a\u00020\u0016¢\u0006\u0004\b@\u0010\u0018J\r\u0010A\u001a\u00020\u0016¢\u0006\u0004\bA\u0010\u0018J\r\u0010B\u001a\u00020\u0016¢\u0006\u0004\bB\u0010\u0018J\r\u0010C\u001a\u00020\u0016¢\u0006\u0004\bC\u0010\u0018J\r\u0010D\u001a\u00020\u0016¢\u0006\u0004\bD\u0010\u0018J\r\u0010E\u001a\u00020\u0016¢\u0006\u0004\bE\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020S0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u001d\u0010\\\u001a\b\u0012\u0004\u0012\u00020S0W8\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020]0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010UR\u001d\u0010b\u001a\b\u0012\u0004\u0012\u00020]0W8\u0006¢\u0006\f\n\u0004\b`\u0010Y\u001a\u0004\ba\u0010[R\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020c0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010UR\u001d\u0010h\u001a\b\u0012\u0004\u0012\u00020c0W8\u0006¢\u0006\f\n\u0004\bf\u0010Y\u001a\u0004\bg\u0010[R\u001c\u0010k\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010i0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010UR\u001f\u0010n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010i0W8\u0006¢\u0006\f\n\u0004\bl\u0010Y\u001a\u0004\bm\u0010[R\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00130R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010UR\u001d\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00130W8\u0006¢\u0006\f\n\u0004\bq\u0010Y\u001a\u0004\br\u0010[R\u001a\u0010u\u001a\b\u0012\u0004\u0012\u00020\u00130R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010UR\u001d\u0010x\u001a\b\u0012\u0004\u0012\u00020\u00130W8\u0006¢\u0006\f\n\u0004\bv\u0010Y\u001a\u0004\bw\u0010[R\u001a\u0010z\u001a\b\u0012\u0004\u0012\u00020\u00130R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010UR\u001d\u0010}\u001a\b\u0012\u0004\u0012\u00020\u00130W8\u0006¢\u0006\f\n\u0004\b{\u0010Y\u001a\u0004\b|\u0010[R\u001a\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u00130R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010UR \u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u00130W8\u0006¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010Y\u001a\u0005\b\u0081\u0001\u0010[R\u001f\u0010\u0087\u0001\u001a\n\u0012\u0005\u0012\u00030\u0084\u00010\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R$\u0010\u008d\u0001\u001a\n\u0012\u0005\u0012\u00030\u0084\u00010\u0088\u00018\u0006¢\u0006\u0010\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R!\u0010\u0092\u0001\u001a\n\u0012\u0005\u0012\u00030\u008f\u00010\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0019\u0010\u0095\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001b\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0019\u0010\u009a\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u0097\u0001R\u0019\u0010\u009c\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0094\u0001¨\u0006\u009f\u0001"}, d2 = {"Lnet/one97/paytm/passbook/budget/presentation/viewmodel/BudgetFlowViewModel;", "Landroidx/lifecycle/Q5YIo;", "Landroid/content/Context;", "appContext", "LUg/MY3jR;", "budgetRepository", "Lnet/one97/paytm/passbook/budget/domain/usecase/RFQ3AA8;", "getBudgetSnapshotUseCase", "Lnet/one97/paytm/passbook/budget/domain/usecase/AAnYcst;", "getAverageMonthlySpendUseCase", "Lnet/one97/paytm/passbook/budget/domain/usecase/MY3jR;", "budgetMonthProvider", "LVg/MY3jR;", "analytics", "<init>", "(Landroid/content/Context;LUg/MY3jR;Lnet/one97/paytm/passbook/budget/domain/usecase/RFQ3AA8;Lnet/one97/paytm/passbook/budget/domain/usecase/AAnYcst;Lnet/one97/paytm/passbook/budget/domain/usecase/MY3jR;LVg/MY3jR;)V", "", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "b", "", "nMgzJAb", "(Ljava/lang/String;Ljava/lang/String;)Z", "", "roOlr", "()V", "e6rmnLZn", "rjEcYLh", "jcL6PiUV", "source", "m8rcW6", "(Ljava/lang/String;)V", "dQccS3", "()Ljava/lang/String;", "", "rOicYIrx", "(D)Ljava/lang/String;", "message", "hOufK", "", "resId", "o8XBpFs", "(I)Ljava/lang/String;", Item.KEY_TAG, "yFlnvGrD", "zqwV0", "mtvoSHYx", "backType", "nuVNgEgU", "(Ljava/lang/String;)Z", "value", "lfkSI", "xh7Miikf", "notificationPermissionAlreadyGranted", "jG8vLKI", "(Z)V", "ywA25jds", "rFPiQv6", "action", "xtQACAHT", "ahxwvx7", "aJzbOa5L", "mnnFu", "rGuJugJ", "mbqfW", "j7Fl83", "cS1hSU", "ytuWpJ", "ygu2r", "aaT6EaG", "mpAwBV", "njNibPNp", "Landroid/content/Context;", "vo5p9AUA", "LUg/MY3jR;", "gmzPK", "Lnet/one97/paytm/passbook/budget/domain/usecase/RFQ3AA8;", "zYD7SXW6", "Lnet/one97/paytm/passbook/budget/domain/usecase/AAnYcst;", "xINpNt2d", "Lnet/one97/paytm/passbook/budget/domain/usecase/MY3jR;", "fdmP9GD", "LVg/MY3jR;", "Lkotlinx/coroutines/flow/ItX6BnZf;", "LWg/RFQ3AA8;", "vskcqLTQ", "Lkotlinx/coroutines/flow/ItX6BnZf;", "_screen", "Lkotlinx/coroutines/flow/CWlPQz9u;", "pz7TsV", "Lkotlinx/coroutines/flow/CWlPQz9u;", "kYt7w", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "screen", "LWg/LNd998w;", "dNE3s", "_setupState", "i2VlO", "eGN7m5", "setupState", "LWg/AAnYcst;", "zigsCJW", "_landingState", "ca3iT", "gUh8W", "landingState", "LWg/N1vNRFSd;", "bBHqyf", "_categorySheet", "xnFvJEz", "lJEvO", "categorySheet", "cOkM2", "_showModifySheet", "sRtu3PUY", "eeGvX4e", "showModifySheet", "ytgMq", "_showDeleteSheet", "lw3QOa", "kwniG", "showDeleteSheet", "qLTwSRg", "_deleteInProgress", "kEFka3", "nTsRtF9", "deleteInProgress", "nhkrxQ", "_showReminderSheet", "gzG2nSGx", "uGNMI", "showReminderSheet", "Lkotlinx/coroutines/flow/AliKj1I;", "LWg/MY3jR;", "aunfN", "Lkotlinx/coroutines/flow/AliKj1I;", "_events", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "lxTJQA", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "rJZoEBN", "()Lkotlinx/coroutines/flow/Qq2TyU2J;", "events", "", "LQg/RFQ3AA8;", "c7YX1WU9", "Ljava/util/List;", "cachedCategories", "unpHX", "Z", "editingOverallFromLanding", "jac3rpKK", "Ljava/lang/String;", "pendingOpenCategoryTag", "egwiL", "pendingLandingSource", "hPPIn", "pendingSetupOpenedPulse", "tEbMphw", "MY3jR", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BudgetFlowViewModel extends Q5YIo {
    public static final int vzUOf = 8;

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public final AliKj1I _events;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final ItX6BnZf _categorySheet;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public List cachedCategories;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final ItX6BnZf _showModifySheet;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final CWlPQz9u landingState;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final ItX6BnZf _setupState;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public String pendingLandingSource;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Vg.MY3jR analytics;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final net.one97.paytm.passbook.budget.domain.usecase.RFQ3AA8 getBudgetSnapshotUseCase;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final CWlPQz9u showReminderSheet;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public boolean pendingSetupOpenedPulse;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final CWlPQz9u setupState;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public String pendingOpenCategoryTag;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final CWlPQz9u deleteInProgress;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final CWlPQz9u showDeleteSheet;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public final Qq2TyU2J events;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public final ItX6BnZf _showReminderSheet;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Context appContext;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final CWlPQz9u screen;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final ItX6BnZf _deleteInProgress;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final CWlPQz9u showModifySheet;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public boolean editingOverallFromLanding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Ug.MY3jR budgetRepository;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final ItX6BnZf _screen;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final net.one97.paytm.passbook.budget.domain.usecase.MY3jR budgetMonthProvider;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final CWlPQz9u categorySheet;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final ItX6BnZf _showDeleteSheet;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final net.one97.paytm.passbook.budget.domain.usecase.AAnYcst getAverageMonthlySpendUseCase;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final ItX6BnZf _landingState;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $message;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$message = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BudgetFlowViewModel.this.new AAnYcst(this.$message, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AliKj1I aliKj1I = BudgetFlowViewModel.this._events;
                Wg.MY3jR.AAnYcst aAnYcst = new Wg.MY3jR.AAnYcst(this.$message);
                this.label = 1;
                if (aliKj1I.emit(aAnYcst, this) == coroutine_suspended) {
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
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ Double $amount;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[p597th.XbU7b.values().length];
                try {
                    iArr[p597th.XbU7b.SUCCESS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[p597th.XbU7b.ERROR.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                eszJ2B0a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(Double d10, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$amount = d10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            GU39Hcg gU39Hcg = BudgetFlowViewModel.this.new GU39Hcg(this.$amount, continuation);
            gU39Hcg.L$0 = obj;
            return gU39Hcg;
        }

        /* JADX WARN: Code restructure failed: missing block: B:38:0x013c, code lost:
        
            if (r0.emit(r5, r18) == r2) goto L39;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 322
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.budget.presentation.viewmodel.BudgetFlowViewModel.GU39Hcg.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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
            return BudgetFlowViewModel.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.passbook.budget.domain.usecase.AAnYcst aAnYcst = BudgetFlowViewModel.this.getAverageMonthlySpendUseCase;
                this.label = 1;
                obj = aAnYcst.eszJ2B0a(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Double d10 = (Double) obj;
            ItX6BnZf itX6BnZf = BudgetFlowViewModel.this._setupState;
            do {
                value = itX6BnZf.getValue();
            } while (!itX6BnZf.compareAndSet(value, Wg.LNd998w.aXYSYCVY((Wg.LNd998w) value, null, d10, d10 != null && d10.doubleValue() > 0.0d, false, false, false, 49, null)));
            BudgetFlowViewModel.this.rjEcYLh();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        int label;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BudgetFlowViewModel.this.new N1vNRFSd(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object value2;
            Object value3;
            Wg.AAnYcst aAnYcst;
            Double dBoxDouble;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ItX6BnZf itX6BnZf = BudgetFlowViewModel.this._landingState;
                do {
                    value = itX6BnZf.getValue();
                } while (!itX6BnZf.compareAndSet(value, Wg.AAnYcst.aXYSYCVY((Wg.AAnYcst) value, null, null, true, false, false, 11, null)));
                net.one97.paytm.passbook.budget.domain.usecase.RFQ3AA8 rfq3aa8 = BudgetFlowViewModel.this.getBudgetSnapshotUseCase;
                String strEszJ2B0a = BudgetFlowViewModel.this.budgetMonthProvider.eszJ2B0a();
                this.label = 1;
                obj = rfq3aa8.eszJ2B0a(strEszJ2B0a, true, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Tg.MY3jR mY3jR = (Tg.MY3jR) obj;
            if (mY3jR.ivfTYNl()) {
                BudgetFlowViewModel.this.cachedCategories = mY3jR.eLbhX59K();
                ItX6BnZf itX6BnZf2 = BudgetFlowViewModel.this._landingState;
                BudgetFlowViewModel budgetFlowViewModel = BudgetFlowViewModel.this;
                do {
                    value3 = itX6BnZf2.getValue();
                    aAnYcst = (Wg.AAnYcst) value3;
                    dBoxDouble = Boxing.boxDouble(mY3jR.zDWsfFRp());
                    if (!Boxing.boxBoolean(dBoxDouble.doubleValue() > 0.0d).booleanValue()) {
                        dBoxDouble = null;
                    }
                } while (!itX6BnZf2.compareAndSet(value3, Wg.AAnYcst.aXYSYCVY(aAnYcst, dBoxDouble, budgetFlowViewModel.cachedCategories, false, false, false, 8, null)));
                BudgetFlowViewModel budgetFlowViewModel2 = BudgetFlowViewModel.this;
                budgetFlowViewModel2.m8rcW6(budgetFlowViewModel2.pendingLandingSource);
                BudgetFlowViewModel.this.pendingLandingSource = "budget_summary_page_refreshed";
            } else {
                ItX6BnZf itX6BnZf3 = BudgetFlowViewModel.this._landingState;
                do {
                    value2 = itX6BnZf3.getValue();
                } while (!itX6BnZf3.compareAndSet(value2, Wg.AAnYcst.aXYSYCVY((Wg.AAnYcst) value2, null, null, false, false, true, 11, null)));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BudgetFlowViewModel.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object value2;
            Object value3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.passbook.budget.domain.usecase.RFQ3AA8 rfq3aa8 = BudgetFlowViewModel.this.getBudgetSnapshotUseCase;
                String strEszJ2B0a = BudgetFlowViewModel.this.budgetMonthProvider.eszJ2B0a();
                this.label = 1;
                obj = rfq3aa8.eszJ2B0a(strEszJ2B0a, true, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Tg.MY3jR mY3jR = (Tg.MY3jR) obj;
            if (mY3jR.ivfTYNl() && mY3jR.osx7Pl0E()) {
                BudgetFlowViewModel.this.cachedCategories = mY3jR.eLbhX59K();
                ItX6BnZf itX6BnZf = BudgetFlowViewModel.this._landingState;
                BudgetFlowViewModel budgetFlowViewModel = BudgetFlowViewModel.this;
                do {
                    value3 = itX6BnZf.getValue();
                } while (!itX6BnZf.compareAndSet(value3, new Wg.AAnYcst(Boxing.boxDouble(mY3jR.zDWsfFRp()), budgetFlowViewModel.cachedCategories, false, false, false, 24, null)));
                BudgetFlowViewModel.this._screen.setValue(Wg.RFQ3AA8.Landing);
                BudgetFlowViewModel.this.m8rcW6("budget_summary_page_refreshed");
                BudgetFlowViewModel.this.roOlr();
            } else if (mY3jR.ivfTYNl()) {
                ItX6BnZf itX6BnZf2 = BudgetFlowViewModel.this._landingState;
                do {
                    value2 = itX6BnZf2.getValue();
                } while (!itX6BnZf2.compareAndSet(value2, Wg.AAnYcst.aXYSYCVY((Wg.AAnYcst) value2, null, null, false, false, false, 11, null)));
                BudgetFlowViewModel.this._screen.setValue(Wg.RFQ3AA8.Setup);
                BudgetFlowViewModel.this.e6rmnLZn();
            } else {
                ItX6BnZf itX6BnZf3 = BudgetFlowViewModel.this._landingState;
                do {
                    value = itX6BnZf3.getValue();
                } while (!itX6BnZf3.compareAndSet(value, Wg.AAnYcst.aXYSYCVY((Wg.AAnYcst) value, null, null, false, false, true, 11, null)));
                BudgetFlowViewModel.this._screen.setValue(Wg.RFQ3AA8.Landing);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[p597th.XbU7b.values().length];
                try {
                    iArr[p597th.XbU7b.SUCCESS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[p597th.XbU7b.ERROR.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                eszJ2B0a = iArr;
            }
        }

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            W7Cnq5 w7Cnq5 = BudgetFlowViewModel.this.new W7Cnq5(continuation);
            w7Cnq5.L$0 = obj;
            return w7Cnq5;
        }

        /* JADX WARN: Code restructure failed: missing block: B:53:0x0143, code lost:
        
            if (r14.emit(r0, r13) == r1) goto L54;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 329
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.budget.presentation.viewmodel.BudgetFlowViewModel.W7Cnq5.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ Double $amount;
        final /* synthetic */ Double $monthly;
        final /* synthetic */ Wg.N1vNRFSd $sheet;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Double d10, Wg.N1vNRFSd n1vNRFSd, Double d11, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$monthly = d10;
            this.$sheet = n1vNRFSd;
            this.$amount = d11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BudgetFlowViewModel.this.new XbU7b(this.$monthly, this.$sheet, this.$amount, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            Wg.N1vNRFSd n1vNRFSd;
            Object value2;
            Wg.N1vNRFSd n1vNRFSd2;
            BudgetApiResponse budgetApiResponse;
            String responseCode;
            Object value3;
            BudgetPayload response;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            String string = null;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ItX6BnZf itX6BnZf = BudgetFlowViewModel.this._categorySheet;
                do {
                    value = itX6BnZf.getValue();
                    n1vNRFSd = (Wg.N1vNRFSd) value;
                } while (!itX6BnZf.compareAndSet(value, n1vNRFSd != null ? Wg.N1vNRFSd.aXYSYCVY(n1vNRFSd, null, null, true, 3, null) : null));
                Ug.MY3jR mY3jR = BudgetFlowViewModel.this.budgetRepository;
                double dDoubleValue = this.$monthly.doubleValue();
                List listListOf = CollectionsKt.listOf(new CategoryBudgetItem(this.$sheet.zDWsfFRp(), this.$amount));
                this.label = 1;
                obj = mY3jR.eszJ2B0a(dDoubleValue, listListOf, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            p597th.AAnYcst aAnYcst = (p597th.AAnYcst) obj;
            if (aAnYcst.eLbhX59K() == p597th.XbU7b.SUCCESS) {
                BudgetFlowViewModel budgetFlowViewModel = BudgetFlowViewModel.this;
                BudgetApiResponse budgetApiResponse2 = (BudgetApiResponse) aAnYcst.eszJ2B0a();
                List<CategoryBudgetItem> categoryBudget = (budgetApiResponse2 == null || (response = budgetApiResponse2.getResponse()) == null) ? null : response.getCategoryBudget();
                if (categoryBudget == null) {
                    categoryBudget = CollectionsKt.emptyList();
                }
                budgetFlowViewModel.cachedCategories = categoryBudget;
                ItX6BnZf itX6BnZf2 = BudgetFlowViewModel.this._landingState;
                BudgetFlowViewModel budgetFlowViewModel2 = BudgetFlowViewModel.this;
                do {
                    value3 = itX6BnZf2.getValue();
                } while (!itX6BnZf2.compareAndSet(value3, Wg.AAnYcst.aXYSYCVY((Wg.AAnYcst) value3, null, budgetFlowViewModel2.cachedCategories, false, false, false, 29, null)));
                BudgetFlowViewModel.this.analytics.osx7Pl0E(this.$sheet.zDWsfFRp(), BudgetFlowViewModel.this.rOicYIrx(this.$amount.doubleValue()));
                BudgetFlowViewModel.this._categorySheet.setValue(null);
            } else {
                ItX6BnZf itX6BnZf3 = BudgetFlowViewModel.this._categorySheet;
                do {
                    value2 = itX6BnZf3.getValue();
                    n1vNRFSd2 = (Wg.N1vNRFSd) value2;
                } while (!itX6BnZf3.compareAndSet(value2, n1vNRFSd2 != null ? Wg.N1vNRFSd.aXYSYCVY(n1vNRFSd2, null, null, false, 3, null) : null));
                p597th.MY3jR mY3jRAXYSYCVY = aAnYcst.aXYSYCVY();
                if (mY3jRAXYSYCVY == null || (budgetApiResponse = (BudgetApiResponse) mY3jRAXYSYCVY.eszJ2B0a()) == null || (responseCode = budgetApiResponse.getResponseCode()) == null) {
                    p597th.MY3jR mY3jRAXYSYCVY2 = aAnYcst.aXYSYCVY();
                    if (mY3jRAXYSYCVY2 != null) {
                        string = Boxing.boxInt(mY3jRAXYSYCVY2.eLbhX59K()).toString();
                    }
                } else {
                    string = responseCode;
                }
                BudgetFlowViewModel.this.analytics.zDWsfFRp(this.$sheet.zDWsfFRp(), BudgetFlowViewModel.this.rOicYIrx(this.$amount.doubleValue()), string);
                BudgetFlowViewModel budgetFlowViewModel3 = BudgetFlowViewModel.this;
                budgetFlowViewModel3.hOufK(budgetFlowViewModel3.o8XBpFs(Gyx10a.budget_setup_error));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public BudgetFlowViewModel(@ApplicationContext Context appContext, Ug.MY3jR budgetRepository, net.one97.paytm.passbook.budget.domain.usecase.RFQ3AA8 getBudgetSnapshotUseCase, net.one97.paytm.passbook.budget.domain.usecase.AAnYcst getAverageMonthlySpendUseCase, net.one97.paytm.passbook.budget.domain.usecase.MY3jR budgetMonthProvider, Vg.MY3jR analytics) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(budgetRepository, "budgetRepository");
        Intrinsics.checkNotNullParameter(getBudgetSnapshotUseCase, "getBudgetSnapshotUseCase");
        Intrinsics.checkNotNullParameter(getAverageMonthlySpendUseCase, "getAverageMonthlySpendUseCase");
        Intrinsics.checkNotNullParameter(budgetMonthProvider, "budgetMonthProvider");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.appContext = appContext;
        this.budgetRepository = budgetRepository;
        this.getBudgetSnapshotUseCase = getBudgetSnapshotUseCase;
        this.getAverageMonthlySpendUseCase = getAverageMonthlySpendUseCase;
        this.budgetMonthProvider = budgetMonthProvider;
        this.analytics = analytics;
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(Wg.RFQ3AA8.Setup);
        this._screen = itX6BnZfEszJ2B0a;
        this.screen = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
        ItX6BnZf itX6BnZfEszJ2B0a2 = FsJiNjAN.eszJ2B0a(new Wg.LNd998w(null, null, false, false, false, false, 63, null));
        this._setupState = itX6BnZfEszJ2B0a2;
        this.setupState = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a2);
        ItX6BnZf itX6BnZfEszJ2B0a3 = FsJiNjAN.eszJ2B0a(new Wg.AAnYcst(null, null, false, false, false, 31, null));
        this._landingState = itX6BnZfEszJ2B0a3;
        this.landingState = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a3);
        ItX6BnZf itX6BnZfEszJ2B0a4 = FsJiNjAN.eszJ2B0a(null);
        this._categorySheet = itX6BnZfEszJ2B0a4;
        this.categorySheet = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a4);
        Boolean bool = Boolean.FALSE;
        ItX6BnZf itX6BnZfEszJ2B0a5 = FsJiNjAN.eszJ2B0a(bool);
        this._showModifySheet = itX6BnZfEszJ2B0a5;
        this.showModifySheet = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a5);
        ItX6BnZf itX6BnZfEszJ2B0a6 = FsJiNjAN.eszJ2B0a(bool);
        this._showDeleteSheet = itX6BnZfEszJ2B0a6;
        this.showDeleteSheet = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a6);
        ItX6BnZf itX6BnZfEszJ2B0a7 = FsJiNjAN.eszJ2B0a(bool);
        this._deleteInProgress = itX6BnZfEszJ2B0a7;
        this.deleteInProgress = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a7);
        ItX6BnZf itX6BnZfEszJ2B0a8 = FsJiNjAN.eszJ2B0a(bool);
        this._showReminderSheet = itX6BnZfEszJ2B0a8;
        this.showReminderSheet = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a8);
        AliKj1I aliKj1IAXYSYCVY = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._events = aliKj1IAXYSYCVY;
        this.events = Lx1jI.eszJ2B0a(aliKj1IAXYSYCVY);
        this.cachedCategories = CollectionsKt.emptyList();
        this.pendingLandingSource = "budget_summary_page_refreshed";
        jcL6PiUV();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String o8XBpFs(int resId) {
        String string = this.appContext.getString(resId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0030  */
    public static final String wbdsoq(String str) throws IOException {
        String lowerCase;
        if (str != null) {
            StringBuilder sb2 = new StringBuilder();
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = str.charAt(i10);
                if (Character.isLetterOrDigit(cCharAt)) {
                    sb2.append(cCharAt);
                }
            }
            String string = sb2.toString();
            if (string != null) {
                lowerCase = string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
        } else {
            lowerCase = null;
        }
        return lowerCase == null ? "" : lowerCase;
    }

    public final void aJzbOa5L(String tag) {
        String strROicYIrx;
        Object next;
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.analytics.bsO5Vo(tag);
        this.analytics.aXYSYCVY(tag);
        Iterator it2 = this.cachedCategories.iterator();
        do {
            strROicYIrx = null;
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.areEqual(((CategoryBudgetItem) next).getTag(), tag));
        CategoryBudgetItem categoryBudgetItem = (CategoryBudgetItem) next;
        Double amount = categoryBudgetItem != null ? categoryBudgetItem.getAmount() : null;
        ItX6BnZf itX6BnZf = this._categorySheet;
        if (amount != null) {
            if (amount.doubleValue() <= 0.0d) {
                amount = null;
            }
            if (amount != null) {
                strROicYIrx = rOicYIrx(amount.doubleValue());
            }
        }
        if (strROicYIrx == null) {
            strROicYIrx = "";
        }
        itX6BnZf.setValue(new Wg.N1vNRFSd(tag, strROicYIrx, false, 4, null));
    }

    public final void aaT6EaG() {
        if (((Boolean) this._deleteInProgress.getValue()).booleanValue()) {
            return;
        }
        this._showDeleteSheet.setValue(Boolean.FALSE);
    }

    public final void ahxwvx7() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new N1vNRFSd(null), 3, null);
    }

    public final void cS1hSU() {
        this._showModifySheet.setValue(Boolean.FALSE);
    }

    public final String dQccS3() {
        Double dZDWsfFRp = ((Wg.LNd998w) this._setupState.getValue()).zDWsfFRp();
        if (dZDWsfFRp != null) {
            return rOicYIrx(dZDWsfFRp.doubleValue());
        }
        return null;
    }

    public final void e6rmnLZn() {
        this.pendingSetupOpenedPulse = true;
        rjEcYLh();
    }

    /* JADX INFO: renamed from: eGN7m5, reason: from getter */
    public final CWlPQz9u getSetupState() {
        return this.setupState;
    }

    /* JADX INFO: renamed from: eeGvX4e, reason: from getter */
    public final CWlPQz9u getShowModifySheet() {
        return this.showModifySheet;
    }

    /* JADX INFO: renamed from: gUh8W, reason: from getter */
    public final CWlPQz9u getLandingState() {
        return this.landingState;
    }

    public final void hOufK(String message) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new AAnYcst(message, null), 3, null);
    }

    public final void j7Fl83() {
        this.analytics.rJCQt16();
        this._showModifySheet.setValue(Boolean.TRUE);
    }

    public final void jG8vLKI(boolean notificationPermissionAlreadyGranted) {
        boolean z10 = this.editingOverallFromLanding;
        this.editingOverallFromLanding = false;
        this._screen.setValue(Wg.RFQ3AA8.Landing);
        ahxwvx7();
        if (z10 || notificationPermissionAlreadyGranted) {
            return;
        }
        this._showReminderSheet.setValue(Boolean.TRUE);
        this.analytics.rjljd6i();
    }

    public final void jcL6PiUV() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new LNd998w(null), 3, null);
    }

    /* JADX INFO: renamed from: kYt7w, reason: from getter */
    public final CWlPQz9u getScreen() {
        return this.screen;
    }

    /* JADX INFO: renamed from: kwniG, reason: from getter */
    public final CWlPQz9u getShowDeleteSheet() {
        return this.showDeleteSheet;
    }

    /* JADX INFO: renamed from: lJEvO, reason: from getter */
    public final CWlPQz9u getCategorySheet() {
        return this.categorySheet;
    }

    public final void lfkSI(String value) {
        Object value2;
        Intrinsics.checkNotNullParameter(value, "value");
        StringBuilder sb2 = new StringBuilder();
        int length = value.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = value.charAt(i10);
            if (Character.isDigit(cCharAt)) {
                sb2.append(cCharAt);
            }
        }
        String strTake = StringsKt.take(sb2.toString(), 9);
        ItX6BnZf itX6BnZf = this._setupState;
        do {
            value2 = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value2, Wg.LNd998w.aXYSYCVY((Wg.LNd998w) value2, strTake, null, false, false, false, false, 30, null)));
    }

    public final void m8rcW6(String source) {
        List listELbhX59K = ((Wg.AAnYcst) this._landingState.getValue()).eLbhX59K();
        Vg.MY3jR mY3jR = this.analytics;
        int size = listELbhX59K.size();
        List list = listELbhX59K;
        int i10 = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Double amount = ((CategoryBudgetItem) it2.next()).getAmount();
                if ((amount != null ? amount.doubleValue() : 0.0d) > 0.0d && (i10 = i10 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        mY3jR.n84TFkA9(source, size, i10);
    }

    public final void mbqfW() {
        Wg.N1vNRFSd n1vNRFSd = (Wg.N1vNRFSd) this._categorySheet.getValue();
        if (n1vNRFSd == null || n1vNRFSd.ivfTYNl()) {
            return;
        }
        Double doubleOrNull = StringsKt.toDoubleOrNull(n1vNRFSd.eLbhX59K());
        if (doubleOrNull == null || doubleOrNull.doubleValue() <= 0.0d) {
            hOufK(o8XBpFs(Gyx10a.budget_error_invalid_category));
            return;
        }
        Double dIvfTYNl = ((Wg.AAnYcst) this._landingState.getValue()).ivfTYNl();
        if (dIvfTYNl == null || dIvfTYNl.doubleValue() <= 0.0d) {
            hOufK(o8XBpFs(Gyx10a.budget_error_set_overall_first));
        } else {
            this.analytics.ivfTYNl(n1vNRFSd.zDWsfFRp(), rOicYIrx(doubleOrNull.doubleValue()));
            kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new XbU7b(dIvfTYNl, n1vNRFSd, doubleOrNull, null), 3, null);
        }
    }

    public final void mnnFu(String value) {
        Object value2;
        Wg.N1vNRFSd n1vNRFSd;
        Intrinsics.checkNotNullParameter(value, "value");
        StringBuilder sb2 = new StringBuilder();
        int length = value.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = value.charAt(i10);
            if (Character.isDigit(cCharAt)) {
                sb2.append(cCharAt);
            }
        }
        String strTake = StringsKt.take(sb2.toString(), 9);
        ItX6BnZf itX6BnZf = this._categorySheet;
        do {
            value2 = itX6BnZf.getValue();
            n1vNRFSd = (Wg.N1vNRFSd) value2;
        } while (!itX6BnZf.compareAndSet(value2, n1vNRFSd != null ? Wg.N1vNRFSd.aXYSYCVY(n1vNRFSd, null, strTake, false, 5, null) : null));
    }

    public final void mpAwBV() {
        this.analytics.rtsRj();
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new W7Cnq5(null), 3, null);
    }

    public final void mtvoSHYx() {
        Object value;
        Wg.LNd998w lNd998w;
        String strROicYIrx;
        Double dIvfTYNl = ((Wg.AAnYcst) this._landingState.getValue()).ivfTYNl();
        this.editingOverallFromLanding = true;
        ItX6BnZf itX6BnZf = this._setupState;
        do {
            value = itX6BnZf.getValue();
            lNd998w = (Wg.LNd998w) value;
            strROicYIrx = null;
            if (dIvfTYNl != null) {
                Double d10 = (dIvfTYNl.doubleValue() > 0.0d ? 1 : (dIvfTYNl.doubleValue() == 0.0d ? 0 : -1)) > 0 ? dIvfTYNl : null;
                if (d10 != null) {
                    strROicYIrx = rOicYIrx(d10.doubleValue());
                }
            }
            if (strROicYIrx == null) {
                strROicYIrx = "";
            }
        } while (!itX6BnZf.compareAndSet(value, Wg.LNd998w.aXYSYCVY(lNd998w, strROicYIrx, null, false, false, false, true, 30, null)));
        this._screen.setValue(Wg.RFQ3AA8.Setup);
        e6rmnLZn();
    }

    public final boolean nMgzJAb(String a10, String b10) {
        return wbdsoq(a10).length() > 0 && Intrinsics.areEqual(wbdsoq(a10), wbdsoq(b10));
    }

    /* JADX INFO: renamed from: nTsRtF9, reason: from getter */
    public final CWlPQz9u getDeleteInProgress() {
        return this.deleteInProgress;
    }

    public final boolean nuVNgEgU(String backType) {
        Intrinsics.checkNotNullParameter(backType, "backType");
        this.analytics.q1ORKN(dQccS3(), backType);
        if (!this.editingOverallFromLanding) {
            return false;
        }
        this.editingOverallFromLanding = false;
        this._screen.setValue(Wg.RFQ3AA8.Landing);
        return true;
    }

    public final void rFPiQv6() {
        this.analytics.zPJpxWz();
        this._showReminderSheet.setValue(Boolean.FALSE);
    }

    public final void rGuJugJ() {
        Wg.N1vNRFSd n1vNRFSd = (Wg.N1vNRFSd) this._categorySheet.getValue();
        if (n1vNRFSd == null || !n1vNRFSd.ivfTYNl()) {
            Wg.N1vNRFSd n1vNRFSd2 = (Wg.N1vNRFSd) this._categorySheet.getValue();
            if (n1vNRFSd2 != null) {
                this.analytics.eLbhX59K(n1vNRFSd2.zDWsfFRp());
            }
            this._categorySheet.setValue(null);
        }
    }

    /* JADX INFO: renamed from: rJZoEBN, reason: from getter */
    public final Qq2TyU2J getEvents() {
        return this.events;
    }

    public final String rOicYIrx(double d10) {
        return d10 % 1.0d == 0.0d ? String.valueOf((long) d10) : String.valueOf(d10);
    }

    public final void rjEcYLh() {
        if (this.pendingSetupOpenedPulse && !((Wg.LNd998w) this._setupState.getValue()).dUI84()) {
            this.analytics.yxejkub(dQccS3());
            this.pendingSetupOpenedPulse = false;
        }
    }

    public final void roOlr() {
        String tag;
        String str = this.pendingOpenCategoryTag;
        if (str == null) {
            return;
        }
        Object obj = null;
        this.pendingOpenCategoryTag = null;
        if (StringsKt.isBlank(str)) {
            return;
        }
        for (Object obj2 : this.cachedCategories) {
            if (nMgzJAb(((CategoryBudgetItem) obj2).getTag(), str)) {
                obj = obj2;
                break;
            }
        }
        CategoryBudgetItem categoryBudgetItem = (CategoryBudgetItem) obj;
        if (categoryBudgetItem != null && (tag = categoryBudgetItem.getTag()) != null) {
            str = tag;
        }
        aJzbOa5L(str);
    }

    /* JADX INFO: renamed from: uGNMI, reason: from getter */
    public final CWlPQz9u getShowReminderSheet() {
        return this.showReminderSheet;
    }

    public final void xh7Miikf() {
        Double doubleOrNull = StringsKt.toDoubleOrNull(((Wg.LNd998w) this._setupState.getValue()).eLbhX59K());
        this.analytics.uYRSwDm(dQccS3(), doubleOrNull != null ? rOicYIrx(doubleOrNull.doubleValue()) : null);
        if (doubleOrNull == null || doubleOrNull.doubleValue() <= 0.0d) {
            hOufK(o8XBpFs(Gyx10a.budget_error_invalid_amount));
        } else {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new GU39Hcg(doubleOrNull, null), 3, null);
        }
    }

    public final void xtQACAHT(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.analytics.dUI84(action);
    }

    public final void yFlnvGrD(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.pendingOpenCategoryTag = tag;
    }

    public final void ygu2r() {
        this.analytics.jAM6dcNA();
        this._showModifySheet.setValue(Boolean.FALSE);
        this._showDeleteSheet.setValue(Boolean.TRUE);
    }

    public final void ytuWpJ() {
        this.analytics.oyaOvpOs();
        this._showModifySheet.setValue(Boolean.FALSE);
        mtvoSHYx();
    }

    public final void ywA25jds() {
        this.analytics.oZ7qYn();
        this._showReminderSheet.setValue(Boolean.FALSE);
    }

    public final void zqwV0() {
        Object objM429constructorimpl;
        Object value;
        Object value2;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Pg.MY3jR.eszJ2B0a.osx7Pl0E());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        if (objM429constructorimpl == Pg.MY3jR.EnumC0157MY3jR.NO_BUDGET) {
            ItX6BnZf itX6BnZf = this._landingState;
            do {
                value2 = itX6BnZf.getValue();
            } while (!itX6BnZf.compareAndSet(value2, Wg.AAnYcst.aXYSYCVY((Wg.AAnYcst) value2, null, null, false, false, false, 11, null)));
            this._screen.setValue(Wg.RFQ3AA8.Setup);
            e6rmnLZn();
            return;
        }
        ItX6BnZf itX6BnZf2 = this._landingState;
        do {
            value = itX6BnZf2.getValue();
        } while (!itX6BnZf2.compareAndSet(value, Wg.AAnYcst.aXYSYCVY((Wg.AAnYcst) value, null, null, true, false, false, 11, null)));
        this._screen.setValue(Wg.RFQ3AA8.Landing);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new RFQ3AA8(null), 3, null);
    }
}

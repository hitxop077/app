package net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel;

import Jg.UthFilterValue;
import android.content.Context;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import dagger.hilt.android.qualifiers.ApplicationContext;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.pluginupi.common.utils.GMtmhHQ;
import p537ri.Instrument;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001BC\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001f\u001a\u00020\u00162\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001b¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u001f\u0010(\u001a\u00020\u00162\b\u0010%\u001a\u0004\u0018\u00010\u00142\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u0016¢\u0006\u0004\b*\u0010\u001aJ#\u0010.\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020-0,\u0018\u00010+H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0016H\u0002¢\u0006\u0004\b0\u0010\u001aJ\u001d\u00104\u001a\b\u0012\u0004\u0012\u0002030+2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b4\u00105J\u001e\u00107\u001a\u00020\u00162\f\u00106\u001a\b\u0012\u0004\u0012\u0002030+H\u0082@¢\u0006\u0004\b7\u00108J#\u0010<\u001a\u00020\u00162\b\u0010:\u001a\u0004\u0018\u0001092\b\b\u0002\u0010;\u001a\u00020&H\u0002¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u00162\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b@\u0010AJ9\u0010F\u001a\u00020\u00162\u0006\u0010B\u001a\u00020\u00142 \b\u0002\u0010E\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010Cj\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u0001`DH\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020&2\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u0014H\u0002¢\u0006\u0004\bJ\u0010KJ\u001f\u0010O\u001a\u00020\u00142\u0006\u0010M\u001a\u00020L2\u0006\u0010N\u001a\u00020&H\u0002¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u0014H\u0002¢\u0006\u0004\bQ\u0010KJ\u001f\u0010R\u001a\u00020\u00162\u0006\u0010M\u001a\u00020L2\u0006\u0010N\u001a\u00020&H\u0002¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\u0016H\u0002¢\u0006\u0004\bT\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020d0c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u001d\u0010m\u001a\b\u0012\u0004\u0012\u00020d0h8\u0006¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010lR\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020n0c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010fR\u001d\u0010s\u001a\b\u0012\u0004\u0012\u00020n0h8\u0006¢\u0006\f\n\u0004\bq\u0010j\u001a\u0004\br\u0010lR\u001a\u0010u\u001a\b\u0012\u0004\u0012\u00020&0c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010fR\u001d\u0010x\u001a\b\u0012\u0004\u0012\u00020&0h8\u0006¢\u0006\f\n\u0004\bv\u0010j\u001a\u0004\bw\u0010lR@\u0010{\u001a.\u0012*\u0012(\u0012\u0004\u0012\u00020\u0014\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010Cj\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u0001`D\u0018\u00010y0c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010fRC\u0010~\u001a.\u0012*\u0012(\u0012\u0004\u0012\u00020\u0014\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010Cj\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u0001`D\u0018\u00010y0h8\u0006¢\u0006\f\n\u0004\b|\u0010j\u001a\u0004\b}\u0010lR\u001c\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u007f0c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010fR \u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u007f0h8\u0006¢\u0006\u000e\n\u0005\b\u0082\u0001\u0010j\u001a\u0005\b\u0083\u0001\u0010lR\u001c\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020&0c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010fR \u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020&0h8\u0006¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010j\u001a\u0005\b\u0088\u0001\u0010lR\u0018\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001c\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R \u0010\u0094\u0001\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R \u0010\u0097\u0001\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0091\u0001\u001a\u0006\b\u0096\u0001\u0010\u0093\u0001R\u0019\u0010\u0099\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u008b\u0001R\u0019\u0010\u009b\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u008b\u0001R\u0019\u0010\u009e\u0001\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001¨\u0006\u009f\u0001"}, d2 = {"Lnet/one97/paytm/passbook/consolidatedtags/presentation/viewmodel/UserTagSummaryViewModelV2;", "Landroidx/lifecycle/Q5YIo;", "Landroid/content/Context;", "appContext", "Lnet/one97/paytm/passbook/consolidatedtags/domain/usecase/MY3jR;", "monthListUseCase", "Lhh/MY3jR;", "tagSummaryRepository", "Lnet/one97/paytm/passbook/v2/home/domain/usecase/Lx1jI;", "accountUseCases", "Lnet/one97/paytm/passbook/consolidatedtags/domain/usecase/N1vNRFSd;", "computeUseCase", "LBh/MY3jR;", "rolloutManager", "Lnet/one97/paytm/passbook/budget/domain/usecase/RFQ3AA8;", "getBudgetSnapshotUseCase", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/passbook/consolidatedtags/domain/usecase/MY3jR;Lhh/MY3jR;Lnet/one97/paytm/passbook/v2/home/domain/usecase/Lx1jI;Lnet/one97/paytm/passbook/consolidatedtags/domain/usecase/N1vNRFSd;LBh/MY3jR;Lnet/one97/paytm/passbook/budget/domain/usecase/RFQ3AA8;)V", "", "monthTime", "", "source", "", "uGNMI", "(JLjava/lang/String;)V", "ahxwvx7", "()V", "Lnet/one97/paytm/pluginupi/common/utils/GMtmhHQ;", "Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;", "LMj/U080F;", "profile", "mtvoSHYx", "(Lnet/one97/paytm/pluginupi/common/utils/GMtmhHQ;)V", "", "index", "mbqfW", "(I)V", "monthString", "", "isTagUpdated", "aJzbOa5L", "(Ljava/lang/String;Z)V", "mnnFu", "", "", "", "mpAwBV", "()Ljava/util/List;", "zqwV0", "Lvi/N1vNRFSd$AAnYcst;", "result", "Lnet/one97/paytm/passbook/consolidatedtags/presentation/component/GU39Hcg;", "rOicYIrx", "(Lvi/N1vNRFSd$AAnYcst;)Ljava/util/List;", "tabs", "dQccS3", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lah/AAnYcst$MY3jR;", "month", "firePageLoadPulse", "rGuJugJ", "(Lah/AAnYcst$MY3jR;Z)V", "m8rcW6", "(J)V", "ygu2r", "(Lah/AAnYcst$MY3jR;)V", "action", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "ytuWpJ", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "o8XBpFs", "(Lah/AAnYcst$MY3jR;)Z", "jcL6PiUV", "()Ljava/lang/String;", "Lnet/one97/paytm/passbook/consolidatedtags/domain/usecase/XbU7b;", "computed", "showCta", "rFPiQv6", "(Lnet/one97/paytm/passbook/consolidatedtags/domain/usecase/XbU7b;Z)Ljava/lang/String;", "j7Fl83", "hOufK", "(Lnet/one97/paytm/passbook/consolidatedtags/domain/usecase/XbU7b;Z)V", "cS1hSU", "njNibPNp", "Landroid/content/Context;", "vo5p9AUA", "Lnet/one97/paytm/passbook/consolidatedtags/domain/usecase/MY3jR;", "gmzPK", "Lhh/MY3jR;", "zYD7SXW6", "Lnet/one97/paytm/passbook/v2/home/domain/usecase/Lx1jI;", "xINpNt2d", "Lnet/one97/paytm/passbook/consolidatedtags/domain/usecase/N1vNRFSd;", "fdmP9GD", "LBh/MY3jR;", "vskcqLTQ", "Lnet/one97/paytm/passbook/budget/domain/usecase/RFQ3AA8;", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lah/MY3jR;", "pz7TsV", "Lkotlinx/coroutines/flow/ItX6BnZf;", "_monthListState", "Lkotlinx/coroutines/flow/CWlPQz9u;", "dNE3s", "Lkotlinx/coroutines/flow/CWlPQz9u;", "rJZoEBN", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "monthListState", "Lnet/one97/paytm/passbook/consolidatedtags/presentation/viewmodel/AAnYcst;", "i2VlO", "_spendContentState", "zigsCJW", "eGN7m5", "spendContentState", "ca3iT", "_ssoTokenError", "bBHqyf", "kwniG", "ssoTokenError", "Lkotlin/Pair;", "xnFvJEz", "_pulseEvents", "cOkM2", "gUh8W", "pulseEvents", "Lnet/one97/paytm/passbook/consolidatedtags/presentation/viewmodel/MY3jR;", "sRtu3PUY", "_instrumentFilterState", "ytgMq", "nTsRtF9", "instrumentFilterState", "lw3QOa", "_fallbackToProfile", "qLTwSRg", "lJEvO", "fallbackToProfile", "kEFka3", "Ljava/lang/String;", "Lkotlinx/coroutines/IDClkQ0;", "nhkrxQ", "Lkotlinx/coroutines/IDClkQ0;", "summaryJob", "gzG2nSGx", "Lkotlin/Lazy;", "eeGvX4e", "()Z", "useOption2", "aunfN", "kYt7w", "showExtraRows", "lxTJQA", "nextLoadLabel", "c7YX1WU9", "lastLoadStateLabel", "unpHX", "I", "lastTagsCount", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserTagSummaryViewModelV2 extends Q5YIo {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public final Lazy showExtraRows;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final CWlPQz9u ssoTokenError;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public String lastLoadStateLabel;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final CWlPQz9u pulseEvents;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final ItX6BnZf _ssoTokenError;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final CWlPQz9u monthListState;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Bh.MY3jR rolloutManager;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final p232hh.MY3jR tagSummaryRepository;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final Lazy useOption2;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final ItX6BnZf _spendContentState;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public String source;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final ItX6BnZf _fallbackToProfile;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public String nextLoadLabel;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public IDClkQ0 summaryJob;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Context appContext;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final ItX6BnZf _monthListState;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final CWlPQz9u fallbackToProfile;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final ItX6BnZf _instrumentFilterState;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public int lastTagsCount;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final net.one97.paytm.passbook.consolidatedtags.domain.usecase.MY3jR monthListUseCase;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final net.one97.paytm.passbook.budget.domain.usecase.RFQ3AA8 getBudgetSnapshotUseCase;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final net.one97.paytm.passbook.consolidatedtags.domain.usecase.N1vNRFSd computeUseCase;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final ItX6BnZf _pulseEvents;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final CWlPQz9u instrumentFilterState;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final net.one97.paytm.passbook.v2.home.domain.usecase.Lx1jI accountUseCases;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final CWlPQz9u spendContentState;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserTagSummaryViewModelV2.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ItX6BnZf itX6BnZf = UserTagSummaryViewModelV2.this._spendContentState;
                net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.LNd998w lNd998w = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.LNd998w.eszJ2B0a;
                this.label = 1;
                if (itX6BnZf.emit(lNd998w, this) == coroutine_suspended) {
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
        final /* synthetic */ String $action;
        final /* synthetic */ ArrayList<String> $labels;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(String str, ArrayList<String> arrayList, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$action = str;
            this.$labels = arrayList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserTagSummaryViewModelV2.this.new GU39Hcg(this.$action, this.$labels, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ItX6BnZf itX6BnZf = UserTagSummaryViewModelV2.this._pulseEvents;
                Pair pair = new Pair(this.$action, this.$labels);
                this.label = 1;
                if (itX6BnZf.emit(pair, this) == coroutine_suspended) {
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
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ GMtmhHQ $profile;
        int label;
        final /* synthetic */ UserTagSummaryViewModelV2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(GMtmhHQ gMtmhHQ, UserTagSummaryViewModelV2 userTagSummaryViewModelV2, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$profile = gMtmhHQ;
            this.this$0 = userTagSummaryViewModelV2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new HicDZW(this.$profile, this.this$0, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:35:0x007f  */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0090, code lost:
        
            if (r6.emit(r1, r5) == r0) goto L37;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L28
                if (r1 == r4) goto L22
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                kotlin.ResultKt.throwOnFailure(r6)
                goto L93
            L16:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1e:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L7f
            L22:
                kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L26
                goto L4e
            L26:
                r6 = move-exception
                goto L6d
            L28:
                kotlin.ResultKt.throwOnFailure(r6)
                net.one97.paytm.pluginupi.common.utils.GMtmhHQ r6 = r5.$profile     // Catch: java.lang.Exception -> L26
                boolean r6 = r6 instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst     // Catch: java.lang.Exception -> L26
                if (r6 == 0) goto L68
                net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2 r6 = r5.this$0     // Catch: java.lang.Exception -> L26
                net.one97.paytm.passbook.v2.home.domain.usecase.Lx1jI r6 = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2.vY04b(r6)     // Catch: java.lang.Exception -> L26
                net.one97.paytm.passbook.v2.home.domain.usecase.MY3jR r6 = r6.eszJ2B0a()     // Catch: java.lang.Exception -> L26
                net.one97.paytm.pluginupi.common.utils.GMtmhHQ r1 = r5.$profile     // Catch: java.lang.Exception -> L26
                net.one97.paytm.pluginupi.common.utils.GMtmhHQ$AAnYcst r1 = (net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) r1     // Catch: java.lang.Exception -> L26
                java.lang.Object r1 = r1.eLbhX59K()     // Catch: java.lang.Exception -> L26
                Mj.U080F r1 = (Mj.UpiMultiPspProfileResponse) r1     // Catch: java.lang.Exception -> L26
                r5.label = r4     // Catch: java.lang.Exception -> L26
                java.lang.Object r6 = r6.eszJ2B0a(r1, r5)     // Catch: java.lang.Exception -> L26
                if (r6 != r0) goto L4e
                goto L92
            L4e:
                vi.N1vNRFSd r6 = (p658vi.N1vNRFSd) r6     // Catch: java.lang.Exception -> L26
                boolean r1 = r6 instanceof vi.N1vNRFSd.AAnYcst     // Catch: java.lang.Exception -> L26
                r4 = 0
                if (r1 == 0) goto L58
                vi.N1vNRFSd$AAnYcst r6 = (vi.N1vNRFSd.AAnYcst) r6     // Catch: java.lang.Exception -> L26
                goto L59
            L58:
                r6 = r4
            L59:
                if (r6 == 0) goto L61
                net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2 r1 = r5.this$0     // Catch: java.lang.Exception -> L26
                java.util.List r4 = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2.wsnPLH(r1, r6)     // Catch: java.lang.Exception -> L26
            L61:
                if (r4 != 0) goto L74
                java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Exception -> L26
                goto L74
            L68:
                java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Exception -> L26
                goto L74
            L6d:
                Ac.HicDZW.zDWsfFRp(r6)
                java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()
            L74:
                net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2 r6 = r5.this$0
                r5.label = r3
                java.lang.Object r6 = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2.mdZSo(r6, r4, r5)
                if (r6 != r0) goto L7f
                goto L92
            L7f:
                net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2 r6 = r5.this$0
                kotlinx.coroutines.flow.ItX6BnZf r6 = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2.bbHLTg0(r6)
                r1 = 0
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
                r5.label = r2
                java.lang.Object r6 = r6.emit(r1, r5)
                if (r6 != r0) goto L93
            L92:
                return r0
            L93:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2.HicDZW.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ long $monthTime;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(long j10, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$monthTime = j10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(UserTagSummaryViewModelV2 userTagSummaryViewModelV2, ah.AAnYcst.MY3jR mY3jR) {
            userTagSummaryViewModelV2.ygu2r(mY3jR);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$3(ah.AAnYcst.MY3jR mY3jR) {
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserTagSummaryViewModelV2.this.new LNd998w(this.$monthTime, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:52:0x00f8, code lost:
        
            if (r14.emit(r1, r13) == r0) goto L53;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 254
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2.LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserTagSummaryViewModelV2.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ItX6BnZf itX6BnZf = UserTagSummaryViewModelV2.this._spendContentState;
                net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.MY3jR mY3jR = new net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.MY3jR(new net.one97.paytm.passbook.consolidatedtags.domain.usecase.XbU7b(0, 0, 0, CollectionsKt.emptyList(), CollectionsKt.emptyList()), UserTagSummaryViewModelV2.this.eeGvX4e(), UserTagSummaryViewModelV2.this.kYt7w(), false, 0, false, 48, null);
                this.label = 1;
                if (itX6BnZf.emit(mY3jR, this) == coroutine_suspended) {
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
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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
            return UserTagSummaryViewModelV2.this.new N1vNRFSd(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
        
            if (r9.emit(r1, r8) == r0) goto L45;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x008c, code lost:
        
            if (r1.dQccS3(r9, r8) == r0) goto L45;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00ad, code lost:
        
            if (r9.dQccS3(r1, r8) == r0) goto L45;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00c0, code lost:
        
            if (r9.emit(r1, r8) == r0) goto L45;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 5
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L2f
                if (r1 == r6) goto L2b
                if (r1 == r5) goto L25
                if (r1 == r4) goto L20
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                goto L20
            L18:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L20:
                kotlin.ResultKt.throwOnFailure(r9)
                goto Lc3
            L25:
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L29
                goto L73
            L29:
                r9 = move-exception
                goto L76
            L2b:
                kotlin.ResultKt.throwOnFailure(r9)
                goto L55
            L2f:
                kotlin.ResultKt.throwOnFailure(r9)
                net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2 r9 = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2.this
                net.one97.paytm.passbook.v2.home.domain.usecase.Lx1jI r9 = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2.vY04b(r9)
                net.one97.paytm.passbook.v2.util.RFQ3AA8 r9 = r9.eLbhX59K()
                boolean r9 = r9.isNetworkAvailable()
                if (r9 != 0) goto L58
                net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2 r9 = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2.this
                kotlinx.coroutines.flow.ItX6BnZf r9 = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2.bbHLTg0(r9)
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
                r8.label = r6
                java.lang.Object r9 = r9.emit(r1, r8)
                if (r9 != r0) goto L55
                goto Lc2
            L55:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            L58:
                net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2 r9 = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2.this     // Catch: java.lang.Exception -> L29
                net.one97.paytm.passbook.v2.home.domain.usecase.Lx1jI r9 = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2.vY04b(r9)     // Catch: java.lang.Exception -> L29
                net.one97.paytm.passbook.v2.home.domain.usecase.JQAVH r9 = r9.zDWsfFRp()     // Catch: java.lang.Exception -> L29
                bh.MY3jR r1 = p050bh.MY3jR.eszJ2B0a     // Catch: java.lang.Exception -> L29
                java.lang.String r1 = r1.ivfTYNl()     // Catch: java.lang.Exception -> L29
                java.lang.String r7 = ""
                r8.label = r5     // Catch: java.lang.Exception -> L29
                java.lang.Object r9 = r9.eszJ2B0a(r1, r7, r8)     // Catch: java.lang.Exception -> L29
                if (r9 != r0) goto L73
                goto Lc2
            L73:
                vi.N1vNRFSd r9 = (p658vi.N1vNRFSd) r9     // Catch: java.lang.Exception -> L29
                goto L7a
            L76:
                Ac.HicDZW.zDWsfFRp(r9)
                r9 = 0
            L7a:
                boolean r1 = r9 instanceof vi.N1vNRFSd.AAnYcst
                if (r1 == 0) goto L8f
                net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2 r1 = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2.this
                vi.N1vNRFSd$AAnYcst r9 = (vi.N1vNRFSd.AAnYcst) r9
                java.util.List r9 = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2.wsnPLH(r1, r9)
                r8.label = r4
                java.lang.Object r9 = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2.mdZSo(r1, r9, r8)
                if (r9 != r0) goto Lc3
                goto Lc2
            L8f:
                boolean r1 = r9 instanceof vi.N1vNRFSd.MY3jR
                if (r1 == 0) goto Lb0
                vi.N1vNRFSd$MY3jR r9 = (vi.N1vNRFSd.MY3jR) r9
                vi.LNd998w r9 = r9.eszJ2B0a()
                int r9 = r9.aXYSYCVY()
                r1 = 401(0x191, float:5.62E-43)
                if (r9 != r1) goto Lb0
                net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2 r9 = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2.this
                java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
                r8.label = r3
                java.lang.Object r9 = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2.mdZSo(r9, r1, r8)
                if (r9 != r0) goto Lc3
                goto Lc2
            Lb0:
                net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2 r9 = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2.this
                kotlinx.coroutines.flow.ItX6BnZf r9 = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2.bbHLTg0(r9)
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
                r8.label = r2
                java.lang.Object r9 = r9.emit(r1, r8)
                if (r9 != r0) goto Lc3
            Lc2:
                return r0
            Lc3:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2.N1vNRFSd.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $firePageLoadPulse;
        final /* synthetic */ ah.AAnYcst.MY3jR $month;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ UserTagSummaryViewModelV2 this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ String $monthKey;
            int label;
            final /* synthetic */ UserTagSummaryViewModelV2 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(UserTagSummaryViewModelV2 userTagSummaryViewModelV2, String str, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = userTagSummaryViewModelV2;
                this.$monthKey = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.this$0, this.$monthKey, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.passbook.budget.domain.usecase.RFQ3AA8 rfq3aa8 = this.this$0.getBudgetSnapshotUseCase;
                String str = this.$monthKey;
                this.label = 1;
                Object objAXYSYCVY = net.one97.paytm.passbook.budget.domain.usecase.RFQ3AA8.aXYSYCVY(rfq3aa8, str, false, this, 2, null);
                return objAXYSYCVY == coroutine_suspended ? coroutine_suspended : objAXYSYCVY;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Tg.MY3jR> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[p597th.XbU7b.values().length];
                try {
                    iArr[p597th.XbU7b.SUCCESS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                eszJ2B0a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(ah.AAnYcst.MY3jR mY3jR, UserTagSummaryViewModelV2 userTagSummaryViewModelV2, boolean z10, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$month = mY3jR;
            this.this$0 = userTagSummaryViewModelV2;
            this.$firePageLoadPulse = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(UserTagSummaryViewModelV2 userTagSummaryViewModelV2) {
            Object value = userTagSummaryViewModelV2.getMonthListState().getValue();
            ah.MY3jR.AAnYcst aAnYcst = value instanceof ah.MY3jR.AAnYcst ? (ah.MY3jR.AAnYcst) value : null;
            UserTagSummaryViewModelV2.aaT6EaG(userTagSummaryViewModelV2, aAnYcst != null ? aAnYcst.ivfTYNl() : null, false, 2, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.$month, this.this$0, this.$firePageLoadPulse, continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        /* JADX WARN: Code duplicated, block: B:103:0x01f5 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0016, B:11:0x0024, B:85:0x01b5, B:87:0x01b9, B:90:0x01be, B:14:0x002d, B:63:0x0150, B:67:0x015d, B:70:0x0169, B:72:0x016f, B:77:0x017a, B:79:0x0180, B:81:0x018d, B:18:0x0039, B:57:0x0136, B:59:0x013a, B:21:0x0046, B:28:0x00b1, B:30:0x00b9, B:32:0x00bf, B:34:0x00cd, B:36:0x00d5, B:39:0x00dd, B:41:0x00e3, B:52:0x0116, B:54:0x011c, B:60:0x0141, B:42:0x00f6, B:44:0x00fe, B:47:0x0106, B:49:0x010c, B:51:0x0112, B:91:0x01c3, B:93:0x01c9, B:96:0x01d1, B:98:0x01d9, B:101:0x01f1, B:103:0x01f5, B:104:0x01fa, B:106:0x0204, B:109:0x020c, B:112:0x0213, B:114:0x021c, B:116:0x0222, B:118:0x0226, B:120:0x022b, B:119:0x0229, B:24:0x0055), top: B:126:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:106:0x0204 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0016, B:11:0x0024, B:85:0x01b5, B:87:0x01b9, B:90:0x01be, B:14:0x002d, B:63:0x0150, B:67:0x015d, B:70:0x0169, B:72:0x016f, B:77:0x017a, B:79:0x0180, B:81:0x018d, B:18:0x0039, B:57:0x0136, B:59:0x013a, B:21:0x0046, B:28:0x00b1, B:30:0x00b9, B:32:0x00bf, B:34:0x00cd, B:36:0x00d5, B:39:0x00dd, B:41:0x00e3, B:52:0x0116, B:54:0x011c, B:60:0x0141, B:42:0x00f6, B:44:0x00fe, B:47:0x0106, B:49:0x010c, B:51:0x0112, B:91:0x01c3, B:93:0x01c9, B:96:0x01d1, B:98:0x01d9, B:101:0x01f1, B:103:0x01f5, B:104:0x01fa, B:106:0x0204, B:109:0x020c, B:112:0x0213, B:114:0x021c, B:116:0x0222, B:118:0x0226, B:120:0x022b, B:119:0x0229, B:24:0x0055), top: B:126:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:107:0x0209  */
        /* JADX WARN: Code duplicated, block: B:114:0x021c A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0016, B:11:0x0024, B:85:0x01b5, B:87:0x01b9, B:90:0x01be, B:14:0x002d, B:63:0x0150, B:67:0x015d, B:70:0x0169, B:72:0x016f, B:77:0x017a, B:79:0x0180, B:81:0x018d, B:18:0x0039, B:57:0x0136, B:59:0x013a, B:21:0x0046, B:28:0x00b1, B:30:0x00b9, B:32:0x00bf, B:34:0x00cd, B:36:0x00d5, B:39:0x00dd, B:41:0x00e3, B:52:0x0116, B:54:0x011c, B:60:0x0141, B:42:0x00f6, B:44:0x00fe, B:47:0x0106, B:49:0x010c, B:51:0x0112, B:91:0x01c3, B:93:0x01c9, B:96:0x01d1, B:98:0x01d9, B:101:0x01f1, B:103:0x01f5, B:104:0x01fa, B:106:0x0204, B:109:0x020c, B:112:0x0213, B:114:0x021c, B:116:0x0222, B:118:0x0226, B:120:0x022b, B:119:0x0229, B:24:0x0055), top: B:126:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:115:0x0221  */
        /* JADX WARN: Code duplicated, block: B:118:0x0226 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0016, B:11:0x0024, B:85:0x01b5, B:87:0x01b9, B:90:0x01be, B:14:0x002d, B:63:0x0150, B:67:0x015d, B:70:0x0169, B:72:0x016f, B:77:0x017a, B:79:0x0180, B:81:0x018d, B:18:0x0039, B:57:0x0136, B:59:0x013a, B:21:0x0046, B:28:0x00b1, B:30:0x00b9, B:32:0x00bf, B:34:0x00cd, B:36:0x00d5, B:39:0x00dd, B:41:0x00e3, B:52:0x0116, B:54:0x011c, B:60:0x0141, B:42:0x00f6, B:44:0x00fe, B:47:0x0106, B:49:0x010c, B:51:0x0112, B:91:0x01c3, B:93:0x01c9, B:96:0x01d1, B:98:0x01d9, B:101:0x01f1, B:103:0x01f5, B:104:0x01fa, B:106:0x0204, B:109:0x020c, B:112:0x0213, B:114:0x021c, B:116:0x0222, B:118:0x0226, B:120:0x022b, B:119:0x0229, B:24:0x0055), top: B:126:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:119:0x0229 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0016, B:11:0x0024, B:85:0x01b5, B:87:0x01b9, B:90:0x01be, B:14:0x002d, B:63:0x0150, B:67:0x015d, B:70:0x0169, B:72:0x016f, B:77:0x017a, B:79:0x0180, B:81:0x018d, B:18:0x0039, B:57:0x0136, B:59:0x013a, B:21:0x0046, B:28:0x00b1, B:30:0x00b9, B:32:0x00bf, B:34:0x00cd, B:36:0x00d5, B:39:0x00dd, B:41:0x00e3, B:52:0x0116, B:54:0x011c, B:60:0x0141, B:42:0x00f6, B:44:0x00fe, B:47:0x0106, B:49:0x010c, B:51:0x0112, B:91:0x01c3, B:93:0x01c9, B:96:0x01d1, B:98:0x01d9, B:101:0x01f1, B:103:0x01f5, B:104:0x01fa, B:106:0x0204, B:109:0x020c, B:112:0x0213, B:114:0x021c, B:116:0x0222, B:118:0x0226, B:120:0x022b, B:119:0x0229, B:24:0x0055), top: B:126:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:16:0x0032 A[PHI: r0 r1
  0x0032: PHI (r0v46 net.one97.paytm.passbook.consolidatedtags.domain.usecase.XbU7b) = 
  (r0v35 net.one97.paytm.passbook.consolidatedtags.domain.usecase.XbU7b)
  (r0v60 net.one97.paytm.passbook.consolidatedtags.domain.usecase.XbU7b)
 binds: [B:61:0x014c, B:15:0x0030] A[DONT_GENERATE, DONT_INLINE]
  0x0032: PHI (r1v32 java.lang.Object) = (r1v21 java.lang.Object), (r1v38 java.lang.Object) binds: [B:61:0x014c, B:15:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:30:0x00b9 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0016, B:11:0x0024, B:85:0x01b5, B:87:0x01b9, B:90:0x01be, B:14:0x002d, B:63:0x0150, B:67:0x015d, B:70:0x0169, B:72:0x016f, B:77:0x017a, B:79:0x0180, B:81:0x018d, B:18:0x0039, B:57:0x0136, B:59:0x013a, B:21:0x0046, B:28:0x00b1, B:30:0x00b9, B:32:0x00bf, B:34:0x00cd, B:36:0x00d5, B:39:0x00dd, B:41:0x00e3, B:52:0x0116, B:54:0x011c, B:60:0x0141, B:42:0x00f6, B:44:0x00fe, B:47:0x0106, B:49:0x010c, B:51:0x0112, B:91:0x01c3, B:93:0x01c9, B:96:0x01d1, B:98:0x01d9, B:101:0x01f1, B:103:0x01f5, B:104:0x01fa, B:106:0x0204, B:109:0x020c, B:112:0x0213, B:114:0x021c, B:116:0x0222, B:118:0x0226, B:120:0x022b, B:119:0x0229, B:24:0x0055), top: B:126:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:32:0x00bf A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0016, B:11:0x0024, B:85:0x01b5, B:87:0x01b9, B:90:0x01be, B:14:0x002d, B:63:0x0150, B:67:0x015d, B:70:0x0169, B:72:0x016f, B:77:0x017a, B:79:0x0180, B:81:0x018d, B:18:0x0039, B:57:0x0136, B:59:0x013a, B:21:0x0046, B:28:0x00b1, B:30:0x00b9, B:32:0x00bf, B:34:0x00cd, B:36:0x00d5, B:39:0x00dd, B:41:0x00e3, B:52:0x0116, B:54:0x011c, B:60:0x0141, B:42:0x00f6, B:44:0x00fe, B:47:0x0106, B:49:0x010c, B:51:0x0112, B:91:0x01c3, B:93:0x01c9, B:96:0x01d1, B:98:0x01d9, B:101:0x01f1, B:103:0x01f5, B:104:0x01fa, B:106:0x0204, B:109:0x020c, B:112:0x0213, B:114:0x021c, B:116:0x0222, B:118:0x0226, B:120:0x022b, B:119:0x0229, B:24:0x0055), top: B:126:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:34:0x00cd A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0016, B:11:0x0024, B:85:0x01b5, B:87:0x01b9, B:90:0x01be, B:14:0x002d, B:63:0x0150, B:67:0x015d, B:70:0x0169, B:72:0x016f, B:77:0x017a, B:79:0x0180, B:81:0x018d, B:18:0x0039, B:57:0x0136, B:59:0x013a, B:21:0x0046, B:28:0x00b1, B:30:0x00b9, B:32:0x00bf, B:34:0x00cd, B:36:0x00d5, B:39:0x00dd, B:41:0x00e3, B:52:0x0116, B:54:0x011c, B:60:0x0141, B:42:0x00f6, B:44:0x00fe, B:47:0x0106, B:49:0x010c, B:51:0x0112, B:91:0x01c3, B:93:0x01c9, B:96:0x01d1, B:98:0x01d9, B:101:0x01f1, B:103:0x01f5, B:104:0x01fa, B:106:0x0204, B:109:0x020c, B:112:0x0213, B:114:0x021c, B:116:0x0222, B:118:0x0226, B:120:0x022b, B:119:0x0229, B:24:0x0055), top: B:126:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:36:0x00d5 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0016, B:11:0x0024, B:85:0x01b5, B:87:0x01b9, B:90:0x01be, B:14:0x002d, B:63:0x0150, B:67:0x015d, B:70:0x0169, B:72:0x016f, B:77:0x017a, B:79:0x0180, B:81:0x018d, B:18:0x0039, B:57:0x0136, B:59:0x013a, B:21:0x0046, B:28:0x00b1, B:30:0x00b9, B:32:0x00bf, B:34:0x00cd, B:36:0x00d5, B:39:0x00dd, B:41:0x00e3, B:52:0x0116, B:54:0x011c, B:60:0x0141, B:42:0x00f6, B:44:0x00fe, B:47:0x0106, B:49:0x010c, B:51:0x0112, B:91:0x01c3, B:93:0x01c9, B:96:0x01d1, B:98:0x01d9, B:101:0x01f1, B:103:0x01f5, B:104:0x01fa, B:106:0x0204, B:109:0x020c, B:112:0x0213, B:114:0x021c, B:116:0x0222, B:118:0x0226, B:120:0x022b, B:119:0x0229, B:24:0x0055), top: B:126:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:37:0x00da  */
        /* JADX WARN: Code duplicated, block: B:42:0x00f6 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0016, B:11:0x0024, B:85:0x01b5, B:87:0x01b9, B:90:0x01be, B:14:0x002d, B:63:0x0150, B:67:0x015d, B:70:0x0169, B:72:0x016f, B:77:0x017a, B:79:0x0180, B:81:0x018d, B:18:0x0039, B:57:0x0136, B:59:0x013a, B:21:0x0046, B:28:0x00b1, B:30:0x00b9, B:32:0x00bf, B:34:0x00cd, B:36:0x00d5, B:39:0x00dd, B:41:0x00e3, B:52:0x0116, B:54:0x011c, B:60:0x0141, B:42:0x00f6, B:44:0x00fe, B:47:0x0106, B:49:0x010c, B:51:0x0112, B:91:0x01c3, B:93:0x01c9, B:96:0x01d1, B:98:0x01d9, B:101:0x01f1, B:103:0x01f5, B:104:0x01fa, B:106:0x0204, B:109:0x020c, B:112:0x0213, B:114:0x021c, B:116:0x0222, B:118:0x0226, B:120:0x022b, B:119:0x0229, B:24:0x0055), top: B:126:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:44:0x00fe A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0016, B:11:0x0024, B:85:0x01b5, B:87:0x01b9, B:90:0x01be, B:14:0x002d, B:63:0x0150, B:67:0x015d, B:70:0x0169, B:72:0x016f, B:77:0x017a, B:79:0x0180, B:81:0x018d, B:18:0x0039, B:57:0x0136, B:59:0x013a, B:21:0x0046, B:28:0x00b1, B:30:0x00b9, B:32:0x00bf, B:34:0x00cd, B:36:0x00d5, B:39:0x00dd, B:41:0x00e3, B:52:0x0116, B:54:0x011c, B:60:0x0141, B:42:0x00f6, B:44:0x00fe, B:47:0x0106, B:49:0x010c, B:51:0x0112, B:91:0x01c3, B:93:0x01c9, B:96:0x01d1, B:98:0x01d9, B:101:0x01f1, B:103:0x01f5, B:104:0x01fa, B:106:0x0204, B:109:0x020c, B:112:0x0213, B:114:0x021c, B:116:0x0222, B:118:0x0226, B:120:0x022b, B:119:0x0229, B:24:0x0055), top: B:126:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:45:0x0103  */
        /* JADX WARN: Code duplicated, block: B:47:0x0106 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0016, B:11:0x0024, B:85:0x01b5, B:87:0x01b9, B:90:0x01be, B:14:0x002d, B:63:0x0150, B:67:0x015d, B:70:0x0169, B:72:0x016f, B:77:0x017a, B:79:0x0180, B:81:0x018d, B:18:0x0039, B:57:0x0136, B:59:0x013a, B:21:0x0046, B:28:0x00b1, B:30:0x00b9, B:32:0x00bf, B:34:0x00cd, B:36:0x00d5, B:39:0x00dd, B:41:0x00e3, B:52:0x0116, B:54:0x011c, B:60:0x0141, B:42:0x00f6, B:44:0x00fe, B:47:0x0106, B:49:0x010c, B:51:0x0112, B:91:0x01c3, B:93:0x01c9, B:96:0x01d1, B:98:0x01d9, B:101:0x01f1, B:103:0x01f5, B:104:0x01fa, B:106:0x0204, B:109:0x020c, B:112:0x0213, B:114:0x021c, B:116:0x0222, B:118:0x0226, B:120:0x022b, B:119:0x0229, B:24:0x0055), top: B:126:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:49:0x010c A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0016, B:11:0x0024, B:85:0x01b5, B:87:0x01b9, B:90:0x01be, B:14:0x002d, B:63:0x0150, B:67:0x015d, B:70:0x0169, B:72:0x016f, B:77:0x017a, B:79:0x0180, B:81:0x018d, B:18:0x0039, B:57:0x0136, B:59:0x013a, B:21:0x0046, B:28:0x00b1, B:30:0x00b9, B:32:0x00bf, B:34:0x00cd, B:36:0x00d5, B:39:0x00dd, B:41:0x00e3, B:52:0x0116, B:54:0x011c, B:60:0x0141, B:42:0x00f6, B:44:0x00fe, B:47:0x0106, B:49:0x010c, B:51:0x0112, B:91:0x01c3, B:93:0x01c9, B:96:0x01d1, B:98:0x01d9, B:101:0x01f1, B:103:0x01f5, B:104:0x01fa, B:106:0x0204, B:109:0x020c, B:112:0x0213, B:114:0x021c, B:116:0x0222, B:118:0x0226, B:120:0x022b, B:119:0x0229, B:24:0x0055), top: B:126:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:50:0x0111  */
        /* JADX WARN: Code duplicated, block: B:54:0x011c A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0016, B:11:0x0024, B:85:0x01b5, B:87:0x01b9, B:90:0x01be, B:14:0x002d, B:63:0x0150, B:67:0x015d, B:70:0x0169, B:72:0x016f, B:77:0x017a, B:79:0x0180, B:81:0x018d, B:18:0x0039, B:57:0x0136, B:59:0x013a, B:21:0x0046, B:28:0x00b1, B:30:0x00b9, B:32:0x00bf, B:34:0x00cd, B:36:0x00d5, B:39:0x00dd, B:41:0x00e3, B:52:0x0116, B:54:0x011c, B:60:0x0141, B:42:0x00f6, B:44:0x00fe, B:47:0x0106, B:49:0x010c, B:51:0x0112, B:91:0x01c3, B:93:0x01c9, B:96:0x01d1, B:98:0x01d9, B:101:0x01f1, B:103:0x01f5, B:104:0x01fa, B:106:0x0204, B:109:0x020c, B:112:0x0213, B:114:0x021c, B:116:0x0222, B:118:0x0226, B:120:0x022b, B:119:0x0229, B:24:0x0055), top: B:126:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:56:0x0134  */
        /* JADX WARN: Code duplicated, block: B:59:0x013a A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0016, B:11:0x0024, B:85:0x01b5, B:87:0x01b9, B:90:0x01be, B:14:0x002d, B:63:0x0150, B:67:0x015d, B:70:0x0169, B:72:0x016f, B:77:0x017a, B:79:0x0180, B:81:0x018d, B:18:0x0039, B:57:0x0136, B:59:0x013a, B:21:0x0046, B:28:0x00b1, B:30:0x00b9, B:32:0x00bf, B:34:0x00cd, B:36:0x00d5, B:39:0x00dd, B:41:0x00e3, B:52:0x0116, B:54:0x011c, B:60:0x0141, B:42:0x00f6, B:44:0x00fe, B:47:0x0106, B:49:0x010c, B:51:0x0112, B:91:0x01c3, B:93:0x01c9, B:96:0x01d1, B:98:0x01d9, B:101:0x01f1, B:103:0x01f5, B:104:0x01fa, B:106:0x0204, B:109:0x020c, B:112:0x0213, B:114:0x021c, B:116:0x0222, B:118:0x0226, B:120:0x022b, B:119:0x0229, B:24:0x0055), top: B:126:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:60:0x0141 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0016, B:11:0x0024, B:85:0x01b5, B:87:0x01b9, B:90:0x01be, B:14:0x002d, B:63:0x0150, B:67:0x015d, B:70:0x0169, B:72:0x016f, B:77:0x017a, B:79:0x0180, B:81:0x018d, B:18:0x0039, B:57:0x0136, B:59:0x013a, B:21:0x0046, B:28:0x00b1, B:30:0x00b9, B:32:0x00bf, B:34:0x00cd, B:36:0x00d5, B:39:0x00dd, B:41:0x00e3, B:52:0x0116, B:54:0x011c, B:60:0x0141, B:42:0x00f6, B:44:0x00fe, B:47:0x0106, B:49:0x010c, B:51:0x0112, B:91:0x01c3, B:93:0x01c9, B:96:0x01d1, B:98:0x01d9, B:101:0x01f1, B:103:0x01f5, B:104:0x01fa, B:106:0x0204, B:109:0x020c, B:112:0x0213, B:114:0x021c, B:116:0x0222, B:118:0x0226, B:120:0x022b, B:119:0x0229, B:24:0x0055), top: B:126:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:62:0x014e  */
        /* JADX WARN: Code duplicated, block: B:65:0x015a  */
        /* JADX WARN: Code duplicated, block: B:66:0x015c  */
        /* JADX WARN: Code duplicated, block: B:69:0x0167 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:75:0x0177  */
        /* JADX WARN: Code duplicated, block: B:77:0x017a A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0016, B:11:0x0024, B:85:0x01b5, B:87:0x01b9, B:90:0x01be, B:14:0x002d, B:63:0x0150, B:67:0x015d, B:70:0x0169, B:72:0x016f, B:77:0x017a, B:79:0x0180, B:81:0x018d, B:18:0x0039, B:57:0x0136, B:59:0x013a, B:21:0x0046, B:28:0x00b1, B:30:0x00b9, B:32:0x00bf, B:34:0x00cd, B:36:0x00d5, B:39:0x00dd, B:41:0x00e3, B:52:0x0116, B:54:0x011c, B:60:0x0141, B:42:0x00f6, B:44:0x00fe, B:47:0x0106, B:49:0x010c, B:51:0x0112, B:91:0x01c3, B:93:0x01c9, B:96:0x01d1, B:98:0x01d9, B:101:0x01f1, B:103:0x01f5, B:104:0x01fa, B:106:0x0204, B:109:0x020c, B:112:0x0213, B:114:0x021c, B:116:0x0222, B:118:0x0226, B:120:0x022b, B:119:0x0229, B:24:0x0055), top: B:126:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:80:0x018b  */
        /* JADX WARN: Code duplicated, block: B:83:0x01b1  */
        /* JADX WARN: Code duplicated, block: B:84:0x01b3  */
        /* JADX WARN: Code duplicated, block: B:87:0x01b9 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0016, B:11:0x0024, B:85:0x01b5, B:87:0x01b9, B:90:0x01be, B:14:0x002d, B:63:0x0150, B:67:0x015d, B:70:0x0169, B:72:0x016f, B:77:0x017a, B:79:0x0180, B:81:0x018d, B:18:0x0039, B:57:0x0136, B:59:0x013a, B:21:0x0046, B:28:0x00b1, B:30:0x00b9, B:32:0x00bf, B:34:0x00cd, B:36:0x00d5, B:39:0x00dd, B:41:0x00e3, B:52:0x0116, B:54:0x011c, B:60:0x0141, B:42:0x00f6, B:44:0x00fe, B:47:0x0106, B:49:0x010c, B:51:0x0112, B:91:0x01c3, B:93:0x01c9, B:96:0x01d1, B:98:0x01d9, B:101:0x01f1, B:103:0x01f5, B:104:0x01fa, B:106:0x0204, B:109:0x020c, B:112:0x0213, B:114:0x021c, B:116:0x0222, B:118:0x0226, B:120:0x022b, B:119:0x0229, B:24:0x0055), top: B:126:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:89:0x01bd  */
        /* JADX WARN: Code duplicated, block: B:91:0x01c3 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0016, B:11:0x0024, B:85:0x01b5, B:87:0x01b9, B:90:0x01be, B:14:0x002d, B:63:0x0150, B:67:0x015d, B:70:0x0169, B:72:0x016f, B:77:0x017a, B:79:0x0180, B:81:0x018d, B:18:0x0039, B:57:0x0136, B:59:0x013a, B:21:0x0046, B:28:0x00b1, B:30:0x00b9, B:32:0x00bf, B:34:0x00cd, B:36:0x00d5, B:39:0x00dd, B:41:0x00e3, B:52:0x0116, B:54:0x011c, B:60:0x0141, B:42:0x00f6, B:44:0x00fe, B:47:0x0106, B:49:0x010c, B:51:0x0112, B:91:0x01c3, B:93:0x01c9, B:96:0x01d1, B:98:0x01d9, B:101:0x01f1, B:103:0x01f5, B:104:0x01fa, B:106:0x0204, B:109:0x020c, B:112:0x0213, B:114:0x021c, B:116:0x0222, B:118:0x0226, B:120:0x022b, B:119:0x0229, B:24:0x0055), top: B:126:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:93:0x01c9 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0016, B:11:0x0024, B:85:0x01b5, B:87:0x01b9, B:90:0x01be, B:14:0x002d, B:63:0x0150, B:67:0x015d, B:70:0x0169, B:72:0x016f, B:77:0x017a, B:79:0x0180, B:81:0x018d, B:18:0x0039, B:57:0x0136, B:59:0x013a, B:21:0x0046, B:28:0x00b1, B:30:0x00b9, B:32:0x00bf, B:34:0x00cd, B:36:0x00d5, B:39:0x00dd, B:41:0x00e3, B:52:0x0116, B:54:0x011c, B:60:0x0141, B:42:0x00f6, B:44:0x00fe, B:47:0x0106, B:49:0x010c, B:51:0x0112, B:91:0x01c3, B:93:0x01c9, B:96:0x01d1, B:98:0x01d9, B:101:0x01f1, B:103:0x01f5, B:104:0x01fa, B:106:0x0204, B:109:0x020c, B:112:0x0213, B:114:0x021c, B:116:0x0222, B:118:0x0226, B:120:0x022b, B:119:0x0229, B:24:0x0055), top: B:126:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:94:0x01ce  */
        /* JADX WARN: Code restructure failed: missing block: B:121:0x0239, code lost:
        
            if (r1.emit(r2, r19) == r8) goto L122;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v54 */
        /* JADX WARN: Type inference failed for: r0v61 */
        /* JADX WARN: Type inference failed for: r0v64 */
        /* JADX WARN: Type inference failed for: r15v0 */
        /* JADX WARN: Type inference failed for: r15v1, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r15v2 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 596
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2.RFQ3AA8.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ ah.AAnYcst.MY3jR $month;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(ah.AAnYcst.MY3jR mY3jR, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$month = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserTagSummaryViewModelV2.this.new W7Cnq5(this.$month, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Object value = UserTagSummaryViewModelV2.this.getMonthListState().getValue();
                ah.MY3jR.AAnYcst aAnYcst = value instanceof ah.MY3jR.AAnYcst ? (ah.MY3jR.AAnYcst) value : null;
                if (aAnYcst != null) {
                    UserTagSummaryViewModelV2 userTagSummaryViewModelV2 = UserTagSummaryViewModelV2.this;
                    ah.AAnYcst.MY3jR mY3jR = this.$month;
                    ItX6BnZf itX6BnZf = userTagSummaryViewModelV2._monthListState;
                    ah.MY3jR.AAnYcst aAnYcstAXYSYCVY = ah.MY3jR.AAnYcst.aXYSYCVY(aAnYcst, null, mY3jR, null, 5, null);
                    this.label = 1;
                    if (itX6BnZf.emit(aAnYcstAXYSYCVY, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            UserTagSummaryViewModelV2.this.nextLoadLabel = p050bh.MY3jR.eszJ2B0a.rjljd6i();
            UserTagSummaryViewModelV2.aaT6EaG(UserTagSummaryViewModelV2.this, this.$month, false, 2, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ int $index;
        final /* synthetic */ net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.MY3jR $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.MY3jR mY3jR, int i10, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$state = mY3jR;
            this.$index = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserTagSummaryViewModelV2.this.new XbU7b(this.$state, this.$index, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ItX6BnZf itX6BnZf = UserTagSummaryViewModelV2.this._instrumentFilterState;
                net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.MY3jR mY3jRAXYSYCVY = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.MY3jR.aXYSYCVY(this.$state, null, this.$index, false, 5, null);
                this.label = 1;
                if (itX6BnZf.emit(mY3jRAXYSYCVY, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            UserTagSummaryViewModelV2 userTagSummaryViewModelV2 = UserTagSummaryViewModelV2.this;
            String strELbhX59K = p050bh.MY3jR.eszJ2B0a.eLbhX59K();
            String strValueOf = String.valueOf(this.$index);
            net.one97.paytm.passbook.consolidatedtags.presentation.component.GU39Hcg gU39Hcg = (net.one97.paytm.passbook.consolidatedtags.presentation.component.GU39Hcg) CollectionsKt.getOrNull(this.$state.zDWsfFRp(), this.$index);
            String strEszJ2B0a = gU39Hcg != null ? gU39Hcg.eszJ2B0a() : null;
            if (strEszJ2B0a == null) {
                strEszJ2B0a = "";
            }
            userTagSummaryViewModelV2.ytuWpJ(strELbhX59K, CollectionsKt.arrayListOf(strValueOf, strEszJ2B0a));
            UserTagSummaryViewModelV2 userTagSummaryViewModelV3 = UserTagSummaryViewModelV2.this;
            Object value = userTagSummaryViewModelV3.getMonthListState().getValue();
            ah.MY3jR.AAnYcst aAnYcst = value instanceof ah.MY3jR.AAnYcst ? (ah.MY3jR.AAnYcst) value : null;
            userTagSummaryViewModelV3.rGuJugJ(aAnYcst != null ? aAnYcst.ivfTYNl() : null, false);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public UserTagSummaryViewModelV2(@ApplicationContext Context appContext, net.one97.paytm.passbook.consolidatedtags.domain.usecase.MY3jR monthListUseCase, p232hh.MY3jR tagSummaryRepository, net.one97.paytm.passbook.v2.home.domain.usecase.Lx1jI accountUseCases, net.one97.paytm.passbook.consolidatedtags.domain.usecase.N1vNRFSd computeUseCase, Bh.MY3jR rolloutManager, net.one97.paytm.passbook.budget.domain.usecase.RFQ3AA8 getBudgetSnapshotUseCase) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(monthListUseCase, "monthListUseCase");
        Intrinsics.checkNotNullParameter(tagSummaryRepository, "tagSummaryRepository");
        Intrinsics.checkNotNullParameter(accountUseCases, "accountUseCases");
        Intrinsics.checkNotNullParameter(computeUseCase, "computeUseCase");
        Intrinsics.checkNotNullParameter(rolloutManager, "rolloutManager");
        Intrinsics.checkNotNullParameter(getBudgetSnapshotUseCase, "getBudgetSnapshotUseCase");
        this.appContext = appContext;
        this.monthListUseCase = monthListUseCase;
        this.tagSummaryRepository = tagSummaryRepository;
        this.accountUseCases = accountUseCases;
        this.computeUseCase = computeUseCase;
        this.rolloutManager = rolloutManager;
        this.getBudgetSnapshotUseCase = getBudgetSnapshotUseCase;
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(p020ah.MY3jR.C0275MY3jR.eszJ2B0a);
        this._monthListState = itX6BnZfEszJ2B0a;
        this.monthListState = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
        ItX6BnZf itX6BnZfEszJ2B0a2 = FsJiNjAN.eszJ2B0a(net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.LNd998w.eszJ2B0a);
        this._spendContentState = itX6BnZfEszJ2B0a2;
        this.spendContentState = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a2);
        Boolean bool = Boolean.FALSE;
        ItX6BnZf itX6BnZfEszJ2B0a3 = FsJiNjAN.eszJ2B0a(bool);
        this._ssoTokenError = itX6BnZfEszJ2B0a3;
        this.ssoTokenError = itX6BnZfEszJ2B0a3;
        ItX6BnZf itX6BnZfEszJ2B0a4 = FsJiNjAN.eszJ2B0a(null);
        this._pulseEvents = itX6BnZfEszJ2B0a4;
        this.pulseEvents = itX6BnZfEszJ2B0a4;
        ItX6BnZf itX6BnZfEszJ2B0a5 = FsJiNjAN.eszJ2B0a(new net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.MY3jR(null, 0, false, 7, null));
        this._instrumentFilterState = itX6BnZfEszJ2B0a5;
        this.instrumentFilterState = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a5);
        ItX6BnZf itX6BnZfEszJ2B0a6 = FsJiNjAN.eszJ2B0a(bool);
        this._fallbackToProfile = itX6BnZfEszJ2B0a6;
        this.fallbackToProfile = itX6BnZfEszJ2B0a6;
        this.source = "";
        this.useOption2 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.JQAVH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(UserTagSummaryViewModelV2.ywA25jds(this.njNibPNp));
            }
        });
        this.showExtraRows = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.Lx1jI
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(UserTagSummaryViewModelV2.xtQACAHT(this.njNibPNp));
            }
        });
        p050bh.MY3jR mY3jR = p050bh.MY3jR.eszJ2B0a;
        this.nextLoadLabel = mY3jR.oZ7qYn();
        this.lastLoadStateLabel = mY3jR.oZ7qYn();
    }

    public static /* synthetic */ void aaT6EaG(UserTagSummaryViewModelV2 userTagSummaryViewModelV2, ah.AAnYcst.MY3jR mY3jR, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        userTagSummaryViewModelV2.rGuJugJ(mY3jR, z10);
    }

    private final void m8rcW6(long monthTime) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new LNd998w(monthTime, null), 3, null);
    }

    public static final boolean xtQACAHT(UserTagSummaryViewModelV2 userTagSummaryViewModelV2) {
        return userTagSummaryViewModelV2.rolloutManager.aXYSYCVY("SpendTotalsExtraRows");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ygu2r(ah.AAnYcst.MY3jR month) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new W7Cnq5(month, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ytuWpJ(String action, ArrayList labels) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new GU39Hcg(action, labels, null), 3, null);
    }

    public static final boolean ywA25jds(UserTagSummaryViewModelV2 userTagSummaryViewModelV2) {
        return userTagSummaryViewModelV2.rolloutManager.aXYSYCVY("SpendLegendOption2");
    }

    public final void aJzbOa5L(String monthString, boolean isTagUpdated) {
        Object value = this.monthListState.getValue();
        Object obj = null;
        ah.MY3jR.AAnYcst aAnYcst = value instanceof ah.MY3jR.AAnYcst ? (ah.MY3jR.AAnYcst) value : null;
        if (aAnYcst != null) {
            net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstELbhX59K = aAnYcst.eLbhX59K();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : aAnYcstELbhX59K) {
                if (obj2 instanceof ah.AAnYcst.MY3jR) {
                    arrayList.add(obj2);
                }
            }
            for (Object obj3 : arrayList) {
                ah.AAnYcst.MY3jR mY3jR = (ah.AAnYcst.MY3jR) obj3;
                if (Intrinsics.areEqual(mY3jR.zDWsfFRp() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + mY3jR.osx7Pl0E(), monthString)) {
                    obj = obj3;
                    break;
                }
            }
            ah.AAnYcst.MY3jR mY3jRIvfTYNl = (ah.AAnYcst.MY3jR) obj;
            if (mY3jRIvfTYNl == null) {
                mY3jRIvfTYNl = aAnYcst.ivfTYNl();
            }
            if (mY3jRIvfTYNl != null) {
                if (!Intrinsics.areEqual(mY3jRIvfTYNl, aAnYcst.ivfTYNl()) || isTagUpdated) {
                    ygu2r(mY3jRIvfTYNl);
                }
            }
        }
    }

    public final void ahxwvx7() {
        Object value = this.monthListState.getValue();
        ah.MY3jR.AAnYcst aAnYcst = value instanceof ah.MY3jR.AAnYcst ? (ah.MY3jR.AAnYcst) value : null;
        rGuJugJ(aAnYcst != null ? aAnYcst.ivfTYNl() : null, false);
    }

    public final void cS1hSU() {
        String strJcL6PiUV = jcL6PiUV();
        p050bh.MY3jR mY3jR = p050bh.MY3jR.eszJ2B0a;
        this.lastLoadStateLabel = mY3jR.osx7Pl0E();
        this.lastTagsCount = 0;
        ytuWpJ(mY3jR.aXYSYCVY(), CollectionsKt.arrayListOf(mY3jR.osx7Pl0E(), "0", strJcL6PiUV, this.source, "000", j7Fl83()));
        ytuWpJ(mY3jR.uYRSwDm(), CollectionsKt.arrayListOf(mY3jR.osx7Pl0E(), "0", strJcL6PiUV, this.source));
        this.nextLoadLabel = mY3jR.oZ7qYn();
    }

    public final Object dQccS3(List list, Continuation continuation) {
        Object objEmit = this._instrumentFilterState.emit(new net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.MY3jR(list, 0, false), continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: eGN7m5, reason: from getter */
    public final CWlPQz9u getSpendContentState() {
        return this.spendContentState;
    }

    public final boolean eeGvX4e() {
        return ((Boolean) this.useOption2.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: gUh8W, reason: from getter */
    public final CWlPQz9u getPulseEvents() {
        return this.pulseEvents;
    }

    public final void hOufK(net.one97.paytm.passbook.consolidatedtags.domain.usecase.XbU7b computed, boolean showCta) {
        String strValueOf = String.valueOf(computed.aXYSYCVY().size());
        String strJcL6PiUV = jcL6PiUV();
        this.lastLoadStateLabel = this.nextLoadLabel;
        this.lastTagsCount = computed.aXYSYCVY().size();
        p050bh.MY3jR mY3jR = p050bh.MY3jR.eszJ2B0a;
        ytuWpJ(mY3jR.aXYSYCVY(), CollectionsKt.arrayListOf(this.nextLoadLabel, strValueOf, strJcL6PiUV, this.source, rFPiQv6(computed, showCta), j7Fl83()));
        ytuWpJ(mY3jR.uYRSwDm(), CollectionsKt.arrayListOf(this.nextLoadLabel, strValueOf, strJcL6PiUV, this.source));
        this.nextLoadLabel = mY3jR.oZ7qYn();
    }

    public final String j7Fl83() {
        return eeGvX4e() ? "2" : "1";
    }

    public final String jcL6PiUV() {
        ah.AAnYcst.MY3jR mY3jRIvfTYNl;
        Object value = this.monthListState.getValue();
        ah.MY3jR.AAnYcst aAnYcst = value instanceof ah.MY3jR.AAnYcst ? (ah.MY3jR.AAnYcst) value : null;
        if (aAnYcst == null || (mY3jRIvfTYNl = aAnYcst.ivfTYNl()) == null || !mY3jRIvfTYNl.eszJ2B0a()) {
            return "old";
        }
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstELbhX59K = aAnYcst.eLbhX59K();
        ArrayList arrayList = new ArrayList();
        for (Object obj : aAnYcstELbhX59K) {
            if (obj instanceof ah.AAnYcst.MY3jR) {
                arrayList.add(obj);
            }
        }
        int iIndexOf = arrayList.indexOf(mY3jRIvfTYNl);
        return iIndexOf >= 0 ? String.valueOf(iIndexOf + 1) : "old";
    }

    public final boolean kYt7w() {
        return ((Boolean) this.showExtraRows.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: kwniG, reason: from getter */
    public final CWlPQz9u getSsoTokenError() {
        return this.ssoTokenError;
    }

    /* JADX INFO: renamed from: lJEvO, reason: from getter */
    public final CWlPQz9u getFallbackToProfile() {
        return this.fallbackToProfile;
    }

    public final void mbqfW(int index) {
        net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.MY3jR mY3jR = (net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.MY3jR) this._instrumentFilterState.getValue();
        if (index == mY3jR.eLbhX59K() || index < 0 || index >= mY3jR.zDWsfFRp().size()) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new XbU7b(mY3jR, index, null), 3, null);
    }

    public final void mnnFu() {
        ytuWpJ(p050bh.MY3jR.eszJ2B0a.dUI84(), CollectionsKt.arrayListOf(this.lastLoadStateLabel, String.valueOf(this.lastTagsCount), jcL6PiUV()));
    }

    public final List mpAwBV() {
        Map mapAXYSYCVY;
        net.one97.paytm.passbook.consolidatedtags.presentation.component.GU39Hcg gU39Hcg = (net.one97.paytm.passbook.consolidatedtags.presentation.component.GU39Hcg) CollectionsKt.getOrNull(((net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.MY3jR) this._instrumentFilterState.getValue()).zDWsfFRp(), ((net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.MY3jR) this._instrumentFilterState.getValue()).eLbhX59K());
        if (gU39Hcg == null || (mapAXYSYCVY = gU39Hcg.aXYSYCVY()) == null) {
            return null;
        }
        return CollectionsKt.listOf(mapAXYSYCVY);
    }

    public final void mtvoSHYx(GMtmhHQ profile) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new HicDZW(profile, this, null), 3, null);
    }

    /* JADX INFO: renamed from: nTsRtF9, reason: from getter */
    public final CWlPQz9u getInstrumentFilterState() {
        return this.instrumentFilterState;
    }

    public final boolean o8XBpFs(ah.AAnYcst.MY3jR month) {
        long jEszJ2B0a = BgOcqi.eszJ2B0a.eszJ2B0a();
        return jEszJ2B0a <= month.eLbhX59K() && month.ivfTYNl() <= jEszJ2B0a;
    }

    public final String rFPiQv6(net.one97.paytm.passbook.consolidatedtags.domain.usecase.XbU7b computed, boolean showCta) {
        return (net.one97.paytm.passbook.consolidatedtags.presentation.component.VVpVRy.qLLw0g(((net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.MY3jR) this._instrumentFilterState.getValue()).zDWsfFRp()) ? "1" : "0") + (!computed.osx7Pl0E() ? "1" : "0") + (showCta ? "1" : "0");
    }

    public final void rGuJugJ(ah.AAnYcst.MY3jR month, boolean firePageLoadPulse) {
        if (month == null) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new MY3jR(null), 3, null);
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new AAnYcst(null), 3, null);
        IDClkQ0 iDClkQ0 = this.summaryJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.summaryJob = kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new RFQ3AA8(month, this, firePageLoadPulse, null), 3, null);
    }

    /* JADX INFO: renamed from: rJZoEBN, reason: from getter */
    public final CWlPQz9u getMonthListState() {
        return this.monthListState;
    }

    public final List rOicYIrx(vi.N1vNRFSd.AAnYcst result) {
        p658vi.MY3jR mY3jR;
        List listELbhX59K;
        List listAXYSYCVY = result.aXYSYCVY();
        if (listAXYSYCVY == null || (mY3jR = (p658vi.MY3jR) CollectionsKt.firstOrNull(listAXYSYCVY)) == null || (listELbhX59K = mY3jR.eLbhX59K()) == null) {
            return CollectionsKt.emptyList();
        }
        List listAXYSYCVY2 = net.one97.paytm.passbook.v2.util.W7Cnq5.eszJ2B0a.aXYSYCVY(listELbhX59K);
        if (listAXYSYCVY2 == null) {
            listAXYSYCVY2 = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = listELbhX59K.iterator();
        while (true) {
            String cardType = null;
            if (!it2.hasNext()) {
                break;
            }
            Instrument instrumentOsx7Pl0E = ((p658vi.RFQ3AA8) it2.next()).osx7Pl0E();
            if (instrumentOsx7Pl0E != null) {
                if (instrumentOsx7Pl0E.getFilterIdentifier() == null) {
                    instrumentOsx7Pl0E = null;
                }
                if (instrumentOsx7Pl0E != null) {
                    cardType = instrumentOsx7Pl0E.getCardType();
                }
            }
            if (cardType != null) {
                arrayList.add(cardType);
            }
        }
        List list = listAXYSYCVY2;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            UthFilterValue uthFilterValue = (UthFilterValue) obj;
            String displayName = uthFilterValue.getDisplayName();
            if (displayName == null) {
                displayName = "";
            }
            arrayList2.add(new net.one97.paytm.passbook.consolidatedtags.presentation.component.GU39Hcg(displayName, uthFilterValue.getFilterIdentifier(), (String) CollectionsKt.getOrNull(arrayList, i10)));
            i10 = i11;
        }
        return CollectionsKt.plus((Collection) CollectionsKt.listOf(new net.one97.paytm.passbook.consolidatedtags.presentation.component.GU39Hcg(this.accountUseCases.eLbhX59K().getString(net.one97.paytm.passbook.Gyx10a.pb_spend_all_accounts), null, null)), (Iterable) arrayList2);
    }

    public final void uGNMI(long monthTime, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
        m8rcW6(monthTime);
        zqwV0();
    }

    public final void zqwV0() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new N1vNRFSd(null), 3, null);
    }
}

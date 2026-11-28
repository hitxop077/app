package net.one97.paytm.passbook.tagsummary.presentation.viewmodel;

import Hg.PaymentHistoryResponse;
import Mg.PaymentHistoryTransactionItems;
import Uh.TagSummary;
import Uh.TagSummaryResponse;
import Uh.TagsSummaryData;
import android.content.Context;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import dagger.hilt.android.qualifiers.ApplicationContext;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.ZTkvew3;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.Qq2TyU2J;
import kotlinx.coroutines.flow.RNKsLmd;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.passbook.tagsummary.presentation.views.TagsSummaryActivity;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.Db8eU7XV;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0090\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001BK\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J;\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00142\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u001c¢\u0006\u0004\b!\u0010 J\u001b\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b&\u0010'J\u001d\u0010*\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020%2\u0006\u0010)\u001a\u00020\"¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\"¢\u0006\u0004\b,\u0010-J\u0015\u0010.\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\"¢\u0006\u0004\b.\u0010-J\u0015\u0010/\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\"¢\u0006\u0004\b/\u0010-J\u0017\u00101\u001a\u00020\u001c2\b\u00100\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u001c2\b\u00100\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b3\u00102J\u0017\u00104\u001a\u00020\u001c2\b\u00100\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b4\u00102J\r\u00105\u001a\u00020\u001c¢\u0006\u0004\b5\u0010 J\r\u00106\u001a\u00020\u001c¢\u0006\u0004\b6\u0010 J\r\u00107\u001a\u00020\u001c¢\u0006\u0004\b7\u0010 J\u001d\u0010:\u001a\u00020\u001c2\u0006\u00109\u001a\u0002082\u0006\u0010)\u001a\u00020\"¢\u0006\u0004\b:\u0010;J!\u0010<\u001a\u00020\u001c2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u001cH\u0002¢\u0006\u0004\b>\u0010 J/\u0010C\u001a\u00020B2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020?0$2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010A\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010H\u001a\u00020G2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020\u001c2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bJ\u0010KJ+\u0010N\u001a\u00020\u001c2\b\u0010L\u001a\u0004\u0018\u00010E2\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010M\u001a\u00020GH\u0002¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u001cH\u0002¢\u0006\u0004\bP\u0010 J3\u0010T\u001a\u00020\u001c2\n\b\u0002\u0010R\u001a\u0004\u0018\u00010Q2\n\b\u0002\u0010S\u001a\u0004\u0018\u00010Q2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010EH\u0002¢\u0006\u0004\bT\u0010UJ#\u0010X\u001a\u00020\u001c2\b\u0010W\u001a\u0004\u0018\u00010V2\b\u0010F\u001a\u0004\u0018\u00010EH\u0002¢\u0006\u0004\bX\u0010YJ;\u0010\\\u001a\u00020\u001c2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020Z0$2\b\u0010R\u001a\u0004\u0018\u00010[2\b\u0010S\u001a\u0004\u0018\u00010Q2\b\u0010F\u001a\u0004\u0018\u00010EH\u0002¢\u0006\u0004\b\\\u0010]J9\u0010b\u001a\u00020\u001c2\u0006\u0010^\u001a\u00020\u00142 \b\u0002\u0010a\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010_j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u0001``H\u0002¢\u0006\u0004\bb\u0010cJ7\u0010f\u001a\u00020\u001c2\b\u0010e\u001a\u0004\u0018\u00010d2\b\u0010R\u001a\u0004\u0018\u00010Q2\b\u0010S\u001a\u0004\u0018\u00010Q2\b\u0010F\u001a\u0004\u0018\u00010EH\u0002¢\u0006\u0004\bf\u0010gJ-\u0010h\u001a\u00020\u001c2\b\u0010R\u001a\u0004\u0018\u00010Q2\b\u0010S\u001a\u0004\u0018\u00010Q2\b\u0010F\u001a\u0004\u0018\u00010EH\u0002¢\u0006\u0004\bh\u0010UJ\u000f\u0010i\u001a\u000208H\u0002¢\u0006\u0004\bi\u0010jJ\u001f\u0010k\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020%2\u0006\u0010)\u001a\u00020\"H\u0002¢\u0006\u0004\bk\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u001c\u0010\u0080\u0001\u001a\u00020G8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007fR\u001f\u0010\u0085\u0001\u001a\n\u0012\u0005\u0012\u00030\u0082\u00010\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R$\u0010\u008b\u0001\u001a\n\u0012\u0005\u0012\u00030\u0082\u00010\u0086\u00018\u0006¢\u0006\u0010\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001f\u0010\u008e\u0001\u001a\n\u0012\u0005\u0012\u00030\u008c\u00010\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u0084\u0001R$\u0010\u0091\u0001\u001a\n\u0012\u0005\u0012\u00030\u008c\u00010\u0086\u00018\u0006¢\u0006\u0010\n\u0006\b\u008f\u0001\u0010\u0088\u0001\u001a\u0006\b\u0090\u0001\u0010\u008a\u0001R\u001f\u0010\u0094\u0001\u001a\n\u0012\u0005\u0012\u00030\u0092\u00010\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0084\u0001R$\u0010\u0097\u0001\u001a\n\u0012\u0005\u0012\u00030\u0092\u00010\u0086\u00018\u0006¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0088\u0001\u001a\u0006\b\u0096\u0001\u0010\u008a\u0001R\u001e\u0010\u0099\u0001\u001a\t\u0012\u0004\u0012\u00020G0\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0084\u0001R#\u0010\u009c\u0001\u001a\t\u0012\u0004\u0012\u00020G0\u0086\u00018\u0006¢\u0006\u0010\n\u0006\b\u009a\u0001\u0010\u0088\u0001\u001a\u0006\b\u009b\u0001\u0010\u008a\u0001RE\u0010\u009f\u0001\u001a0\u0012+\u0012)\u0012\u0004\u0012\u00020\u0014\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010_j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u0001``\u0018\u00010\u009d\u00010\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u0084\u0001RJ\u0010¢\u0001\u001a0\u0012+\u0012)\u0012\u0004\u0012\u00020\u0014\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010_j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u0001``\u0018\u00010\u009d\u00010\u0086\u00018\u0006¢\u0006\u0010\n\u0006\b \u0001\u0010\u0088\u0001\u001a\u0006\b¡\u0001\u0010\u008a\u0001R\u0018\u0010\u0019\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u001b\u0010¦\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¤\u0001R\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¤\u0001R\u001b\u0010ª\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u001f\u0010\u00ad\u0001\u001a\n\u0012\u0005\u0012\u00030«\u00010\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¬\u0001\u0010\u0084\u0001R$\u0010°\u0001\u001a\n\u0012\u0005\u0012\u00030«\u00010\u0086\u00018\u0006¢\u0006\u0010\n\u0006\b®\u0001\u0010\u0088\u0001\u001a\u0006\b¯\u0001\u0010\u008a\u0001R\u001f\u0010µ\u0001\u001a\n\u0012\u0005\u0012\u00030²\u00010±\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R$\u0010»\u0001\u001a\n\u0012\u0005\u0012\u00030²\u00010¶\u00018\u0006¢\u0006\u0010\n\u0006\b·\u0001\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001R%\u0010¿\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140$8FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b¼\u0001\u0010}\u001a\u0006\b½\u0001\u0010¾\u0001R\u001c\u0010Ã\u0001\u001a\u0005\u0018\u00010À\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R\u001c\u0010Å\u0001\u001a\u0005\u0018\u00010À\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010Â\u0001R\u0019\u0010È\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R\u0016\u0010Ë\u0001\u001a\u0004\u0018\u00010\u00148F¢\u0006\b\u001a\u0006\bÉ\u0001\u0010Ê\u0001¨\u0006Ì\u0001"}, d2 = {"Lnet/one97/paytm/passbook/tagsummary/presentation/viewmodel/TagsSummaryViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lnet/one97/paytm/passbook/consolidatedtags/domain/usecase/MY3jR;", "monthListUseCase", "LWh/MY3jR;", "tagSummaryRepository", "LWh/AAnYcst;", "transactionRepository", "Lnet/one97/paytm/passbook/hideunhidetxn/domain/usecase/MY3jR;", "hideUnHideTxnUseCase", "Lnet/one97/paytm/passbook/v2/util/RFQ3AA8;", "contextUseCase", "LBh/MY3jR;", "rolloutManager", "Lnet/one97/paytm/passbook/budget/domain/usecase/RFQ3AA8;", "getBudgetSnapshotUseCase", "Landroid/content/Context;", "appContext", "<init>", "(Lnet/one97/paytm/passbook/consolidatedtags/domain/usecase/MY3jR;LWh/MY3jR;LWh/AAnYcst;Lnet/one97/paytm/passbook/hideunhidetxn/domain/usecase/MY3jR;Lnet/one97/paytm/passbook/v2/util/RFQ3AA8;LBh/MY3jR;Lnet/one97/paytm/passbook/budget/domain/usecase/RFQ3AA8;Landroid/content/Context;)V", "", TagsSummaryActivity.EXTRA_TAG_NAME, "selectedMonthName", "", "txnDate", "source", "", TagsSummaryActivity.EXTRA_TAG_AMOUNT, "", "e6rmnLZn", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/Double;)V", "l7N8t", "()V", "pOWyalWZ", "LMg/GU39Hcg;", "txn", "", "Lgi/LNd998w;", "ywA25jds", "(LMg/GU39Hcg;)Ljava/util/List;", TooltipItemAddressModel.TYPE_ITEM, "transaction", "sjlceay", "(Lgi/LNd998w;LMg/GU39Hcg;)V", "p9kPGd", "(LMg/GU39Hcg;)V", "uGNMI", "m9CVKvQy", "txnId", "cSLNcU", "(Ljava/lang/String;)V", "hLnhOuCL", "um2Aw", "mVyDwN", "c8t6q", "mam7B", "", "listIndex", "rJf1uA1G", "(ILMg/GU39Hcg;)V", "aJzbOa5L", "(Ljava/lang/String;J)V", "mVdmkF", "LUh/MY3jR;", "items", "categoryBudget", "Lah/RFQ3AA8;", "eeGvX4e", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Double;)Lah/RFQ3AA8;", "Lah/AAnYcst$MY3jR;", "month", "", "nMgzJAb", "(Lah/AAnYcst$MY3jR;)Z", "kD6QDVn", "(Lah/AAnYcst$MY3jR;)V", "selectedMonth", "isActionRefresh", "mnnFu", "(Lah/AAnYcst$MY3jR;Ljava/lang/String;Z)V", "smw6jwGK", "Lcom/google/gson/JsonObject;", "paginationParams", "extendedInfo", "zqwV0", "(Lcom/google/gson/JsonObject;Lcom/google/gson/JsonObject;Lah/AAnYcst$MY3jR;)V", "LHg/JmXmcSi;", "data", "jG8vLKI", "(LHg/JmXmcSi;Lah/AAnYcst$MY3jR;)V", "LMg/JmXmcSi;", "Lcom/google/gson/JsonElement;", "sgsBv", "(Ljava/util/List;Lcom/google/gson/JsonElement;Lcom/google/gson/JsonObject;Lah/AAnYcst$MY3jR;)V", "action", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "qIyFhFZs", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "Lcom/paytm/network/model/NetworkCustomError;", "networkCustomError", "ewis9", "(Lcom/paytm/network/model/NetworkCustomError;Lcom/google/gson/JsonObject;Lcom/google/gson/JsonObject;Lah/AAnYcst$MY3jR;)V", "ahxwvx7", "xtQACAHT", "()I", "o8XBpFs", "njNibPNp", "Lnet/one97/paytm/passbook/consolidatedtags/domain/usecase/MY3jR;", "vo5p9AUA", "LWh/MY3jR;", "gmzPK", "LWh/AAnYcst;", "zYD7SXW6", "Lnet/one97/paytm/passbook/hideunhidetxn/domain/usecase/MY3jR;", "xINpNt2d", "Lnet/one97/paytm/passbook/v2/util/RFQ3AA8;", "fdmP9GD", "LBh/MY3jR;", "vskcqLTQ", "Lnet/one97/paytm/passbook/budget/domain/usecase/RFQ3AA8;", "pz7TsV", "Landroid/content/Context;", "dNE3s", "Lkotlin/Lazy;", "wbdsoq", "()Z", "isRevampEnabled", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lah/MY3jR;", "i2VlO", "Lkotlinx/coroutines/flow/ItX6BnZf;", "_monthListState", "Lkotlinx/coroutines/flow/CWlPQz9u;", "zigsCJW", "Lkotlinx/coroutines/flow/CWlPQz9u;", "ytuWpJ", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "monthListState", "Lah/LNd998w;", "ca3iT", "_tagSummaryState", "bBHqyf", "lfkSI", "tagSummaryState", "Lah/N1vNRFSd;", "xnFvJEz", "_transactionListState", "cOkM2", "nuVNgEgU", "transactionListState", "sRtu3PUY", "_txnSSOTokenError", "ytgMq", "xh7Miikf", "txnSSOTokenError", "Lkotlin/Pair;", "lw3QOa", "_pulseEvents", "qLTwSRg", "mtvoSHYx", "pulseEvents", "kEFka3", "Ljava/lang/String;", "nhkrxQ", "labelTagLoaded", "gzG2nSGx", "aunfN", "Ljava/lang/Double;", "navigationTagAmount", "Lnet/one97/paytm/passbook/tagsummary/presentation/viewmodel/MY3jR;", "lxTJQA", "_hideTransactionState", "c7YX1WU9", "mpAwBV", "hideTransactionState", "Lkotlinx/coroutines/flow/AliKj1I;", "Lnet/one97/paytm/passbook/tagsummary/presentation/viewmodel/AAnYcst;", "unpHX", "Lkotlinx/coroutines/flow/AliKj1I;", "_swipeActionEvents", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "jac3rpKK", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "j7Fl83", "()Lkotlinx/coroutines/flow/Qq2TyU2J;", "swipeActionEvents", "egwiL", "rFPiQv6", "()Ljava/util/List;", "swipeItemsList", "Lkotlinx/coroutines/IDClkQ0;", "hPPIn", "Lkotlinx/coroutines/IDClkQ0;", "tagSummaryJob", "tEbMphw", "transactionsJob", "vzUOf", "J", "nameLogoFetchTime", "ygu2r", "()Ljava/lang/String;", "currentTagName", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TagsSummaryViewModel extends Q5YIo {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public Double navigationTagAmount;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final CWlPQz9u tagSummaryState;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public final CWlPQz9u hideTransactionState;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final CWlPQz9u transactionListState;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final ItX6BnZf _tagSummaryState;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Lazy isRevampEnabled;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public final Lazy swipeItemsList;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Bh.MY3jR rolloutManager;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Wh.AAnYcst transactionRepository;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public String tagName;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public IDClkQ0 tagSummaryJob;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final ItX6BnZf _monthListState;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public final Qq2TyU2J swipeActionEvents;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public String source;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final ItX6BnZf _pulseEvents;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public final ItX6BnZf _hideTransactionState;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public String labelTagLoaded;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final net.one97.paytm.passbook.consolidatedtags.domain.usecase.MY3jR monthListUseCase;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Context appContext;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final CWlPQz9u pulseEvents;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final ItX6BnZf _txnSSOTokenError;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public IDClkQ0 transactionsJob;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public final AliKj1I _swipeActionEvents;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Wh.MY3jR tagSummaryRepository;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final net.one97.paytm.passbook.budget.domain.usecase.RFQ3AA8 getBudgetSnapshotUseCase;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public long nameLogoFetchTime;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final net.one97.paytm.passbook.v2.util.RFQ3AA8 contextUseCase;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final ItX6BnZf _transactionListState;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final CWlPQz9u txnSSOTokenError;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final net.one97.paytm.passbook.hideunhidetxn.domain.usecase.MY3jR hideUnHideTxnUseCase;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final CWlPQz9u monthListState;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ JsonObject $extendedInfo;
        final /* synthetic */ ah.AAnYcst.MY3jR $month;
        final /* synthetic */ JsonObject $paginationParams;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ TagsSummaryViewModel this$0;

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
        public AAnYcst(JsonObject jsonObject, TagsSummaryViewModel tagsSummaryViewModel, ah.AAnYcst.MY3jR mY3jR, JsonObject jsonObject2, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$paginationParams = jsonObject;
            this.this$0 = tagsSummaryViewModel;
            this.$month = mY3jR;
            this.$extendedInfo = jsonObject2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$paginationParams, this.this$0, this.$month, this.$extendedInfo, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:76:0x0183, code lost:
        
            if (r0.emit(r2, r19) == r3) goto L77;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 430
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.tagsummary.presentation.viewmodel.TagsSummaryViewModel.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r extends SuspendLambda implements Function2 {
        int label;

        public AXWzg4r(Continuation<? super AXWzg4r> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TagsSummaryViewModel.this.new AXWzg4r(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ItX6BnZf itX6BnZf = TagsSummaryViewModel.this._hideTransactionState;
                net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR.RFQ3AA8 rfq3aa8 = net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR.RFQ3AA8.eszJ2B0a;
                this.label = 1;
                if (itX6BnZf.emit(rfq3aa8, this) == coroutine_suspended) {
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
            return ((AXWzg4r) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(String str, Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TagsSummaryViewModel.this.new Bv3FS(this.$url, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AliKj1I aliKj1I = TagsSummaryViewModel.this._swipeActionEvents;
                net.one97.paytm.passbook.tagsummary.presentation.viewmodel.AAnYcst.C1770AAnYcst c1770AAnYcst = new net.one97.paytm.passbook.tagsummary.presentation.viewmodel.AAnYcst.C1770AAnYcst(this.$url);
                this.label = 1;
                if (aliKj1I.emit(c1770AAnYcst, this) == coroutine_suspended) {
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
        final /* synthetic */ String $txnId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(String str, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$txnId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TagsSummaryViewModel.this.new GU39Hcg(this.$txnId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                TagsSummaryViewModel.this.um2Aw(this.$txnId);
                ItX6BnZf itX6BnZf = TagsSummaryViewModel.this._hideTransactionState;
                net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR.N1vNRFSd n1vNRFSd = new net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR.N1vNRFSd(this.$txnId);
                this.label = 1;
                if (itX6BnZf.emit(n1vNRFSd, this) == coroutine_suspended) {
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
    public static final class Gyx10a extends SuspendLambda implements Function2 {
        Object L$0;
        Object L$1;
        int label;

        public Gyx10a(Continuation<? super Gyx10a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TagsSummaryViewModel.this.new Gyx10a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ah.AAnYcst.MY3jR mY3jRIvfTYNl;
            TagsSummaryViewModel tagsSummaryViewModel;
            ah.AAnYcst.MY3jR mY3jR;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Object value = TagsSummaryViewModel.this._monthListState.getValue();
                ah.MY3jR.AAnYcst aAnYcst = value instanceof ah.MY3jR.AAnYcst ? (ah.MY3jR.AAnYcst) value : null;
                if (aAnYcst != null && (mY3jRIvfTYNl = aAnYcst.ivfTYNl()) != null) {
                    TagsSummaryViewModel tagsSummaryViewModel2 = TagsSummaryViewModel.this;
                    String str = tagsSummaryViewModel2.tagName;
                    if (str == null) {
                        str = "";
                    }
                    TagsSummaryViewModel.mbqfW(tagsSummaryViewModel2, mY3jRIvfTYNl, str, false, 4, null);
                    ItX6BnZf itX6BnZf = tagsSummaryViewModel2._transactionListState;
                    ah.N1vNRFSd.AAnYcst aAnYcst2 = ah.N1vNRFSd.AAnYcst.eszJ2B0a;
                    this.L$0 = tagsSummaryViewModel2;
                    this.L$1 = mY3jRIvfTYNl;
                    this.label = 1;
                    if (itX6BnZf.emit(aAnYcst2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    tagsSummaryViewModel = tagsSummaryViewModel2;
                    mY3jR = mY3jRIvfTYNl;
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ah.AAnYcst.MY3jR mY3jR2 = (ah.AAnYcst.MY3jR) this.L$1;
            TagsSummaryViewModel tagsSummaryViewModel3 = (TagsSummaryViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
            mY3jR = mY3jR2;
            tagsSummaryViewModel = tagsSummaryViewModel3;
            TagsSummaryViewModel.jcL6PiUV(tagsSummaryViewModel, null, null, mY3jR, 3, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Gyx10a) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ ah.AAnYcst.MY3jR $month;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(ah.AAnYcst.MY3jR mY3jR, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$month = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TagsSummaryViewModel.this.new HicDZW(this.$month, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TagsSummaryViewModel tagsSummaryViewModel;
            ah.AAnYcst.MY3jR mY3jR;
            TagsSummaryViewModel tagsSummaryViewModel2;
            ah.AAnYcst.MY3jR mY3jR2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    ah.AAnYcst.MY3jR mY3jR3 = (ah.AAnYcst.MY3jR) this.L$1;
                    TagsSummaryViewModel tagsSummaryViewModel3 = (TagsSummaryViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    mY3jR = mY3jR3;
                    tagsSummaryViewModel = tagsSummaryViewModel3;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ah.AAnYcst.MY3jR mY3jR4 = (ah.AAnYcst.MY3jR) this.L$1;
                    tagsSummaryViewModel2 = (TagsSummaryViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    mY3jR2 = mY3jR4;
                }
                TagsSummaryViewModel.jcL6PiUV(tagsSummaryViewModel2, null, null, mY3jR2, 3, null);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            Object value = TagsSummaryViewModel.this.getMonthListState().getValue();
            ah.MY3jR.AAnYcst aAnYcst = value instanceof ah.MY3jR.AAnYcst ? (ah.MY3jR.AAnYcst) value : null;
            if (aAnYcst != null) {
                TagsSummaryViewModel tagsSummaryViewModel4 = TagsSummaryViewModel.this;
                ah.AAnYcst.MY3jR mY3jR5 = this.$month;
                ItX6BnZf itX6BnZf = tagsSummaryViewModel4._monthListState;
                ah.MY3jR.AAnYcst aAnYcstAXYSYCVY = ah.MY3jR.AAnYcst.aXYSYCVY(aAnYcst, null, mY3jR5, null, 5, null);
                this.L$0 = tagsSummaryViewModel4;
                this.L$1 = mY3jR5;
                this.label = 1;
                if (itX6BnZf.emit(aAnYcstAXYSYCVY, this) != coroutine_suspended) {
                    tagsSummaryViewModel = tagsSummaryViewModel4;
                    mY3jR = mY3jR5;
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
            tagsSummaryViewModel.labelTagLoaded = p050bh.MY3jR.eszJ2B0a.rjljd6i();
            tagsSummaryViewModel.navigationTagAmount = null;
            tagsSummaryViewModel.nameLogoFetchTime = 0L;
            IDClkQ0 iDClkQ0 = tagsSummaryViewModel.tagSummaryJob;
            if (iDClkQ0 != null) {
                IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
            }
            IDClkQ0 iDClkQ1 = tagsSummaryViewModel.transactionsJob;
            if (iDClkQ1 != null) {
                IDClkQ0.MY3jR.eszJ2B0a(iDClkQ1, null, 1, null);
            }
            String str = tagsSummaryViewModel.tagName;
            if (str == null) {
                str = "";
            }
            TagsSummaryViewModel.mbqfW(tagsSummaryViewModel, mY3jR, str, false, 4, null);
            ItX6BnZf itX6BnZf2 = tagsSummaryViewModel._transactionListState;
            ah.N1vNRFSd.AAnYcst aAnYcst2 = ah.N1vNRFSd.AAnYcst.eszJ2B0a;
            this.L$0 = tagsSummaryViewModel;
            this.L$1 = mY3jR;
            this.label = 2;
            if (itX6BnZf2.emit(aAnYcst2, this) != coroutine_suspended) {
                tagsSummaryViewModel2 = tagsSummaryViewModel;
                mY3jR2 = mY3jR;
                TagsSummaryViewModel.jcL6PiUV(tagsSummaryViewModel2, null, null, mY3jR2, 3, null);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ PaymentHistoryTransactionItems $transaction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(PaymentHistoryTransactionItems paymentHistoryTransactionItems, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$transaction = paymentHistoryTransactionItems;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TagsSummaryViewModel.this.new JQAVH(this.$transaction, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ItX6BnZf itX6BnZf = TagsSummaryViewModel.this._hideTransactionState;
                net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR.LNd998w lNd998w = new net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR.LNd998w(this.$transaction.getTxnId());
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
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JmXmcSi extends SuspendLambda implements Function2 {
        final /* synthetic */ String $action;
        final /* synthetic */ ArrayList<String> $labels;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JmXmcSi(String str, ArrayList<String> arrayList, Continuation<? super JmXmcSi> continuation) {
            super(2, continuation);
            this.$action = str;
            this.$labels = arrayList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TagsSummaryViewModel.this.new JmXmcSi(this.$action, this.$labels, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ItX6BnZf itX6BnZf = TagsSummaryViewModel.this._pulseEvents;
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
            return ((JmXmcSi) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isActionRefresh;
        final /* synthetic */ ah.AAnYcst.MY3jR $selectedMonth;
        final /* synthetic */ String $tagName;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        final /* synthetic */ TagsSummaryViewModel this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ String $monthKey;
            int label;
            final /* synthetic */ TagsSummaryViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(TagsSummaryViewModel tagsSummaryViewModel, String str, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = tagsSummaryViewModel;
                this.$monthKey = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$monthKey, continuation);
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
                Object objEszJ2B0a = rfq3aa8.eszJ2B0a(str, true, this);
                return objEszJ2B0a == coroutine_suspended ? coroutine_suspended : objEszJ2B0a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Tg.MY3jR> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(ah.AAnYcst.MY3jR mY3jR, TagsSummaryViewModel tagsSummaryViewModel, boolean z10, String str, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$selectedMonth = mY3jR;
            this.this$0 = tagsSummaryViewModel;
            this.$isActionRefresh = z10;
            this.$tagName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            LNd998w lNd998w = new LNd998w(this.$selectedMonth, this.this$0, this.$isActionRefresh, this.$tagName, continuation);
            lNd998w.L$0 = obj;
            return lNd998w;
        }

        /* JADX WARN: Code duplicated, block: B:100:0x029a  */
        /* JADX WARN: Code duplicated, block: B:126:0x0314  */
        /* JADX WARN: Code duplicated, block: B:135:0x0355 A[Catch: Exception -> 0x002b, TryCatch #0 {Exception -> 0x002b, blocks: (B:7:0x0024, B:133:0x034f, B:135:0x0355, B:136:0x035e, B:138:0x0364, B:140:0x037a, B:142:0x0380, B:144:0x0386, B:146:0x038c, B:147:0x038e, B:149:0x0394, B:151:0x039a, B:153:0x03a0, B:154:0x03a2, B:157:0x03b9, B:158:0x03c8, B:12:0x003a, B:15:0x0051, B:78:0x022e, B:82:0x023b, B:83:0x0246, B:85:0x0250, B:87:0x025e, B:89:0x0264, B:94:0x026f, B:18:0x006e, B:74:0x0214, B:21:0x0085, B:56:0x01af, B:58:0x01b9, B:60:0x01bf, B:62:0x01c5, B:65:0x01cd, B:67:0x01d7, B:69:0x01dd, B:102:0x02a0, B:103:0x02a3, B:104:0x02bb, B:106:0x02c1, B:109:0x02d1, B:111:0x02d9, B:120:0x02fe, B:121:0x0301, B:123:0x0307, B:125:0x030d, B:127:0x0316, B:114:0x02ea, B:116:0x02f4, B:118:0x02f9, B:128:0x032b, B:159:0x03cc, B:161:0x03d5, B:162:0x03f3, B:24:0x009f, B:48:0x0151, B:50:0x0177, B:52:0x018e, B:29:0x00ce, B:31:0x00d2, B:33:0x00e4, B:35:0x00e8, B:40:0x0109, B:42:0x010d, B:45:0x0138), top: B:167:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:138:0x0364 A[Catch: Exception -> 0x002b, TryCatch #0 {Exception -> 0x002b, blocks: (B:7:0x0024, B:133:0x034f, B:135:0x0355, B:136:0x035e, B:138:0x0364, B:140:0x037a, B:142:0x0380, B:144:0x0386, B:146:0x038c, B:147:0x038e, B:149:0x0394, B:151:0x039a, B:153:0x03a0, B:154:0x03a2, B:157:0x03b9, B:158:0x03c8, B:12:0x003a, B:15:0x0051, B:78:0x022e, B:82:0x023b, B:83:0x0246, B:85:0x0250, B:87:0x025e, B:89:0x0264, B:94:0x026f, B:18:0x006e, B:74:0x0214, B:21:0x0085, B:56:0x01af, B:58:0x01b9, B:60:0x01bf, B:62:0x01c5, B:65:0x01cd, B:67:0x01d7, B:69:0x01dd, B:102:0x02a0, B:103:0x02a3, B:104:0x02bb, B:106:0x02c1, B:109:0x02d1, B:111:0x02d9, B:120:0x02fe, B:121:0x0301, B:123:0x0307, B:125:0x030d, B:127:0x0316, B:114:0x02ea, B:116:0x02f4, B:118:0x02f9, B:128:0x032b, B:159:0x03cc, B:161:0x03d5, B:162:0x03f3, B:24:0x009f, B:48:0x0151, B:50:0x0177, B:52:0x018e, B:29:0x00ce, B:31:0x00d2, B:33:0x00e4, B:35:0x00e8, B:40:0x0109, B:42:0x010d, B:45:0x0138), top: B:167:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:142:0x0380 A[Catch: Exception -> 0x002b, TryCatch #0 {Exception -> 0x002b, blocks: (B:7:0x0024, B:133:0x034f, B:135:0x0355, B:136:0x035e, B:138:0x0364, B:140:0x037a, B:142:0x0380, B:144:0x0386, B:146:0x038c, B:147:0x038e, B:149:0x0394, B:151:0x039a, B:153:0x03a0, B:154:0x03a2, B:157:0x03b9, B:158:0x03c8, B:12:0x003a, B:15:0x0051, B:78:0x022e, B:82:0x023b, B:83:0x0246, B:85:0x0250, B:87:0x025e, B:89:0x0264, B:94:0x026f, B:18:0x006e, B:74:0x0214, B:21:0x0085, B:56:0x01af, B:58:0x01b9, B:60:0x01bf, B:62:0x01c5, B:65:0x01cd, B:67:0x01d7, B:69:0x01dd, B:102:0x02a0, B:103:0x02a3, B:104:0x02bb, B:106:0x02c1, B:109:0x02d1, B:111:0x02d9, B:120:0x02fe, B:121:0x0301, B:123:0x0307, B:125:0x030d, B:127:0x0316, B:114:0x02ea, B:116:0x02f4, B:118:0x02f9, B:128:0x032b, B:159:0x03cc, B:161:0x03d5, B:162:0x03f3, B:24:0x009f, B:48:0x0151, B:50:0x0177, B:52:0x018e, B:29:0x00ce, B:31:0x00d2, B:33:0x00e4, B:35:0x00e8, B:40:0x0109, B:42:0x010d, B:45:0x0138), top: B:167:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:145:0x038b  */
        /* JADX WARN: Code duplicated, block: B:149:0x0394 A[Catch: Exception -> 0x002b, TryCatch #0 {Exception -> 0x002b, blocks: (B:7:0x0024, B:133:0x034f, B:135:0x0355, B:136:0x035e, B:138:0x0364, B:140:0x037a, B:142:0x0380, B:144:0x0386, B:146:0x038c, B:147:0x038e, B:149:0x0394, B:151:0x039a, B:153:0x03a0, B:154:0x03a2, B:157:0x03b9, B:158:0x03c8, B:12:0x003a, B:15:0x0051, B:78:0x022e, B:82:0x023b, B:83:0x0246, B:85:0x0250, B:87:0x025e, B:89:0x0264, B:94:0x026f, B:18:0x006e, B:74:0x0214, B:21:0x0085, B:56:0x01af, B:58:0x01b9, B:60:0x01bf, B:62:0x01c5, B:65:0x01cd, B:67:0x01d7, B:69:0x01dd, B:102:0x02a0, B:103:0x02a3, B:104:0x02bb, B:106:0x02c1, B:109:0x02d1, B:111:0x02d9, B:120:0x02fe, B:121:0x0301, B:123:0x0307, B:125:0x030d, B:127:0x0316, B:114:0x02ea, B:116:0x02f4, B:118:0x02f9, B:128:0x032b, B:159:0x03cc, B:161:0x03d5, B:162:0x03f3, B:24:0x009f, B:48:0x0151, B:50:0x0177, B:52:0x018e, B:29:0x00ce, B:31:0x00d2, B:33:0x00e4, B:35:0x00e8, B:40:0x0109, B:42:0x010d, B:45:0x0138), top: B:167:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:152:0x039f  */
        /* JADX WARN: Code duplicated, block: B:156:0x03b7  */
        /* JADX WARN: Code duplicated, block: B:161:0x03d5 A[Catch: Exception -> 0x002b, TryCatch #0 {Exception -> 0x002b, blocks: (B:7:0x0024, B:133:0x034f, B:135:0x0355, B:136:0x035e, B:138:0x0364, B:140:0x037a, B:142:0x0380, B:144:0x0386, B:146:0x038c, B:147:0x038e, B:149:0x0394, B:151:0x039a, B:153:0x03a0, B:154:0x03a2, B:157:0x03b9, B:158:0x03c8, B:12:0x003a, B:15:0x0051, B:78:0x022e, B:82:0x023b, B:83:0x0246, B:85:0x0250, B:87:0x025e, B:89:0x0264, B:94:0x026f, B:18:0x006e, B:74:0x0214, B:21:0x0085, B:56:0x01af, B:58:0x01b9, B:60:0x01bf, B:62:0x01c5, B:65:0x01cd, B:67:0x01d7, B:69:0x01dd, B:102:0x02a0, B:103:0x02a3, B:104:0x02bb, B:106:0x02c1, B:109:0x02d1, B:111:0x02d9, B:120:0x02fe, B:121:0x0301, B:123:0x0307, B:125:0x030d, B:127:0x0316, B:114:0x02ea, B:116:0x02f4, B:118:0x02f9, B:128:0x032b, B:159:0x03cc, B:161:0x03d5, B:162:0x03f3, B:24:0x009f, B:48:0x0151, B:50:0x0177, B:52:0x018e, B:29:0x00ce, B:31:0x00d2, B:33:0x00e4, B:35:0x00e8, B:40:0x0109, B:42:0x010d, B:45:0x0138), top: B:167:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:169:0x038e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:170:0x037a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:38:0x0105  */
        /* JADX WARN: Code duplicated, block: B:50:0x0177 A[Catch: Exception -> 0x002b, TryCatch #0 {Exception -> 0x002b, blocks: (B:7:0x0024, B:133:0x034f, B:135:0x0355, B:136:0x035e, B:138:0x0364, B:140:0x037a, B:142:0x0380, B:144:0x0386, B:146:0x038c, B:147:0x038e, B:149:0x0394, B:151:0x039a, B:153:0x03a0, B:154:0x03a2, B:157:0x03b9, B:158:0x03c8, B:12:0x003a, B:15:0x0051, B:78:0x022e, B:82:0x023b, B:83:0x0246, B:85:0x0250, B:87:0x025e, B:89:0x0264, B:94:0x026f, B:18:0x006e, B:74:0x0214, B:21:0x0085, B:56:0x01af, B:58:0x01b9, B:60:0x01bf, B:62:0x01c5, B:65:0x01cd, B:67:0x01d7, B:69:0x01dd, B:102:0x02a0, B:103:0x02a3, B:104:0x02bb, B:106:0x02c1, B:109:0x02d1, B:111:0x02d9, B:120:0x02fe, B:121:0x0301, B:123:0x0307, B:125:0x030d, B:127:0x0316, B:114:0x02ea, B:116:0x02f4, B:118:0x02f9, B:128:0x032b, B:159:0x03cc, B:161:0x03d5, B:162:0x03f3, B:24:0x009f, B:48:0x0151, B:50:0x0177, B:52:0x018e, B:29:0x00ce, B:31:0x00d2, B:33:0x00e4, B:35:0x00e8, B:40:0x0109, B:42:0x010d, B:45:0x0138), top: B:167:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:51:0x018c  */
        /* JADX WARN: Code duplicated, block: B:54:0x01a9  */
        /* JADX WARN: Code duplicated, block: B:55:0x01ab  */
        /* JADX WARN: Code duplicated, block: B:58:0x01b9 A[Catch: Exception -> 0x002b, TryCatch #0 {Exception -> 0x002b, blocks: (B:7:0x0024, B:133:0x034f, B:135:0x0355, B:136:0x035e, B:138:0x0364, B:140:0x037a, B:142:0x0380, B:144:0x0386, B:146:0x038c, B:147:0x038e, B:149:0x0394, B:151:0x039a, B:153:0x03a0, B:154:0x03a2, B:157:0x03b9, B:158:0x03c8, B:12:0x003a, B:15:0x0051, B:78:0x022e, B:82:0x023b, B:83:0x0246, B:85:0x0250, B:87:0x025e, B:89:0x0264, B:94:0x026f, B:18:0x006e, B:74:0x0214, B:21:0x0085, B:56:0x01af, B:58:0x01b9, B:60:0x01bf, B:62:0x01c5, B:65:0x01cd, B:67:0x01d7, B:69:0x01dd, B:102:0x02a0, B:103:0x02a3, B:104:0x02bb, B:106:0x02c1, B:109:0x02d1, B:111:0x02d9, B:120:0x02fe, B:121:0x0301, B:123:0x0307, B:125:0x030d, B:127:0x0316, B:114:0x02ea, B:116:0x02f4, B:118:0x02f9, B:128:0x032b, B:159:0x03cc, B:161:0x03d5, B:162:0x03f3, B:24:0x009f, B:48:0x0151, B:50:0x0177, B:52:0x018e, B:29:0x00ce, B:31:0x00d2, B:33:0x00e4, B:35:0x00e8, B:40:0x0109, B:42:0x010d, B:45:0x0138), top: B:167:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:61:0x01c4  */
        /* JADX WARN: Code duplicated, block: B:64:0x01cb  */
        /* JADX WARN: Code duplicated, block: B:65:0x01cd A[Catch: Exception -> 0x002b, TryCatch #0 {Exception -> 0x002b, blocks: (B:7:0x0024, B:133:0x034f, B:135:0x0355, B:136:0x035e, B:138:0x0364, B:140:0x037a, B:142:0x0380, B:144:0x0386, B:146:0x038c, B:147:0x038e, B:149:0x0394, B:151:0x039a, B:153:0x03a0, B:154:0x03a2, B:157:0x03b9, B:158:0x03c8, B:12:0x003a, B:15:0x0051, B:78:0x022e, B:82:0x023b, B:83:0x0246, B:85:0x0250, B:87:0x025e, B:89:0x0264, B:94:0x026f, B:18:0x006e, B:74:0x0214, B:21:0x0085, B:56:0x01af, B:58:0x01b9, B:60:0x01bf, B:62:0x01c5, B:65:0x01cd, B:67:0x01d7, B:69:0x01dd, B:102:0x02a0, B:103:0x02a3, B:104:0x02bb, B:106:0x02c1, B:109:0x02d1, B:111:0x02d9, B:120:0x02fe, B:121:0x0301, B:123:0x0307, B:125:0x030d, B:127:0x0316, B:114:0x02ea, B:116:0x02f4, B:118:0x02f9, B:128:0x032b, B:159:0x03cc, B:161:0x03d5, B:162:0x03f3, B:24:0x009f, B:48:0x0151, B:50:0x0177, B:52:0x018e, B:29:0x00ce, B:31:0x00d2, B:33:0x00e4, B:35:0x00e8, B:40:0x0109, B:42:0x010d, B:45:0x0138), top: B:167:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:74:0x0214 A[Catch: Exception -> 0x002b, TryCatch #0 {Exception -> 0x002b, blocks: (B:7:0x0024, B:133:0x034f, B:135:0x0355, B:136:0x035e, B:138:0x0364, B:140:0x037a, B:142:0x0380, B:144:0x0386, B:146:0x038c, B:147:0x038e, B:149:0x0394, B:151:0x039a, B:153:0x03a0, B:154:0x03a2, B:157:0x03b9, B:158:0x03c8, B:12:0x003a, B:15:0x0051, B:78:0x022e, B:82:0x023b, B:83:0x0246, B:85:0x0250, B:87:0x025e, B:89:0x0264, B:94:0x026f, B:18:0x006e, B:74:0x0214, B:21:0x0085, B:56:0x01af, B:58:0x01b9, B:60:0x01bf, B:62:0x01c5, B:65:0x01cd, B:67:0x01d7, B:69:0x01dd, B:102:0x02a0, B:103:0x02a3, B:104:0x02bb, B:106:0x02c1, B:109:0x02d1, B:111:0x02d9, B:120:0x02fe, B:121:0x0301, B:123:0x0307, B:125:0x030d, B:127:0x0316, B:114:0x02ea, B:116:0x02f4, B:118:0x02f9, B:128:0x032b, B:159:0x03cc, B:161:0x03d5, B:162:0x03f3, B:24:0x009f, B:48:0x0151, B:50:0x0177, B:52:0x018e, B:29:0x00ce, B:31:0x00d2, B:33:0x00e4, B:35:0x00e8, B:40:0x0109, B:42:0x010d, B:45:0x0138), top: B:167:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:76:0x0229  */
        /* JADX WARN: Code duplicated, block: B:77:0x022b  */
        /* JADX WARN: Code duplicated, block: B:80:0x0232  */
        /* JADX WARN: Code duplicated, block: B:81:0x0236  */
        /* JADX WARN: Code duplicated, block: B:82:0x023b A[Catch: Exception -> 0x002b, PHI: r2 r4 r11 r12 r13
  0x023b: PHI (r2v20 boolean) = (r2v17 boolean), (r2v22 boolean) binds: [B:73:0x0212, B:80:0x0232] A[DONT_GENERATE, DONT_INLINE]
  0x023b: PHI (r4v21 java.util.List<Uh.MY3jR>) = (r4v16 java.util.List<Uh.MY3jR>), (r4v22 java.util.List<Uh.MY3jR>) binds: [B:73:0x0212, B:80:0x0232] A[DONT_GENERATE, DONT_INLINE]
  0x023b: PHI (r11v20 java.lang.String) = (r11v14 java.lang.String), (r11v22 java.lang.String) binds: [B:73:0x0212, B:80:0x0232] A[DONT_GENERATE, DONT_INLINE]
  0x023b: PHI (r12v35 net.one97.paytm.passbook.tagsummary.presentation.viewmodel.TagsSummaryViewModel) = 
  (r12v27 net.one97.paytm.passbook.tagsummary.presentation.viewmodel.TagsSummaryViewModel)
  (r12v38 net.one97.paytm.passbook.tagsummary.presentation.viewmodel.TagsSummaryViewModel)
 binds: [B:73:0x0212, B:80:0x0232] A[DONT_GENERATE, DONT_INLINE]
  0x023b: PHI (r13v35 kotlinx.coroutines.QLaNltKD) = (r13v27 kotlinx.coroutines.QLaNltKD), (r13v36 kotlinx.coroutines.QLaNltKD) binds: [B:73:0x0212, B:80:0x0232] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x002b, blocks: (B:7:0x0024, B:133:0x034f, B:135:0x0355, B:136:0x035e, B:138:0x0364, B:140:0x037a, B:142:0x0380, B:144:0x0386, B:146:0x038c, B:147:0x038e, B:149:0x0394, B:151:0x039a, B:153:0x03a0, B:154:0x03a2, B:157:0x03b9, B:158:0x03c8, B:12:0x003a, B:15:0x0051, B:78:0x022e, B:82:0x023b, B:83:0x0246, B:85:0x0250, B:87:0x025e, B:89:0x0264, B:94:0x026f, B:18:0x006e, B:74:0x0214, B:21:0x0085, B:56:0x01af, B:58:0x01b9, B:60:0x01bf, B:62:0x01c5, B:65:0x01cd, B:67:0x01d7, B:69:0x01dd, B:102:0x02a0, B:103:0x02a3, B:104:0x02bb, B:106:0x02c1, B:109:0x02d1, B:111:0x02d9, B:120:0x02fe, B:121:0x0301, B:123:0x0307, B:125:0x030d, B:127:0x0316, B:114:0x02ea, B:116:0x02f4, B:118:0x02f9, B:128:0x032b, B:159:0x03cc, B:161:0x03d5, B:162:0x03f3, B:24:0x009f, B:48:0x0151, B:50:0x0177, B:52:0x018e, B:29:0x00ce, B:31:0x00d2, B:33:0x00e4, B:35:0x00e8, B:40:0x0109, B:42:0x010d, B:45:0x0138), top: B:167:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:85:0x0250 A[Catch: Exception -> 0x002b, TryCatch #0 {Exception -> 0x002b, blocks: (B:7:0x0024, B:133:0x034f, B:135:0x0355, B:136:0x035e, B:138:0x0364, B:140:0x037a, B:142:0x0380, B:144:0x0386, B:146:0x038c, B:147:0x038e, B:149:0x0394, B:151:0x039a, B:153:0x03a0, B:154:0x03a2, B:157:0x03b9, B:158:0x03c8, B:12:0x003a, B:15:0x0051, B:78:0x022e, B:82:0x023b, B:83:0x0246, B:85:0x0250, B:87:0x025e, B:89:0x0264, B:94:0x026f, B:18:0x006e, B:74:0x0214, B:21:0x0085, B:56:0x01af, B:58:0x01b9, B:60:0x01bf, B:62:0x01c5, B:65:0x01cd, B:67:0x01d7, B:69:0x01dd, B:102:0x02a0, B:103:0x02a3, B:104:0x02bb, B:106:0x02c1, B:109:0x02d1, B:111:0x02d9, B:120:0x02fe, B:121:0x0301, B:123:0x0307, B:125:0x030d, B:127:0x0316, B:114:0x02ea, B:116:0x02f4, B:118:0x02f9, B:128:0x032b, B:159:0x03cc, B:161:0x03d5, B:162:0x03f3, B:24:0x009f, B:48:0x0151, B:50:0x0177, B:52:0x018e, B:29:0x00ce, B:31:0x00d2, B:33:0x00e4, B:35:0x00e8, B:40:0x0109, B:42:0x010d, B:45:0x0138), top: B:167:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:87:0x025e A[Catch: Exception -> 0x002b, TryCatch #0 {Exception -> 0x002b, blocks: (B:7:0x0024, B:133:0x034f, B:135:0x0355, B:136:0x035e, B:138:0x0364, B:140:0x037a, B:142:0x0380, B:144:0x0386, B:146:0x038c, B:147:0x038e, B:149:0x0394, B:151:0x039a, B:153:0x03a0, B:154:0x03a2, B:157:0x03b9, B:158:0x03c8, B:12:0x003a, B:15:0x0051, B:78:0x022e, B:82:0x023b, B:83:0x0246, B:85:0x0250, B:87:0x025e, B:89:0x0264, B:94:0x026f, B:18:0x006e, B:74:0x0214, B:21:0x0085, B:56:0x01af, B:58:0x01b9, B:60:0x01bf, B:62:0x01c5, B:65:0x01cd, B:67:0x01d7, B:69:0x01dd, B:102:0x02a0, B:103:0x02a3, B:104:0x02bb, B:106:0x02c1, B:109:0x02d1, B:111:0x02d9, B:120:0x02fe, B:121:0x0301, B:123:0x0307, B:125:0x030d, B:127:0x0316, B:114:0x02ea, B:116:0x02f4, B:118:0x02f9, B:128:0x032b, B:159:0x03cc, B:161:0x03d5, B:162:0x03f3, B:24:0x009f, B:48:0x0151, B:50:0x0177, B:52:0x018e, B:29:0x00ce, B:31:0x00d2, B:33:0x00e4, B:35:0x00e8, B:40:0x0109, B:42:0x010d, B:45:0x0138), top: B:167:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:93:0x026e  */
        /* JADX WARN: Code duplicated, block: B:96:0x0290  */
        /* JADX WARN: Code duplicated, block: B:97:0x0292  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            QLaNltKD qLaNltKD;
            ah.AAnYcst.MY3jR mY3jR;
            TagsSummaryViewModel tagsSummaryViewModel;
            String str;
            String str2;
            boolean zNMgzJAb;
            String str3;
            ZTkvew3 zTkvew3AXYSYCVY;
            Object objEszJ2B0a;
            boolean z10;
            String str4;
            ZTkvew3 zTkvew3;
            QLaNltKD qLaNltKD2;
            TagSummaryResponse tagSummaryResponse;
            List<TagSummary> tagSummary;
            double d10;
            List<TagSummary> list;
            TagsSummaryViewModel tagsSummaryViewModel2;
            double d11;
            int i10;
            String amount;
            double dDoubleValue;
            Double doubleOrNull;
            TagsSummaryViewModel tagsSummaryViewModel3;
            String str5;
            boolean z11;
            TagsSummaryData response;
            Object objRjljd6i;
            String str6;
            TagsSummaryViewModel tagsSummaryViewModel4;
            QLaNltKD qLaNltKD3;
            boolean z12;
            Tg.MY3jR mY3jREszJ2B0a;
            TagsSummaryViewModel tagsSummaryViewModel5;
            Double dAXYSYCVY;
            ItX6BnZf itX6BnZf;
            ah.LNd998w.RFQ3AA8 rfq3aa8;
            boolean z13;
            TagsSummaryViewModel tagsSummaryViewModel6;
            Tg.MY3jR mY3jR2;
            String str7;
            double d12;
            int txnCount;
            String strOsx7Pl0E;
            String amount2;
            double dDoubleValue2;
            Double doubleOrNull2;
            String amount3;
            double dDoubleValue3;
            Double doubleOrNull3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        qLaNltKD = (QLaNltKD) this.L$0;
                        mY3jR = this.$selectedMonth;
                        if (mY3jR != null) {
                            tagsSummaryViewModel = this.this$0;
                            boolean z14 = this.$isActionRefresh;
                            String str8 = this.$tagName;
                            p020ah.LNd998w lNd998w = (p020ah.LNd998w) tagsSummaryViewModel._tagSummaryState.getValue();
                            if (z14 && (lNd998w instanceof p020ah.LNd998w.C0274LNd998w)) {
                                ItX6BnZf itX6BnZf2 = tagsSummaryViewModel._tagSummaryState;
                                ah.LNd998w.MY3jR mY3jR3 = new ah.LNd998w.MY3jR((p020ah.LNd998w.C0274LNd998w) lNd998w);
                                this.L$0 = qLaNltKD;
                                this.L$1 = tagsSummaryViewModel;
                                this.L$2 = str8;
                                this.L$3 = mY3jR;
                                this.label = 1;
                                if (itX6BnZf2.emit(mY3jR3, this) != coroutine_suspended) {
                                    str = str8;
                                    str2 = mY3jR.zDWsfFRp() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + mY3jR.osx7Pl0E();
                                    zNMgzJAb = tagsSummaryViewModel.nMgzJAb(mY3jR);
                                    if (tagsSummaryViewModel.wbdsoq()) {
                                        str3 = str2;
                                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new MY3jR(tagsSummaryViewModel, str2, null), 3, null);
                                    } else {
                                        str3 = str2;
                                        zTkvew3AXYSYCVY = null;
                                    }
                                    Wh.MY3jR mY3jR4 = tagsSummaryViewModel.tagSummaryRepository;
                                    Double d13 = tagsSummaryViewModel.navigationTagAmount;
                                    this.L$0 = qLaNltKD;
                                    this.L$1 = tagsSummaryViewModel;
                                    this.L$2 = str;
                                    this.L$3 = zTkvew3AXYSYCVY;
                                    this.Z$0 = zNMgzJAb;
                                    this.label = 4;
                                    objEszJ2B0a = mY3jR4.eszJ2B0a(str3, str, d13, this);
                                    if (objEszJ2B0a == coroutine_suspended) {
                                        z10 = zNMgzJAb;
                                        str4 = str;
                                        zTkvew3 = zTkvew3AXYSYCVY;
                                        qLaNltKD2 = qLaNltKD;
                                        tagSummaryResponse = (TagSummaryResponse) ((p597th.AAnYcst) objEszJ2B0a).eszJ2B0a();
                                        if (tagSummaryResponse != null) {
                                            tagSummary = null;
                                        } else {
                                            tagSummary = null;
                                        }
                                        if (YcaGN.rjljd6i(qLaNltKD2)) {
                                            if (tagSummary != null) {
                                            }
                                            tagsSummaryViewModel.mVdmkF();
                                            if (tagsSummaryViewModel.labelTagLoaded != null) {
                                                p050bh.MY3jR mY3jR5 = p050bh.MY3jR.eszJ2B0a;
                                                tagsSummaryViewModel.qIyFhFZs(mY3jR5.q1ORKN(), CollectionsKt.arrayListOf(mY3jR5.osx7Pl0E(), str4, String.valueOf(tagsSummaryViewModel.xtQACAHT() + 1)));
                                            }
                                            tagsSummaryViewModel.labelTagLoaded = null;
                                        }
                                    }
                                }
                            } else if (z14 && (lNd998w instanceof ah.LNd998w.RFQ3AA8)) {
                                ItX6BnZf itX6BnZf3 = tagsSummaryViewModel._tagSummaryState;
                                ah.LNd998w.RFQ3AA8 rfq3aa8AXYSYCVY = ah.LNd998w.RFQ3AA8.aXYSYCVY((ah.LNd998w.RFQ3AA8) lNd998w, null, true, false, false, false, 29, null);
                                this.L$0 = qLaNltKD;
                                this.L$1 = tagsSummaryViewModel;
                                this.L$2 = str8;
                                this.L$3 = mY3jR;
                                this.label = 2;
                                if (itX6BnZf3.emit(rfq3aa8AXYSYCVY, this) != coroutine_suspended) {
                                    str = str8;
                                    str2 = mY3jR.zDWsfFRp() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + mY3jR.osx7Pl0E();
                                    zNMgzJAb = tagsSummaryViewModel.nMgzJAb(mY3jR);
                                    if (tagsSummaryViewModel.wbdsoq()) {
                                        str3 = str2;
                                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new MY3jR(tagsSummaryViewModel, str2, null), 3, null);
                                    } else {
                                        str3 = str2;
                                        zTkvew3AXYSYCVY = null;
                                    }
                                    Wh.MY3jR mY3jR6 = tagsSummaryViewModel.tagSummaryRepository;
                                    Double d14 = tagsSummaryViewModel.navigationTagAmount;
                                    this.L$0 = qLaNltKD;
                                    this.L$1 = tagsSummaryViewModel;
                                    this.L$2 = str;
                                    this.L$3 = zTkvew3AXYSYCVY;
                                    this.Z$0 = zNMgzJAb;
                                    this.label = 4;
                                    objEszJ2B0a = mY3jR6.eszJ2B0a(str3, str, d14, this);
                                    if (objEszJ2B0a == coroutine_suspended) {
                                        z10 = zNMgzJAb;
                                        str4 = str;
                                        zTkvew3 = zTkvew3AXYSYCVY;
                                        qLaNltKD2 = qLaNltKD;
                                        tagSummaryResponse = (TagSummaryResponse) ((p597th.AAnYcst) objEszJ2B0a).eszJ2B0a();
                                        if (tagSummaryResponse != null) {
                                            tagSummary = null;
                                        } else {
                                            tagSummary = null;
                                        }
                                        if (YcaGN.rjljd6i(qLaNltKD2)) {
                                            if (tagSummary != null) {
                                            }
                                            tagsSummaryViewModel.mVdmkF();
                                            if (tagsSummaryViewModel.labelTagLoaded != null) {
                                                p050bh.MY3jR mY3jR7 = p050bh.MY3jR.eszJ2B0a;
                                                tagsSummaryViewModel.qIyFhFZs(mY3jR7.q1ORKN(), CollectionsKt.arrayListOf(mY3jR7.osx7Pl0E(), str4, String.valueOf(tagsSummaryViewModel.xtQACAHT() + 1)));
                                            }
                                            tagsSummaryViewModel.labelTagLoaded = null;
                                        }
                                    }
                                }
                            } else {
                                ItX6BnZf itX6BnZf4 = tagsSummaryViewModel._tagSummaryState;
                                ah.LNd998w.AAnYcst aAnYcst = ah.LNd998w.AAnYcst.eszJ2B0a;
                                this.L$0 = qLaNltKD;
                                this.L$1 = tagsSummaryViewModel;
                                this.L$2 = str8;
                                this.L$3 = mY3jR;
                                this.label = 3;
                                if (itX6BnZf4.emit(aAnYcst, this) != coroutine_suspended) {
                                    str = str8;
                                    str2 = mY3jR.zDWsfFRp() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + mY3jR.osx7Pl0E();
                                    zNMgzJAb = tagsSummaryViewModel.nMgzJAb(mY3jR);
                                    if (tagsSummaryViewModel.wbdsoq()) {
                                        str3 = str2;
                                        zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new MY3jR(tagsSummaryViewModel, str2, null), 3, null);
                                    } else {
                                        str3 = str2;
                                        zTkvew3AXYSYCVY = null;
                                    }
                                    Wh.MY3jR mY3jR8 = tagsSummaryViewModel.tagSummaryRepository;
                                    Double d15 = tagsSummaryViewModel.navigationTagAmount;
                                    this.L$0 = qLaNltKD;
                                    this.L$1 = tagsSummaryViewModel;
                                    this.L$2 = str;
                                    this.L$3 = zTkvew3AXYSYCVY;
                                    this.Z$0 = zNMgzJAb;
                                    this.label = 4;
                                    objEszJ2B0a = mY3jR8.eszJ2B0a(str3, str, d15, this);
                                    if (objEszJ2B0a == coroutine_suspended) {
                                        z10 = zNMgzJAb;
                                        str4 = str;
                                        zTkvew3 = zTkvew3AXYSYCVY;
                                        qLaNltKD2 = qLaNltKD;
                                        tagSummaryResponse = (TagSummaryResponse) ((p597th.AAnYcst) objEszJ2B0a).eszJ2B0a();
                                        if (tagSummaryResponse != null || (response = tagSummaryResponse.getResponse()) == null) {
                                            tagSummary = null;
                                        } else {
                                            tagSummary = response.getTagSummary();
                                        }
                                        if (YcaGN.rjljd6i(qLaNltKD2)) {
                                            if (tagSummary != null || !(!tagSummary.isEmpty())) {
                                                tagsSummaryViewModel.mVdmkF();
                                                if (tagsSummaryViewModel.labelTagLoaded != null) {
                                                    p050bh.MY3jR mY3jR9 = p050bh.MY3jR.eszJ2B0a;
                                                    tagsSummaryViewModel.qIyFhFZs(mY3jR9.q1ORKN(), CollectionsKt.arrayListOf(mY3jR9.osx7Pl0E(), str4, String.valueOf(tagsSummaryViewModel.xtQACAHT() + 1)));
                                                }
                                                tagsSummaryViewModel.labelTagLoaded = null;
                                            } else if (tagsSummaryViewModel.wbdsoq()) {
                                                ItX6BnZf itX6BnZf5 = tagsSummaryViewModel._tagSummaryState;
                                                ah.LNd998w.RFQ3AA8 rfq3aa9 = new ah.LNd998w.RFQ3AA8(tagsSummaryViewModel.eeGvX4e(tagSummary, str4, null), false, false, false, true, 14, null);
                                                this.L$0 = qLaNltKD2;
                                                this.L$1 = tagsSummaryViewModel;
                                                this.L$2 = str4;
                                                this.L$3 = zTkvew3;
                                                this.L$4 = tagSummary;
                                                this.Z$0 = z10;
                                                this.label = 5;
                                                if (itX6BnZf5.emit(rfq3aa9, this) != coroutine_suspended) {
                                                    tagsSummaryViewModel3 = tagsSummaryViewModel;
                                                    str5 = str4;
                                                    z11 = z10;
                                                    if (zTkvew3 == null) {
                                                        this.L$0 = qLaNltKD2;
                                                        this.L$1 = tagsSummaryViewModel3;
                                                        this.L$2 = str5;
                                                        this.L$3 = tagSummary;
                                                        this.L$4 = null;
                                                        this.Z$0 = z11;
                                                        this.label = 6;
                                                        objRjljd6i = zTkvew3.rjljd6i(this);
                                                        if (objRjljd6i == coroutine_suspended) {
                                                            str6 = str5;
                                                            tagsSummaryViewModel4 = tagsSummaryViewModel3;
                                                            qLaNltKD3 = qLaNltKD2;
                                                            mY3jR2 = (Tg.MY3jR) objRjljd6i;
                                                            if (mY3jR2 == null) {
                                                                qLaNltKD2 = qLaNltKD3;
                                                                tagsSummaryViewModel3 = tagsSummaryViewModel4;
                                                                str5 = str6;
                                                                z12 = z11;
                                                                mY3jREszJ2B0a = Tg.MY3jR.zDWsfFRp.eszJ2B0a();
                                                                str4 = str5;
                                                                tagsSummaryViewModel5 = tagsSummaryViewModel3;
                                                                qLaNltKD3 = qLaNltKD2;
                                                            } else {
                                                                z12 = z11;
                                                                str4 = str6;
                                                                mY3jREszJ2B0a = mY3jR2;
                                                                tagsSummaryViewModel5 = tagsSummaryViewModel4;
                                                            }
                                                            dAXYSYCVY = mY3jREszJ2B0a.aXYSYCVY(str4);
                                                            if (YcaGN.rjljd6i(qLaNltKD3)) {
                                                                itX6BnZf = tagsSummaryViewModel5._tagSummaryState;
                                                                Tg.MY3jR mY3jR10 = mY3jREszJ2B0a;
                                                                p020ah.RFQ3AA8 rfq3aa8EeGvX4e = tagsSummaryViewModel5.eeGvX4e(tagSummary, str4, dAXYSYCVY);
                                                                if (!z12 && mY3jR10.ivfTYNl() && mY3jR10.osx7Pl0E() && dAXYSYCVY == null) {
                                                                    z13 = true;
                                                                } else {
                                                                    z13 = false;
                                                                }
                                                                rfq3aa8 = new ah.LNd998w.RFQ3AA8(rfq3aa8EeGvX4e, false, z13, z12, false, 18, null);
                                                                this.L$0 = tagsSummaryViewModel5;
                                                                this.L$1 = str4;
                                                                this.L$2 = tagSummary;
                                                                this.L$3 = null;
                                                                this.L$4 = null;
                                                                this.label = 7;
                                                                if (itX6BnZf.emit(rfq3aa8, this) == coroutine_suspended) {
                                                                    list = tagSummary;
                                                                    tagsSummaryViewModel6 = tagsSummaryViewModel5;
                                                                    tagsSummaryViewModel5 = tagsSummaryViewModel6;
                                                                    d10 = 0.0d;
                                                                    tagSummary = list;
                                                                }
                                                            } else {
                                                                d10 = 0.0d;
                                                            }
                                                            str7 = tagsSummaryViewModel5.labelTagLoaded;
                                                            if (str7 != null) {
                                                                d12 = d10;
                                                                txnCount = 0;
                                                                for (TagSummary tagSummary2 : tagSummary) {
                                                                    txnCount += tagSummary2.getTxnCount();
                                                                    if (Intrinsics.areEqual(tagSummary2.getType(), p497q7.SFMiYa.TYPE_DIGITAL_GOLD_RECEIVED_UPPER)) {
                                                                        amount2 = tagSummary2.getAmount();
                                                                        if (amount2 != null || (doubleOrNull2 = StringsKt.toDoubleOrNull(amount2)) == null) {
                                                                            dDoubleValue2 = d10;
                                                                        } else {
                                                                            dDoubleValue2 = doubleOrNull2.doubleValue();
                                                                        }
                                                                        d12 += dDoubleValue2;
                                                                    } else {
                                                                        amount3 = tagSummary2.getAmount();
                                                                        if (amount3 != null || (doubleOrNull3 = StringsKt.toDoubleOrNull(amount3)) == null) {
                                                                            dDoubleValue3 = d10;
                                                                        } else {
                                                                            dDoubleValue3 = doubleOrNull3.doubleValue();
                                                                        }
                                                                        d12 -= dDoubleValue3;
                                                                    }
                                                                }
                                                                String strQ1ORKN = p050bh.MY3jR.eszJ2B0a.q1ORKN();
                                                                String strValueOf = String.valueOf(tagsSummaryViewModel5.xtQACAHT() + 1);
                                                                strOsx7Pl0E = net.one97.paytm.passbook.utility.NUIvmoc.osx7Pl0E(d12);
                                                                if (strOsx7Pl0E == null) {
                                                                    strOsx7Pl0E = "0";
                                                                }
                                                                tagsSummaryViewModel5.qIyFhFZs(strQ1ORKN, CollectionsKt.arrayListOf(str7, str4, strValueOf, strOsx7Pl0E, String.valueOf(txnCount)));
                                                            }
                                                            tagsSummaryViewModel5.labelTagLoaded = null;
                                                        }
                                                    } else {
                                                        z12 = z11;
                                                        mY3jREszJ2B0a = Tg.MY3jR.zDWsfFRp.eszJ2B0a();
                                                        str4 = str5;
                                                        tagsSummaryViewModel5 = tagsSummaryViewModel3;
                                                        qLaNltKD3 = qLaNltKD2;
                                                        dAXYSYCVY = mY3jREszJ2B0a.aXYSYCVY(str4);
                                                        if (YcaGN.rjljd6i(qLaNltKD3)) {
                                                            itX6BnZf = tagsSummaryViewModel5._tagSummaryState;
                                                            Tg.MY3jR mY3jR11 = mY3jREszJ2B0a;
                                                            p020ah.RFQ3AA8 rfq3aa8EeGvX4e2 = tagsSummaryViewModel5.eeGvX4e(tagSummary, str4, dAXYSYCVY);
                                                            if (!z12) {
                                                                z13 = false;
                                                            } else {
                                                                z13 = false;
                                                            }
                                                            rfq3aa8 = new ah.LNd998w.RFQ3AA8(rfq3aa8EeGvX4e2, false, z13, z12, false, 18, null);
                                                            this.L$0 = tagsSummaryViewModel5;
                                                            this.L$1 = str4;
                                                            this.L$2 = tagSummary;
                                                            this.L$3 = null;
                                                            this.L$4 = null;
                                                            this.label = 7;
                                                            if (itX6BnZf.emit(rfq3aa8, this) == coroutine_suspended) {
                                                                list = tagSummary;
                                                                tagsSummaryViewModel6 = tagsSummaryViewModel5;
                                                                tagsSummaryViewModel5 = tagsSummaryViewModel6;
                                                                d10 = 0.0d;
                                                                tagSummary = list;
                                                            }
                                                        } else {
                                                            d10 = 0.0d;
                                                        }
                                                        str7 = tagsSummaryViewModel5.labelTagLoaded;
                                                        if (str7 != null) {
                                                            d12 = d10;
                                                            txnCount = 0;
                                                            while (r4.hasNext()) {
                                                                txnCount += tagSummary2.getTxnCount();
                                                                if (Intrinsics.areEqual(tagSummary2.getType(), p497q7.SFMiYa.TYPE_DIGITAL_GOLD_RECEIVED_UPPER)) {
                                                                    amount2 = tagSummary2.getAmount();
                                                                    if (amount2 != null) {
                                                                        dDoubleValue2 = d10;
                                                                    } else {
                                                                        dDoubleValue2 = d10;
                                                                    }
                                                                    d12 += dDoubleValue2;
                                                                } else {
                                                                    amount3 = tagSummary2.getAmount();
                                                                    if (amount3 != null) {
                                                                        dDoubleValue3 = d10;
                                                                    } else {
                                                                        dDoubleValue3 = d10;
                                                                    }
                                                                    d12 -= dDoubleValue3;
                                                                }
                                                            }
                                                            String strQ1ORKN2 = p050bh.MY3jR.eszJ2B0a.q1ORKN();
                                                            String strValueOf2 = String.valueOf(tagsSummaryViewModel5.xtQACAHT() + 1);
                                                            strOsx7Pl0E = net.one97.paytm.passbook.utility.NUIvmoc.osx7Pl0E(d12);
                                                            if (strOsx7Pl0E == null) {
                                                                strOsx7Pl0E = "0";
                                                            }
                                                            tagsSummaryViewModel5.qIyFhFZs(strQ1ORKN2, CollectionsKt.arrayListOf(str7, str4, strValueOf2, strOsx7Pl0E, String.valueOf(txnCount)));
                                                        }
                                                        tagsSummaryViewModel5.labelTagLoaded = null;
                                                    }
                                                }
                                            } else {
                                                if (zTkvew3 != null) {
                                                    IDClkQ0.MY3jR.eszJ2B0a(zTkvew3, null, 1, null);
                                                }
                                                ItX6BnZf itX6BnZf6 = tagsSummaryViewModel._tagSummaryState;
                                                net.one97.paytm.passbook.v2.util.AAnYcst.MY3jR mY3jR12 = net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA;
                                                List<TagSummary> list2 = tagSummary;
                                                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                                                for (TagSummary tagSummary3 : list2) {
                                                    String title = tagSummary3.getTitle();
                                                    if (title == null) {
                                                        title = "";
                                                    }
                                                    String str9 = title;
                                                    if (tagSummary3.getAmount() != null) {
                                                        d11 = 0.0d;
                                                        if (!Intrinsics.areEqual(StringsKt.toDoubleOrNull(tagSummary3.getAmount()), 0.0d)) {
                                                            i10 = Intrinsics.areEqual(tagSummary3.getType(), p497q7.SFMiYa.TYPE_DIGITAL_GOLD_RECEIVED_UPPER) ? Kc.AAnYcst.textPositiveStrong : Kc.AAnYcst.textNeutralStrong;
                                                        }
                                                        int i11 = i10;
                                                        amount = tagSummary3.getAmount();
                                                        if (amount != null || (doubleOrNull = StringsKt.toDoubleOrNull(amount)) == null) {
                                                            dDoubleValue = d11;
                                                        } else {
                                                            dDoubleValue = doubleOrNull.doubleValue();
                                                        }
                                                        arrayList.add(new Mg.VVpVRy(str9, 0, i11, dDoubleValue, tagSummary3.getTxnCount(), null, 34, null));
                                                    } else {
                                                        d11 = 0.0d;
                                                    }
                                                    i10 = Kc.AAnYcst.textNeutralStrong;
                                                    int i12 = i10;
                                                    amount = tagSummary3.getAmount();
                                                    if (amount != null) {
                                                        dDoubleValue = d11;
                                                    } else {
                                                        dDoubleValue = d11;
                                                    }
                                                    arrayList.add(new Mg.VVpVRy(str9, 0, i12, dDoubleValue, tagSummary3.getTxnCount(), null, 34, null));
                                                }
                                                d10 = 0.0d;
                                                p020ah.LNd998w.C0274LNd998w c0274LNd998w = new p020ah.LNd998w.C0274LNd998w(mY3jR12.eszJ2B0a(arrayList), null, 2, null);
                                                this.L$0 = tagsSummaryViewModel;
                                                this.L$1 = str4;
                                                this.L$2 = tagSummary;
                                                this.L$3 = null;
                                                this.label = 8;
                                                if (itX6BnZf6.emit(c0274LNd998w, this) != coroutine_suspended) {
                                                    list = tagSummary;
                                                    tagsSummaryViewModel2 = tagsSummaryViewModel;
                                                    tagsSummaryViewModel5 = tagsSummaryViewModel2;
                                                    tagSummary = list;
                                                    str7 = tagsSummaryViewModel5.labelTagLoaded;
                                                    if (str7 != null) {
                                                        d12 = d10;
                                                        txnCount = 0;
                                                        while (r4.hasNext()) {
                                                            txnCount += tagSummary2.getTxnCount();
                                                            if (Intrinsics.areEqual(tagSummary2.getType(), p497q7.SFMiYa.TYPE_DIGITAL_GOLD_RECEIVED_UPPER)) {
                                                                amount2 = tagSummary2.getAmount();
                                                                if (amount2 != null) {
                                                                    dDoubleValue2 = d10;
                                                                } else {
                                                                    dDoubleValue2 = d10;
                                                                }
                                                                d12 += dDoubleValue2;
                                                            } else {
                                                                amount3 = tagSummary2.getAmount();
                                                                if (amount3 != null) {
                                                                    dDoubleValue3 = d10;
                                                                } else {
                                                                    dDoubleValue3 = d10;
                                                                }
                                                                d12 -= dDoubleValue3;
                                                            }
                                                        }
                                                        String strQ1ORKN3 = p050bh.MY3jR.eszJ2B0a.q1ORKN();
                                                        String strValueOf3 = String.valueOf(tagsSummaryViewModel5.xtQACAHT() + 1);
                                                        strOsx7Pl0E = net.one97.paytm.passbook.utility.NUIvmoc.osx7Pl0E(d12);
                                                        if (strOsx7Pl0E == null) {
                                                            strOsx7Pl0E = "0";
                                                        }
                                                        tagsSummaryViewModel5.qIyFhFZs(strQ1ORKN3, CollectionsKt.arrayListOf(str7, str4, strValueOf3, strOsx7Pl0E, String.valueOf(txnCount)));
                                                    }
                                                    tagsSummaryViewModel5.labelTagLoaded = null;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    case 1:
                        mY3jR = (ah.AAnYcst.MY3jR) this.L$3;
                        str = (String) this.L$2;
                        tagsSummaryViewModel = (TagsSummaryViewModel) this.L$1;
                        qLaNltKD = (QLaNltKD) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        str2 = mY3jR.zDWsfFRp() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + mY3jR.osx7Pl0E();
                        zNMgzJAb = tagsSummaryViewModel.nMgzJAb(mY3jR);
                        if (tagsSummaryViewModel.wbdsoq()) {
                            str3 = str2;
                            zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new MY3jR(tagsSummaryViewModel, str2, null), 3, null);
                        } else {
                            str3 = str2;
                            zTkvew3AXYSYCVY = null;
                        }
                        Wh.MY3jR mY3jR13 = tagsSummaryViewModel.tagSummaryRepository;
                        Double d16 = tagsSummaryViewModel.navigationTagAmount;
                        this.L$0 = qLaNltKD;
                        this.L$1 = tagsSummaryViewModel;
                        this.L$2 = str;
                        this.L$3 = zTkvew3AXYSYCVY;
                        this.Z$0 = zNMgzJAb;
                        this.label = 4;
                        objEszJ2B0a = mY3jR13.eszJ2B0a(str3, str, d16, this);
                        if (objEszJ2B0a == coroutine_suspended) {
                            z10 = zNMgzJAb;
                            str4 = str;
                            zTkvew3 = zTkvew3AXYSYCVY;
                            qLaNltKD2 = qLaNltKD;
                            tagSummaryResponse = (TagSummaryResponse) ((p597th.AAnYcst) objEszJ2B0a).eszJ2B0a();
                            if (tagSummaryResponse != null) {
                                tagSummary = null;
                            } else {
                                tagSummary = null;
                            }
                            if (YcaGN.rjljd6i(qLaNltKD2)) {
                                if (tagSummary != null) {
                                }
                                tagsSummaryViewModel.mVdmkF();
                                if (tagsSummaryViewModel.labelTagLoaded != null) {
                                    p050bh.MY3jR mY3jR14 = p050bh.MY3jR.eszJ2B0a;
                                    tagsSummaryViewModel.qIyFhFZs(mY3jR14.q1ORKN(), CollectionsKt.arrayListOf(mY3jR14.osx7Pl0E(), str4, String.valueOf(tagsSummaryViewModel.xtQACAHT() + 1)));
                                }
                                tagsSummaryViewModel.labelTagLoaded = null;
                                break;
                            }
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    case 2:
                        mY3jR = (ah.AAnYcst.MY3jR) this.L$3;
                        str = (String) this.L$2;
                        tagsSummaryViewModel = (TagsSummaryViewModel) this.L$1;
                        qLaNltKD = (QLaNltKD) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        str2 = mY3jR.zDWsfFRp() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + mY3jR.osx7Pl0E();
                        zNMgzJAb = tagsSummaryViewModel.nMgzJAb(mY3jR);
                        if (tagsSummaryViewModel.wbdsoq()) {
                            str3 = str2;
                            zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new MY3jR(tagsSummaryViewModel, str2, null), 3, null);
                        } else {
                            str3 = str2;
                            zTkvew3AXYSYCVY = null;
                        }
                        Wh.MY3jR mY3jR15 = tagsSummaryViewModel.tagSummaryRepository;
                        Double d17 = tagsSummaryViewModel.navigationTagAmount;
                        this.L$0 = qLaNltKD;
                        this.L$1 = tagsSummaryViewModel;
                        this.L$2 = str;
                        this.L$3 = zTkvew3AXYSYCVY;
                        this.Z$0 = zNMgzJAb;
                        this.label = 4;
                        objEszJ2B0a = mY3jR15.eszJ2B0a(str3, str, d17, this);
                        if (objEszJ2B0a == coroutine_suspended) {
                            z10 = zNMgzJAb;
                            str4 = str;
                            zTkvew3 = zTkvew3AXYSYCVY;
                            qLaNltKD2 = qLaNltKD;
                            tagSummaryResponse = (TagSummaryResponse) ((p597th.AAnYcst) objEszJ2B0a).eszJ2B0a();
                            if (tagSummaryResponse != null) {
                                tagSummary = null;
                            } else {
                                tagSummary = null;
                            }
                            if (YcaGN.rjljd6i(qLaNltKD2)) {
                                if (tagSummary != null) {
                                }
                                tagsSummaryViewModel.mVdmkF();
                                if (tagsSummaryViewModel.labelTagLoaded != null) {
                                    p050bh.MY3jR mY3jR16 = p050bh.MY3jR.eszJ2B0a;
                                    tagsSummaryViewModel.qIyFhFZs(mY3jR16.q1ORKN(), CollectionsKt.arrayListOf(mY3jR16.osx7Pl0E(), str4, String.valueOf(tagsSummaryViewModel.xtQACAHT() + 1)));
                                }
                                tagsSummaryViewModel.labelTagLoaded = null;
                                break;
                            }
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    case 3:
                        mY3jR = (ah.AAnYcst.MY3jR) this.L$3;
                        str = (String) this.L$2;
                        tagsSummaryViewModel = (TagsSummaryViewModel) this.L$1;
                        qLaNltKD = (QLaNltKD) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        str2 = mY3jR.zDWsfFRp() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + mY3jR.osx7Pl0E();
                        zNMgzJAb = tagsSummaryViewModel.nMgzJAb(mY3jR);
                        if (tagsSummaryViewModel.wbdsoq()) {
                            str3 = str2;
                            zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new MY3jR(tagsSummaryViewModel, str2, null), 3, null);
                        } else {
                            str3 = str2;
                            zTkvew3AXYSYCVY = null;
                        }
                        Wh.MY3jR mY3jR17 = tagsSummaryViewModel.tagSummaryRepository;
                        Double d18 = tagsSummaryViewModel.navigationTagAmount;
                        this.L$0 = qLaNltKD;
                        this.L$1 = tagsSummaryViewModel;
                        this.L$2 = str;
                        this.L$3 = zTkvew3AXYSYCVY;
                        this.Z$0 = zNMgzJAb;
                        this.label = 4;
                        objEszJ2B0a = mY3jR17.eszJ2B0a(str3, str, d18, this);
                        if (objEszJ2B0a == coroutine_suspended) {
                            z10 = zNMgzJAb;
                            str4 = str;
                            zTkvew3 = zTkvew3AXYSYCVY;
                            qLaNltKD2 = qLaNltKD;
                            tagSummaryResponse = (TagSummaryResponse) ((p597th.AAnYcst) objEszJ2B0a).eszJ2B0a();
                            if (tagSummaryResponse != null) {
                                tagSummary = null;
                            } else {
                                tagSummary = null;
                            }
                            if (YcaGN.rjljd6i(qLaNltKD2)) {
                                if (tagSummary != null) {
                                }
                                tagsSummaryViewModel.mVdmkF();
                                if (tagsSummaryViewModel.labelTagLoaded != null) {
                                    p050bh.MY3jR mY3jR18 = p050bh.MY3jR.eszJ2B0a;
                                    tagsSummaryViewModel.qIyFhFZs(mY3jR18.q1ORKN(), CollectionsKt.arrayListOf(mY3jR18.osx7Pl0E(), str4, String.valueOf(tagsSummaryViewModel.xtQACAHT() + 1)));
                                }
                                tagsSummaryViewModel.labelTagLoaded = null;
                                break;
                            }
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    case 4:
                        boolean z15 = this.Z$0;
                        zTkvew3 = (ZTkvew3) this.L$3;
                        String str10 = (String) this.L$2;
                        TagsSummaryViewModel tagsSummaryViewModel7 = (TagsSummaryViewModel) this.L$1;
                        qLaNltKD2 = (QLaNltKD) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objEszJ2B0a = obj;
                        z10 = z15;
                        str4 = str10;
                        tagsSummaryViewModel = tagsSummaryViewModel7;
                        tagSummaryResponse = (TagSummaryResponse) ((p597th.AAnYcst) objEszJ2B0a).eszJ2B0a();
                        if (tagSummaryResponse != null) {
                            tagSummary = null;
                        } else {
                            tagSummary = null;
                        }
                        if (YcaGN.rjljd6i(qLaNltKD2)) {
                            if (tagSummary != null) {
                            }
                            tagsSummaryViewModel.mVdmkF();
                            if (tagsSummaryViewModel.labelTagLoaded != null) {
                                p050bh.MY3jR mY3jR19 = p050bh.MY3jR.eszJ2B0a;
                                tagsSummaryViewModel.qIyFhFZs(mY3jR19.q1ORKN(), CollectionsKt.arrayListOf(mY3jR19.osx7Pl0E(), str4, String.valueOf(tagsSummaryViewModel.xtQACAHT() + 1)));
                            }
                            tagsSummaryViewModel.labelTagLoaded = null;
                            break;
                        }
                        return Unit.INSTANCE;
                    case 5:
                        z11 = this.Z$0;
                        tagSummary = (List) this.L$4;
                        zTkvew3 = (ZTkvew3) this.L$3;
                        str5 = (String) this.L$2;
                        tagsSummaryViewModel3 = (TagsSummaryViewModel) this.L$1;
                        qLaNltKD2 = (QLaNltKD) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        if (zTkvew3 == null) {
                            z12 = z11;
                            mY3jREszJ2B0a = Tg.MY3jR.zDWsfFRp.eszJ2B0a();
                            str4 = str5;
                            tagsSummaryViewModel5 = tagsSummaryViewModel3;
                            qLaNltKD3 = qLaNltKD2;
                            dAXYSYCVY = mY3jREszJ2B0a.aXYSYCVY(str4);
                            if (YcaGN.rjljd6i(qLaNltKD3)) {
                                itX6BnZf = tagsSummaryViewModel5._tagSummaryState;
                                Tg.MY3jR mY3jR110 = mY3jREszJ2B0a;
                                p020ah.RFQ3AA8 rfq3aa8EeGvX4e3 = tagsSummaryViewModel5.eeGvX4e(tagSummary, str4, dAXYSYCVY);
                                if (!z12) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                                rfq3aa8 = new ah.LNd998w.RFQ3AA8(rfq3aa8EeGvX4e3, false, z13, z12, false, 18, null);
                                this.L$0 = tagsSummaryViewModel5;
                                this.L$1 = str4;
                                this.L$2 = tagSummary;
                                this.L$3 = null;
                                this.L$4 = null;
                                this.label = 7;
                                if (itX6BnZf.emit(rfq3aa8, this) == coroutine_suspended) {
                                    list = tagSummary;
                                    tagsSummaryViewModel6 = tagsSummaryViewModel5;
                                    tagsSummaryViewModel5 = tagsSummaryViewModel6;
                                    d10 = 0.0d;
                                    tagSummary = list;
                                }
                            } else {
                                d10 = 0.0d;
                            }
                            str7 = tagsSummaryViewModel5.labelTagLoaded;
                            if (str7 != null) {
                                d12 = d10;
                                txnCount = 0;
                                while (r4.hasNext()) {
                                    txnCount += tagSummary2.getTxnCount();
                                    if (Intrinsics.areEqual(tagSummary2.getType(), p497q7.SFMiYa.TYPE_DIGITAL_GOLD_RECEIVED_UPPER)) {
                                        amount2 = tagSummary2.getAmount();
                                        if (amount2 != null) {
                                            dDoubleValue2 = d10;
                                        } else {
                                            dDoubleValue2 = d10;
                                        }
                                        d12 += dDoubleValue2;
                                    } else {
                                        amount3 = tagSummary2.getAmount();
                                        if (amount3 != null) {
                                            dDoubleValue3 = d10;
                                        } else {
                                            dDoubleValue3 = d10;
                                        }
                                        d12 -= dDoubleValue3;
                                    }
                                }
                                String strQ1ORKN4 = p050bh.MY3jR.eszJ2B0a.q1ORKN();
                                String strValueOf4 = String.valueOf(tagsSummaryViewModel5.xtQACAHT() + 1);
                                strOsx7Pl0E = net.one97.paytm.passbook.utility.NUIvmoc.osx7Pl0E(d12);
                                if (strOsx7Pl0E == null) {
                                    strOsx7Pl0E = "0";
                                }
                                tagsSummaryViewModel5.qIyFhFZs(strQ1ORKN4, CollectionsKt.arrayListOf(str7, str4, strValueOf4, strOsx7Pl0E, String.valueOf(txnCount)));
                            }
                            tagsSummaryViewModel5.labelTagLoaded = null;
                            return Unit.INSTANCE;
                        }
                        this.L$0 = qLaNltKD2;
                        this.L$1 = tagsSummaryViewModel3;
                        this.L$2 = str5;
                        this.L$3 = tagSummary;
                        this.L$4 = null;
                        this.Z$0 = z11;
                        this.label = 6;
                        objRjljd6i = zTkvew3.rjljd6i(this);
                        if (objRjljd6i == coroutine_suspended) {
                            str6 = str5;
                            tagsSummaryViewModel4 = tagsSummaryViewModel3;
                            qLaNltKD3 = qLaNltKD2;
                            mY3jR2 = (Tg.MY3jR) objRjljd6i;
                            if (mY3jR2 == null) {
                                qLaNltKD2 = qLaNltKD3;
                                tagsSummaryViewModel3 = tagsSummaryViewModel4;
                                str5 = str6;
                                z12 = z11;
                                mY3jREszJ2B0a = Tg.MY3jR.zDWsfFRp.eszJ2B0a();
                                str4 = str5;
                                tagsSummaryViewModel5 = tagsSummaryViewModel3;
                                qLaNltKD3 = qLaNltKD2;
                            } else {
                                z12 = z11;
                                str4 = str6;
                                mY3jREszJ2B0a = mY3jR2;
                                tagsSummaryViewModel5 = tagsSummaryViewModel4;
                            }
                            dAXYSYCVY = mY3jREszJ2B0a.aXYSYCVY(str4);
                            if (YcaGN.rjljd6i(qLaNltKD3)) {
                                itX6BnZf = tagsSummaryViewModel5._tagSummaryState;
                                Tg.MY3jR mY3jR111 = mY3jREszJ2B0a;
                                p020ah.RFQ3AA8 rfq3aa8EeGvX4e4 = tagsSummaryViewModel5.eeGvX4e(tagSummary, str4, dAXYSYCVY);
                                if (!z12) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                                rfq3aa8 = new ah.LNd998w.RFQ3AA8(rfq3aa8EeGvX4e4, false, z13, z12, false, 18, null);
                                this.L$0 = tagsSummaryViewModel5;
                                this.L$1 = str4;
                                this.L$2 = tagSummary;
                                this.L$3 = null;
                                this.L$4 = null;
                                this.label = 7;
                                if (itX6BnZf.emit(rfq3aa8, this) == coroutine_suspended) {
                                    list = tagSummary;
                                    tagsSummaryViewModel6 = tagsSummaryViewModel5;
                                    tagsSummaryViewModel5 = tagsSummaryViewModel6;
                                    d10 = 0.0d;
                                    tagSummary = list;
                                }
                            } else {
                                d10 = 0.0d;
                            }
                            str7 = tagsSummaryViewModel5.labelTagLoaded;
                            if (str7 != null) {
                                d12 = d10;
                                txnCount = 0;
                                while (r4.hasNext()) {
                                    txnCount += tagSummary2.getTxnCount();
                                    if (Intrinsics.areEqual(tagSummary2.getType(), p497q7.SFMiYa.TYPE_DIGITAL_GOLD_RECEIVED_UPPER)) {
                                        amount2 = tagSummary2.getAmount();
                                        if (amount2 != null) {
                                            dDoubleValue2 = d10;
                                        } else {
                                            dDoubleValue2 = d10;
                                        }
                                        d12 += dDoubleValue2;
                                    } else {
                                        amount3 = tagSummary2.getAmount();
                                        if (amount3 != null) {
                                            dDoubleValue3 = d10;
                                        } else {
                                            dDoubleValue3 = d10;
                                        }
                                        d12 -= dDoubleValue3;
                                    }
                                }
                                String strQ1ORKN5 = p050bh.MY3jR.eszJ2B0a.q1ORKN();
                                String strValueOf5 = String.valueOf(tagsSummaryViewModel5.xtQACAHT() + 1);
                                strOsx7Pl0E = net.one97.paytm.passbook.utility.NUIvmoc.osx7Pl0E(d12);
                                if (strOsx7Pl0E == null) {
                                    strOsx7Pl0E = "0";
                                }
                                tagsSummaryViewModel5.qIyFhFZs(strQ1ORKN5, CollectionsKt.arrayListOf(str7, str4, strValueOf5, strOsx7Pl0E, String.valueOf(txnCount)));
                            }
                            tagsSummaryViewModel5.labelTagLoaded = null;
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    case 6:
                        z11 = this.Z$0;
                        tagSummary = (List) this.L$3;
                        str6 = (String) this.L$2;
                        tagsSummaryViewModel4 = (TagsSummaryViewModel) this.L$1;
                        qLaNltKD3 = (QLaNltKD) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objRjljd6i = obj;
                        mY3jR2 = (Tg.MY3jR) objRjljd6i;
                        if (mY3jR2 == null) {
                            qLaNltKD2 = qLaNltKD3;
                            tagsSummaryViewModel3 = tagsSummaryViewModel4;
                            str5 = str6;
                            z12 = z11;
                            mY3jREszJ2B0a = Tg.MY3jR.zDWsfFRp.eszJ2B0a();
                            str4 = str5;
                            tagsSummaryViewModel5 = tagsSummaryViewModel3;
                            qLaNltKD3 = qLaNltKD2;
                        } else {
                            z12 = z11;
                            str4 = str6;
                            mY3jREszJ2B0a = mY3jR2;
                            tagsSummaryViewModel5 = tagsSummaryViewModel4;
                        }
                        dAXYSYCVY = mY3jREszJ2B0a.aXYSYCVY(str4);
                        if (YcaGN.rjljd6i(qLaNltKD3)) {
                            itX6BnZf = tagsSummaryViewModel5._tagSummaryState;
                            Tg.MY3jR mY3jR112 = mY3jREszJ2B0a;
                            p020ah.RFQ3AA8 rfq3aa8EeGvX4e5 = tagsSummaryViewModel5.eeGvX4e(tagSummary, str4, dAXYSYCVY);
                            if (!z12) {
                                z13 = false;
                            } else {
                                z13 = false;
                            }
                            rfq3aa8 = new ah.LNd998w.RFQ3AA8(rfq3aa8EeGvX4e5, false, z13, z12, false, 18, null);
                            this.L$0 = tagsSummaryViewModel5;
                            this.L$1 = str4;
                            this.L$2 = tagSummary;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.label = 7;
                            if (itX6BnZf.emit(rfq3aa8, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            list = tagSummary;
                            tagsSummaryViewModel6 = tagsSummaryViewModel5;
                            tagsSummaryViewModel5 = tagsSummaryViewModel6;
                            d10 = 0.0d;
                            tagSummary = list;
                        } else {
                            d10 = 0.0d;
                        }
                        str7 = tagsSummaryViewModel5.labelTagLoaded;
                        if (str7 != null) {
                            d12 = d10;
                            txnCount = 0;
                            while (r4.hasNext()) {
                                txnCount += tagSummary2.getTxnCount();
                                if (Intrinsics.areEqual(tagSummary2.getType(), p497q7.SFMiYa.TYPE_DIGITAL_GOLD_RECEIVED_UPPER)) {
                                    amount2 = tagSummary2.getAmount();
                                    if (amount2 != null) {
                                        dDoubleValue2 = d10;
                                    } else {
                                        dDoubleValue2 = d10;
                                    }
                                    d12 += dDoubleValue2;
                                } else {
                                    amount3 = tagSummary2.getAmount();
                                    if (amount3 != null) {
                                        dDoubleValue3 = d10;
                                    } else {
                                        dDoubleValue3 = d10;
                                    }
                                    d12 -= dDoubleValue3;
                                }
                            }
                            String strQ1ORKN6 = p050bh.MY3jR.eszJ2B0a.q1ORKN();
                            String strValueOf6 = String.valueOf(tagsSummaryViewModel5.xtQACAHT() + 1);
                            strOsx7Pl0E = net.one97.paytm.passbook.utility.NUIvmoc.osx7Pl0E(d12);
                            if (strOsx7Pl0E == null) {
                                strOsx7Pl0E = "0";
                            }
                            tagsSummaryViewModel5.qIyFhFZs(strQ1ORKN6, CollectionsKt.arrayListOf(str7, str4, strValueOf6, strOsx7Pl0E, String.valueOf(txnCount)));
                        }
                        tagsSummaryViewModel5.labelTagLoaded = null;
                        return Unit.INSTANCE;
                    case 7:
                        list = (List) this.L$2;
                        str4 = (String) this.L$1;
                        tagsSummaryViewModel6 = (TagsSummaryViewModel) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        tagsSummaryViewModel5 = tagsSummaryViewModel6;
                        d10 = 0.0d;
                        tagSummary = list;
                        str7 = tagsSummaryViewModel5.labelTagLoaded;
                        if (str7 != null) {
                            d12 = d10;
                            txnCount = 0;
                            while (r4.hasNext()) {
                                txnCount += tagSummary2.getTxnCount();
                                if (Intrinsics.areEqual(tagSummary2.getType(), p497q7.SFMiYa.TYPE_DIGITAL_GOLD_RECEIVED_UPPER)) {
                                    amount2 = tagSummary2.getAmount();
                                    if (amount2 != null) {
                                        dDoubleValue2 = d10;
                                    } else {
                                        dDoubleValue2 = d10;
                                    }
                                    d12 += dDoubleValue2;
                                } else {
                                    amount3 = tagSummary2.getAmount();
                                    if (amount3 != null) {
                                        dDoubleValue3 = d10;
                                    } else {
                                        dDoubleValue3 = d10;
                                    }
                                    d12 -= dDoubleValue3;
                                }
                            }
                            String strQ1ORKN7 = p050bh.MY3jR.eszJ2B0a.q1ORKN();
                            String strValueOf7 = String.valueOf(tagsSummaryViewModel5.xtQACAHT() + 1);
                            strOsx7Pl0E = net.one97.paytm.passbook.utility.NUIvmoc.osx7Pl0E(d12);
                            if (strOsx7Pl0E == null) {
                                strOsx7Pl0E = "0";
                            }
                            tagsSummaryViewModel5.qIyFhFZs(strQ1ORKN7, CollectionsKt.arrayListOf(str7, str4, strValueOf7, strOsx7Pl0E, String.valueOf(txnCount)));
                        }
                        tagsSummaryViewModel5.labelTagLoaded = null;
                        return Unit.INSTANCE;
                    case 8:
                        list = (List) this.L$2;
                        str4 = (String) this.L$1;
                        tagsSummaryViewModel2 = (TagsSummaryViewModel) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        d10 = 0.0d;
                        tagsSummaryViewModel5 = tagsSummaryViewModel2;
                        tagSummary = list;
                        str7 = tagsSummaryViewModel5.labelTagLoaded;
                        if (str7 != null) {
                            d12 = d10;
                            txnCount = 0;
                            while (r4.hasNext()) {
                                txnCount += tagSummary2.getTxnCount();
                                if (Intrinsics.areEqual(tagSummary2.getType(), p497q7.SFMiYa.TYPE_DIGITAL_GOLD_RECEIVED_UPPER)) {
                                    amount2 = tagSummary2.getAmount();
                                    if (amount2 != null) {
                                        dDoubleValue2 = d10;
                                    } else {
                                        dDoubleValue2 = d10;
                                    }
                                    d12 += dDoubleValue2;
                                } else {
                                    amount3 = tagSummary2.getAmount();
                                    if (amount3 != null) {
                                        dDoubleValue3 = d10;
                                    } else {
                                        dDoubleValue3 = d10;
                                    }
                                    d12 -= dDoubleValue3;
                                }
                            }
                            String strQ1ORKN8 = p050bh.MY3jR.eszJ2B0a.q1ORKN();
                            String strValueOf8 = String.valueOf(tagsSummaryViewModel5.xtQACAHT() + 1);
                            strOsx7Pl0E = net.one97.paytm.passbook.utility.NUIvmoc.osx7Pl0E(d12);
                            if (strOsx7Pl0E == null) {
                                strOsx7Pl0E = "0";
                            }
                            tagsSummaryViewModel5.qIyFhFZs(strQ1ORKN8, CollectionsKt.arrayListOf(str7, str4, strValueOf8, strOsx7Pl0E, String.valueOf(txnCount)));
                        }
                        tagsSummaryViewModel5.labelTagLoaded = null;
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        final /* synthetic */ PaymentHistoryTransactionItems $transaction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(PaymentHistoryTransactionItems paymentHistoryTransactionItems, Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
            this.$transaction = paymentHistoryTransactionItems;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TagsSummaryViewModel.this.new Lx1jI(this.$transaction, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AliKj1I aliKj1I = TagsSummaryViewModel.this._swipeActionEvents;
                net.one97.paytm.passbook.tagsummary.presentation.viewmodel.AAnYcst.MY3jR mY3jR = new net.one97.paytm.passbook.tagsummary.presentation.viewmodel.AAnYcst.MY3jR(this.$transaction);
                this.label = 1;
                if (aliKj1I.emit(mY3jR, this) == coroutine_suspended) {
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
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ PaymentHistoryTransactionItems $transaction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(PaymentHistoryTransactionItems paymentHistoryTransactionItems, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$transaction = paymentHistoryTransactionItems;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TagsSummaryViewModel.this.new MY3jR(this.$transaction, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:45:0x00e7, code lost:
        
            if (r1.emit(r4, r9) == r0) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x010a, code lost:
        
            if (r10.emit(r1, r9) == r0) goto L49;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instruction units count: 272
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.tagsummary.presentation.viewmodel.TagsSummaryViewModel.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ String $selectedMonthName;
        final /* synthetic */ long $txnDate;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(long j10, String str, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$txnDate = j10;
            this.$selectedMonthName = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2$lambda$1(TagsSummaryViewModel tagsSummaryViewModel, ah.AAnYcst.MY3jR mY3jR) {
            tagsSummaryViewModel.kD6QDVn(mY3jR);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            N1vNRFSd n1vNRFSd = TagsSummaryViewModel.this.new N1vNRFSd(this.$txnDate, this.$selectedMonthName, continuation);
            n1vNRFSd.L$0 = obj;
            return n1vNRFSd;
        }

        /* JADX WARN: Code duplicated, block: B:33:0x00ac  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            QLaNltKD qLaNltKD;
            Object objAXYSYCVY;
            Object next;
            ah.AAnYcst.MY3jR mY3jR;
            ah.AAnYcst.MY3jR mY3jR2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    qLaNltKD = (QLaNltKD) this.L$0;
                    net.one97.paytm.passbook.consolidatedtags.domain.usecase.MY3jR mY3jR3 = TagsSummaryViewModel.this.monthListUseCase;
                    long j10 = this.$txnDate;
                    this.L$0 = qLaNltKD;
                    this.label = 1;
                    objAXYSYCVY = net.one97.paytm.passbook.consolidatedtags.domain.usecase.MY3jR.aXYSYCVY(mY3jR3, j10, false, this, 2, null);
                    if (objAXYSYCVY == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i10 == 1) {
                    QLaNltKD qLaNltKD2 = (QLaNltKD) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    qLaNltKD = qLaNltKD2;
                    objAXYSYCVY = obj;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mY3jR2 = (ah.AAnYcst.MY3jR) this.L$1;
                    ResultKt.throwOnFailure(obj);
                }
                mY3jR = mY3jR2;
                TagsSummaryViewModel.jcL6PiUV(TagsSummaryViewModel.this, null, null, mY3jR, 3, null);
                return Unit.INSTANCE;
                List list = (List) objAXYSYCVY;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (obj2 instanceof ah.AAnYcst.MY3jR) {
                        arrayList.add(obj2);
                    }
                }
                String str = this.$selectedMonthName;
                long j11 = this.$txnDate;
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    ah.AAnYcst.MY3jR mY3jR4 = (ah.AAnYcst.MY3jR) next;
                    if (str != null) {
                        if (Intrinsics.areEqual(mY3jR4.zDWsfFRp() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + mY3jR4.osx7Pl0E(), str)) {
                            break;
                        }
                        if (j11 == -1 && mY3jR4.ivfTYNl() <= j11 && j11 <= mY3jR4.eLbhX59K()) {
                            break;
                        }
                    } else if (j11 == -1) {
                    }
                }
                ah.AAnYcst.MY3jR mY3jR5 = (ah.AAnYcst.MY3jR) next;
                if (mY3jR5 != null) {
                    final TagsSummaryViewModel tagsSummaryViewModel = TagsSummaryViewModel.this;
                    tagsSummaryViewModel.labelTagLoaded = p050bh.MY3jR.eszJ2B0a.oZ7qYn();
                    String str2 = tagsSummaryViewModel.tagName;
                    if (str2 == null) {
                        str2 = "";
                    }
                    TagsSummaryViewModel.mbqfW(tagsSummaryViewModel, mY3jR5, str2, false, 4, null);
                    ItX6BnZf itX6BnZf = tagsSummaryViewModel._monthListState;
                    ah.MY3jR.AAnYcst aAnYcst = new ah.MY3jR.AAnYcst(net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA.eszJ2B0a(list), mY3jR5, new Function1() { // from class: net.one97.paytm.passbook.tagsummary.presentation.viewmodel.GU39Hcg
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return TagsSummaryViewModel.N1vNRFSd.invokeSuspend$lambda$2$lambda$1(tagsSummaryViewModel, (ah.AAnYcst.MY3jR) obj3);
                        }
                    });
                    this.L$0 = qLaNltKD;
                    this.L$1 = mY3jR5;
                    this.label = 2;
                    if (itX6BnZf.emit(aAnYcst, this) != coroutine_suspended) {
                        mY3jR2 = mY3jR5;
                        mY3jR = mY3jR2;
                    }
                    return coroutine_suspended;
                }
                TagsSummaryViewModel tagsSummaryViewModel2 = TagsSummaryViewModel.this;
                tagsSummaryViewModel2.mVdmkF();
                tagsSummaryViewModel2.smw6jwGK();
                mY3jR = mY3jR5;
                TagsSummaryViewModel.jcL6PiUV(TagsSummaryViewModel.this, null, null, mY3jR, 3, null);
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
                TagsSummaryViewModel.this.smw6jwGK();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends SuspendLambda implements Function2 {
        final /* synthetic */ String $txnId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NUIvmoc(String str, Continuation<? super NUIvmoc> continuation) {
            super(2, continuation);
            this.$txnId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TagsSummaryViewModel.this.new NUIvmoc(this.$txnId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ah.AAnYcst.MY3jR mY3jRIvfTYNl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Object value = TagsSummaryViewModel.this._transactionListState.getValue();
                ah.N1vNRFSd.RFQ3AA8 rfq3aa8 = value instanceof ah.N1vNRFSd.RFQ3AA8 ? (ah.N1vNRFSd.RFQ3AA8) value : null;
                if (rfq3aa8 == null) {
                    return Unit.INSTANCE;
                }
                List mutableList = CollectionsKt.toMutableList((Collection) rfq3aa8.ivfTYNl());
                String str = this.$txnId;
                Iterator it2 = mutableList.iterator();
                int i11 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i11 = -1;
                        break;
                    }
                    Mg.JmXmcSi jmXmcSi = (Mg.JmXmcSi) it2.next();
                    PaymentHistoryTransactionItems paymentHistoryTransactionItems = jmXmcSi instanceof PaymentHistoryTransactionItems ? (PaymentHistoryTransactionItems) jmXmcSi : null;
                    if (Intrinsics.areEqual(paymentHistoryTransactionItems != null ? paymentHistoryTransactionItems.getTxnId() : null, str)) {
                        break;
                    }
                    i11++;
                }
                if (i11 >= 0) {
                    mutableList.remove(i11);
                    if (i11 > 0) {
                        int i12 = i11 - 1;
                        if ((CollectionsKt.getOrNull(mutableList, i12) instanceof Mg.W7Cnq5) && ((CollectionsKt.getOrNull(mutableList, i11) instanceof Mg.W7Cnq5) || i11 >= mutableList.size())) {
                            mutableList.remove(i12);
                        }
                    }
                }
                if (mutableList.isEmpty()) {
                    TagsSummaryViewModel.this.l7N8t();
                } else {
                    Object value2 = TagsSummaryViewModel.this._monthListState.getValue();
                    ah.MY3jR.AAnYcst aAnYcst = value2 instanceof ah.MY3jR.AAnYcst ? (ah.MY3jR.AAnYcst) value2 : null;
                    if (aAnYcst != null && (mY3jRIvfTYNl = aAnYcst.ivfTYNl()) != null) {
                        TagsSummaryViewModel tagsSummaryViewModel = TagsSummaryViewModel.this;
                        String str2 = tagsSummaryViewModel.tagName;
                        if (str2 == null) {
                            str2 = "";
                        }
                        tagsSummaryViewModel.mnnFu(mY3jRIvfTYNl, str2, true);
                    }
                    ItX6BnZf itX6BnZf = TagsSummaryViewModel.this._transactionListState;
                    ah.N1vNRFSd.RFQ3AA8 rfq3aa8AXYSYCVY = ah.N1vNRFSd.RFQ3AA8.aXYSYCVY(rfq3aa8, net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA.eszJ2B0a(mutableList), false, null, null, 14, null);
                    this.label = 1;
                    if (itX6BnZf.emit(rfq3aa8AXYSYCVY, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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
            return ((NUIvmoc) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 extends SuspendLambda implements Function2 {
        final /* synthetic */ PaymentHistoryTransactionItems $transaction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public O5Z56VT6(PaymentHistoryTransactionItems paymentHistoryTransactionItems, Continuation<? super O5Z56VT6> continuation) {
            super(2, continuation);
            this.$transaction = paymentHistoryTransactionItems;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TagsSummaryViewModel.this.new O5Z56VT6(this.$transaction, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ItX6BnZf itX6BnZf = TagsSummaryViewModel.this._hideTransactionState;
                Object w7Cnq5 = net.one97.paytm.passbook.v2.util.Lx1jI.eszJ2B0a.eLbhX59K() ? new net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR.W7Cnq5(this.$transaction) : new net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR.XbU7b(this.$transaction);
                this.label = 1;
                if (itX6BnZf.emit(w7Cnq5, this) == coroutine_suspended) {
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
            return ((O5Z56VT6) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ JsonObject $extendedInfo;
        final /* synthetic */ ah.AAnYcst.MY3jR $month;
        final /* synthetic */ JsonObject $paginationParams;
        final /* synthetic */ ah.N1vNRFSd.RFQ3AA8 $txnState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(ah.N1vNRFSd.RFQ3AA8 rfq3aa8, JsonObject jsonObject, JsonObject jsonObject2, ah.AAnYcst.MY3jR mY3jR, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$txnState = rfq3aa8;
            this.$paginationParams = jsonObject;
            this.$extendedInfo = jsonObject2;
            this.$month = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TagsSummaryViewModel.this.new RFQ3AA8(this.$txnState, this.$paginationParams, this.$extendedInfo, this.$month, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ItX6BnZf itX6BnZf = TagsSummaryViewModel.this._transactionListState;
                ah.N1vNRFSd.RFQ3AA8 rfq3aa8AXYSYCVY = ah.N1vNRFSd.RFQ3AA8.aXYSYCVY(this.$txnState, null, true, null, null, 13, null);
                this.label = 1;
                if (itX6BnZf.emit(rfq3aa8AXYSYCVY, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            TagsSummaryViewModel.this.zqwV0(this.$paginationParams, this.$extendedInfo, this.$month);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends SuspendLambda implements Function2 {
        int label;

        public SFMiYa(Continuation<? super SFMiYa> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TagsSummaryViewModel.this.new SFMiYa(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ItX6BnZf itX6BnZf = TagsSummaryViewModel.this._tagSummaryState;
                p020ah.LNd998w.C0274LNd998w c0274LNd998w = new p020ah.LNd998w.C0274LNd998w(net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA.eszJ2B0a(CollectionsKt.emptyList()), null, 2, null);
                this.label = 1;
                if (itX6BnZf.emit(c0274LNd998w, this) == coroutine_suspended) {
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
            return ((SFMiYa) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends SuspendLambda implements Function2 {
        final /* synthetic */ JsonObject $extendedInfo;
        final /* synthetic */ ah.AAnYcst.MY3jR $month;
        final /* synthetic */ NetworkCustomError $networkCustomError;
        final /* synthetic */ JsonObject $paginationParams;
        int label;
        final /* synthetic */ TagsSummaryViewModel this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ JsonObject $extendedInfo;
            final /* synthetic */ ah.AAnYcst.MY3jR $month;
            final /* synthetic */ JsonObject $paginationParams;
            int label;
            final /* synthetic */ TagsSummaryViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(JsonObject jsonObject, TagsSummaryViewModel tagsSummaryViewModel, JsonObject jsonObject2, ah.AAnYcst.MY3jR mY3jR, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$paginationParams = jsonObject;
                this.this$0 = tagsSummaryViewModel;
                this.$extendedInfo = jsonObject2;
                this.$month = mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$paginationParams, this.this$0, this.$extendedInfo, this.$month, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                JsonElement jsonElement;
                net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstAXYSYCVY;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    JsonObject jsonObject = this.$paginationParams;
                    if (jsonObject == null || (jsonElement = jsonObject.get(CJRConstants.PAGE_NO)) == null || jsonElement.getAsInt() != 1) {
                        this.this$0.ahxwvx7(this.$paginationParams, this.$extendedInfo, this.$month);
                    } else {
                        Object value = this.this$0._tagSummaryState.getValue();
                        p020ah.LNd998w.C0274LNd998w c0274LNd998w = value instanceof p020ah.LNd998w.C0274LNd998w ? (p020ah.LNd998w.C0274LNd998w) value : null;
                        if (c0274LNd998w != null && (aAnYcstAXYSYCVY = c0274LNd998w.aXYSYCVY()) != null) {
                            if ((aAnYcstAXYSYCVY.isEmpty() ? aAnYcstAXYSYCVY : null) != null) {
                                TagsSummaryViewModel tagsSummaryViewModel = this.this$0;
                                ah.AAnYcst.MY3jR mY3jR = this.$month;
                                String str = tagsSummaryViewModel.tagName;
                                if (str == null) {
                                    str = "";
                                }
                                TagsSummaryViewModel.mbqfW(tagsSummaryViewModel, mY3jR, str, false, 4, null);
                            }
                        }
                        ItX6BnZf itX6BnZf = this.this$0._transactionListState;
                        ah.N1vNRFSd.AAnYcst aAnYcst = ah.N1vNRFSd.AAnYcst.eszJ2B0a;
                        this.label = 1;
                        if (itX6BnZf.emit(aAnYcst, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.zqwV0(this.$paginationParams, this.$extendedInfo, this.$month);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public U080F(NetworkCustomError networkCustomError, TagsSummaryViewModel tagsSummaryViewModel, JsonObject jsonObject, JsonObject jsonObject2, ah.AAnYcst.MY3jR mY3jR, Continuation<? super U080F> continuation) {
            super(2, continuation);
            this.$networkCustomError = networkCustomError;
            this.this$0 = tagsSummaryViewModel;
            this.$paginationParams = jsonObject;
            this.$extendedInfo = jsonObject2;
            this.$month = mY3jR;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(TagsSummaryViewModel tagsSummaryViewModel, JsonObject jsonObject, JsonObject jsonObject2, ah.AAnYcst.MY3jR mY3jR) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(tagsSummaryViewModel), null, null, new MY3jR(jsonObject, tagsSummaryViewModel, jsonObject2, mY3jR, null), 3, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new U080F(this.$networkCustomError, this.this$0, this.$paginationParams, this.$extendedInfo, this.$month, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0044, code lost:
        
            if (r2.emit(r3, r20) == r1) goto L65;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x00ce, code lost:
        
            if (r2.emit(r16, r20) == r1) goto L65;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x00f8, code lost:
        
            if (r2.emit(r4, r20) == r1) goto L65;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                Method dump skipped, instruction units count: 254
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.tagsummary.presentation.viewmodel.TagsSummaryViewModel.U080F.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((U080F) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends SuspendLambda implements Function2 {
        final /* synthetic */ JsonObject $extendedInfo;
        final /* synthetic */ List<Mg.JmXmcSi> $items;
        final /* synthetic */ ah.AAnYcst.MY3jR $month;
        final /* synthetic */ JsonElement $paginationParams;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public VI3TfJlk(List<? extends Mg.JmXmcSi> list, JsonElement jsonElement, JsonObject jsonObject, ah.AAnYcst.MY3jR mY3jR, Continuation<? super VI3TfJlk> continuation) {
            super(2, continuation);
            this.$items = list;
            this.$paginationParams = jsonElement;
            this.$extendedInfo = jsonObject;
            this.$month = mY3jR;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(TagsSummaryViewModel tagsSummaryViewModel, JsonElement jsonElement, JsonObject jsonObject, ah.AAnYcst.MY3jR mY3jR) {
            tagsSummaryViewModel.ahxwvx7(jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null, jsonObject, mY3jR);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TagsSummaryViewModel.this.new VI3TfJlk(this.$items, this.$paginationParams, this.$extendedInfo, this.$month, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ItX6BnZf itX6BnZf = TagsSummaryViewModel.this._transactionListState;
                net.one97.paytm.passbook.v2.util.AAnYcst.MY3jR mY3jR = net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA;
                List<Mg.JmXmcSi> list = this.$items;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (Cloneable cloneableCopy : list) {
                    if (cloneableCopy instanceof PaymentHistoryTransactionItems) {
                        PaymentHistoryTransactionItems paymentHistoryTransactionItems = (PaymentHistoryTransactionItems) cloneableCopy;
                        cloneableCopy = paymentHistoryTransactionItems.copy(((-1) & 1) != 0 ? paymentHistoryTransactionItems.amount : null, ((-1) & 2) != 0 ? paymentHistoryTransactionItems.txnIndicator : null, ((-1) & 4) != 0 ? paymentHistoryTransactionItems.secondPartyInfo : null, ((-1) & 8) != 0 ? paymentHistoryTransactionItems.statusKey : null, ((-1) & 16) != 0 ? paymentHistoryTransactionItems.narration : null, ((-1) & 32) != 0 ? paymentHistoryTransactionItems.txnId : null, ((-1) & 64) != 0 ? paymentHistoryTransactionItems.txnDate : null, ((-1) & 128) != 0 ? paymentHistoryTransactionItems.sourceTxnId : null, ((-1) & 256) != 0 ? paymentHistoryTransactionItems.streamSource : null, ((-1) & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? paymentHistoryTransactionItems.maskAmount : null, ((-1) & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? paymentHistoryTransactionItems.ctasMap : null, ((-1) & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? paymentHistoryTransactionItems.docUpdatedDate : null, ((-1) & 4096) != 0 ? paymentHistoryTransactionItems.txnActionLabel : null, ((-1) & 8192) != 0 ? paymentHistoryTransactionItems.userInstrumentInfo : null, ((-1) & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? paymentHistoryTransactionItems.txnCategory : null, ((-1) & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? paymentHistoryTransactionItems.isSelfTransfer : null, ((-1) & 65536) != 0 ? paymentHistoryTransactionItems.searchableString : null, ((-1) & 131072) != 0 ? paymentHistoryTransactionItems.txnTag : null, ((-1) & 262144) != 0 ? paymentHistoryTransactionItems.isHiddenTxn : null, ((-1) & 524288) != 0 ? paymentHistoryTransactionItems.repeatPaymentUrl : null, ((-1) & 1048576) != 0 ? paymentHistoryTransactionItems.txnType : null, ((-1) & 2097152) != 0 ? paymentHistoryTransactionItems.errorCode : null, ((-1) & 4194304) != 0 ? paymentHistoryTransactionItems.remarks : null, ((-1) & 8388608) != 0 ? paymentHistoryTransactionItems.showTooltipAnim : false, ((-1) & 16777216) != 0 ? paymentHistoryTransactionItems.listingName : null, ((-1) & 33554432) != 0 ? paymentHistoryTransactionItems.logoOrder : null, ((-1) & 67108864) != 0 ? paymentHistoryTransactionItems.isListingNameUpdated : false, ((-1) & 134217728) != 0 ? paymentHistoryTransactionItems.isLogoOrderUpdated : false, ((-1) & 268435456) != 0 ? paymentHistoryTransactionItems.isAnimate : false, ((-1) & 536870912) != 0 ? paymentHistoryTransactionItems.transactionInstrument : null, ((-1) & 1073741824) != 0 ? paymentHistoryTransactionItems.dedupeCategory : 0, ((-1) & Integer.MIN_VALUE) != 0 ? paymentHistoryTransactionItems.localTxnValidity : null, (247 & 1) != 0 ? paymentHistoryTransactionItems.txnMode : 0, (247 & 2) != 0 ? paymentHistoryTransactionItems.firstPartyInfo : null, (247 & 4) != 0 ? paymentHistoryTransactionItems.message : null, (247 & 8) != 0 ? paymentHistoryTransactionItems.uthLocal : null, (247 & 16) != 0 ? paymentHistoryTransactionItems.instrumentResId : null, (247 & 32) != 0 ? paymentHistoryTransactionItems.verticalID : null, (247 & 64) != 0 ? paymentHistoryTransactionItems.metaData : null, (247 & 128) != 0 ? paymentHistoryTransactionItems.startDragAnim : false);
                    }
                    arrayList.add(cloneableCopy);
                }
                net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstEszJ2B0a = mY3jR.eszJ2B0a(arrayList);
                final TagsSummaryViewModel tagsSummaryViewModel = TagsSummaryViewModel.this;
                final JsonElement jsonElement = this.$paginationParams;
                final JsonObject jsonObject = this.$extendedInfo;
                final ah.AAnYcst.MY3jR mY3jR2 = this.$month;
                ah.N1vNRFSd.RFQ3AA8 rfq3aa8 = new ah.N1vNRFSd.RFQ3AA8(aAnYcstEszJ2B0a, false, null, new Function0() { // from class: net.one97.paytm.passbook.tagsummary.presentation.viewmodel.Lx1jI
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TagsSummaryViewModel.VI3TfJlk.invokeSuspend$lambda$1(tagsSummaryViewModel, jsonElement, jsonObject, mY3jR2);
                    }
                }, 4, null);
                this.label = 1;
                if (itX6BnZf.emit(rfq3aa8, this) == coroutine_suspended) {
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
            return ((VI3TfJlk) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends SuspendLambda implements Function2 {
        int label;

        public VVpVRy(Continuation<? super VVpVRy> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(ah.AAnYcst.MY3jR mY3jR) {
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TagsSummaryViewModel.this.new VVpVRy(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ItX6BnZf itX6BnZf = TagsSummaryViewModel.this._monthListState;
                ah.MY3jR.AAnYcst aAnYcst = new ah.MY3jR.AAnYcst(net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA.eszJ2B0a(CollectionsKt.emptyList()), null, new Function1() { // from class: net.one97.paytm.passbook.tagsummary.presentation.viewmodel.HicDZW
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return TagsSummaryViewModel.VVpVRy.invokeSuspend$lambda$0((ah.AAnYcst.MY3jR) obj2);
                    }
                });
                this.label = 1;
                if (itX6BnZf.emit(aAnYcst, this) == coroutine_suspended) {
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
            return ((VVpVRy) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $txnId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(String str, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$txnId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TagsSummaryViewModel.this.new W7Cnq5(this.$txnId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            TagsSummaryViewModel.this.um2Aw(this.$txnId);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(((PaymentHistoryTransactionItems) obj2).getTxnDate(), ((PaymentHistoryTransactionItems) obj).getTxnDate());
        }
    }

    public TagsSummaryViewModel(net.one97.paytm.passbook.consolidatedtags.domain.usecase.MY3jR monthListUseCase, Wh.MY3jR tagSummaryRepository, Wh.AAnYcst transactionRepository, net.one97.paytm.passbook.hideunhidetxn.domain.usecase.MY3jR hideUnHideTxnUseCase, net.one97.paytm.passbook.v2.util.RFQ3AA8 contextUseCase, Bh.MY3jR rolloutManager, net.one97.paytm.passbook.budget.domain.usecase.RFQ3AA8 getBudgetSnapshotUseCase, @ApplicationContext Context appContext) {
        Intrinsics.checkNotNullParameter(monthListUseCase, "monthListUseCase");
        Intrinsics.checkNotNullParameter(tagSummaryRepository, "tagSummaryRepository");
        Intrinsics.checkNotNullParameter(transactionRepository, "transactionRepository");
        Intrinsics.checkNotNullParameter(hideUnHideTxnUseCase, "hideUnHideTxnUseCase");
        Intrinsics.checkNotNullParameter(contextUseCase, "contextUseCase");
        Intrinsics.checkNotNullParameter(rolloutManager, "rolloutManager");
        Intrinsics.checkNotNullParameter(getBudgetSnapshotUseCase, "getBudgetSnapshotUseCase");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.monthListUseCase = monthListUseCase;
        this.tagSummaryRepository = tagSummaryRepository;
        this.transactionRepository = transactionRepository;
        this.hideUnHideTxnUseCase = hideUnHideTxnUseCase;
        this.contextUseCase = contextUseCase;
        this.rolloutManager = rolloutManager;
        this.getBudgetSnapshotUseCase = getBudgetSnapshotUseCase;
        this.appContext = appContext;
        this.isRevampEnabled = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.tagsummary.presentation.viewmodel.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(TagsSummaryViewModel.rjEcYLh(this.njNibPNp));
            }
        });
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(p020ah.MY3jR.C0275MY3jR.eszJ2B0a);
        this._monthListState = itX6BnZfEszJ2B0a;
        this.monthListState = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
        ItX6BnZf itX6BnZfEszJ2B0a2 = FsJiNjAN.eszJ2B0a(ah.LNd998w.AAnYcst.eszJ2B0a);
        this._tagSummaryState = itX6BnZfEszJ2B0a2;
        this.tagSummaryState = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a2);
        ItX6BnZf itX6BnZfEszJ2B0a3 = FsJiNjAN.eszJ2B0a(ah.N1vNRFSd.AAnYcst.eszJ2B0a);
        this._transactionListState = itX6BnZfEszJ2B0a3;
        this.transactionListState = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a3);
        ItX6BnZf itX6BnZfEszJ2B0a4 = FsJiNjAN.eszJ2B0a(Boolean.FALSE);
        this._txnSSOTokenError = itX6BnZfEszJ2B0a4;
        this.txnSSOTokenError = itX6BnZfEszJ2B0a4;
        ItX6BnZf itX6BnZfEszJ2B0a5 = FsJiNjAN.eszJ2B0a(null);
        this._pulseEvents = itX6BnZfEszJ2B0a5;
        this.pulseEvents = itX6BnZfEszJ2B0a5;
        this.source = "";
        ItX6BnZf itX6BnZfEszJ2B0a6 = FsJiNjAN.eszJ2B0a(net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR.RFQ3AA8.eszJ2B0a);
        this._hideTransactionState = itX6BnZfEszJ2B0a6;
        this.hideTransactionState = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a6);
        AliKj1I aliKj1IAXYSYCVY = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._swipeActionEvents = aliKj1IAXYSYCVY;
        this.swipeActionEvents = kotlinx.coroutines.flow.Lx1jI.eszJ2B0a(aliKj1IAXYSYCVY);
        this.swipeItemsList = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.tagsummary.presentation.viewmodel.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TagsSummaryViewModel.bxY7oY();
            }
        });
    }

    public static final CharSequence b1ka9(p202gi.LNd998w it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        String lowerCase = it2.getName().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public static final List bxY7oY() {
        List listSplit$default = StringsKt.split$default((CharSequence) GTMLoader.eszJ2B0a.hykDcAq(), new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.reversed(arrayList2);
    }

    public static /* synthetic */ void jcL6PiUV(TagsSummaryViewModel tagsSummaryViewModel, JsonObject jsonObject, JsonObject jsonObject2, ah.AAnYcst.MY3jR mY3jR, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            jsonObject = null;
        }
        if ((i10 & 2) != 0) {
            jsonObject2 = null;
        }
        if ((i10 & 4) != 0) {
            mY3jR = null;
        }
        tagsSummaryViewModel.zqwV0(jsonObject, jsonObject2, mY3jR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void kD6QDVn(ah.AAnYcst.MY3jR month) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new HicDZW(month, null), 3, null);
    }

    public static /* synthetic */ void mbqfW(TagsSummaryViewModel tagsSummaryViewModel, ah.AAnYcst.MY3jR mY3jR, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        tagsSummaryViewModel.mnnFu(mY3jR, str, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean nMgzJAb(ah.AAnYcst.MY3jR month) {
        long jEszJ2B0a = BgOcqi.eszJ2B0a.eszJ2B0a();
        return jEszJ2B0a <= month.eLbhX59K() && month.ivfTYNl() <= jEszJ2B0a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void qIyFhFZs(String action, ArrayList labels) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new JmXmcSi(action, labels, null), 3, null);
    }

    public static final boolean rjEcYLh(TagsSummaryViewModel tagsSummaryViewModel) {
        return tagsSummaryViewModel.rolloutManager.aXYSYCVY("SpendAnalyticsRevampV2");
    }

    public static final Unit roOlr(long j10, TagsSummaryViewModel tagsSummaryViewModel, Ref.BooleanRef booleanRef, Ref.ObjectRef objectRef, PaymentHistoryResponse paymentHistoryResponse, ah.AAnYcst.MY3jR mY3jR) {
        long j11 = tagsSummaryViewModel.nameLogoFetchTime;
        if (booleanRef.element && j10 == tagsSummaryViewModel.nameLogoFetchTime) {
            List list = (List) objectRef.element;
            JsonElement paginationParams = paymentHistoryResponse != null ? paymentHistoryResponse.getPaginationParams() : null;
            JsonElement extendedInfo = paymentHistoryResponse != null ? paymentHistoryResponse.getExtendedInfo() : null;
            tagsSummaryViewModel.sgsBv(list, paginationParams, extendedInfo instanceof JsonObject ? (JsonObject) extendedInfo : null, mY3jR);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void smw6jwGK() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new VVpVRy(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int xtQACAHT() {
        Object value = this._monthListState.getValue();
        ah.MY3jR.AAnYcst aAnYcst = value instanceof ah.MY3jR.AAnYcst ? (ah.MY3jR.AAnYcst) value : null;
        if (aAnYcst == null) {
            return -1;
        }
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstELbhX59K = aAnYcst.eLbhX59K();
        ArrayList arrayList = new ArrayList();
        for (Object obj : aAnYcstELbhX59K) {
            if (obj instanceof ah.AAnYcst.MY3jR) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.indexOf((List<? extends ah.AAnYcst.MY3jR>) arrayList, aAnYcst.ivfTYNl());
    }

    public static final Unit yFlnvGrD(long j10, TagsSummaryViewModel tagsSummaryViewModel, Ref.BooleanRef booleanRef, Ref.ObjectRef objectRef, PaymentHistoryResponse paymentHistoryResponse, ah.AAnYcst.MY3jR mY3jR) {
        long j11 = tagsSummaryViewModel.nameLogoFetchTime;
        if (booleanRef.element && j10 == tagsSummaryViewModel.nameLogoFetchTime) {
            List list = (List) objectRef.element;
            JsonElement paginationParams = paymentHistoryResponse != null ? paymentHistoryResponse.getPaginationParams() : null;
            JsonElement extendedInfo = paymentHistoryResponse != null ? paymentHistoryResponse.getExtendedInfo() : null;
            tagsSummaryViewModel.sgsBv(list, paginationParams, extendedInfo instanceof JsonObject ? (JsonObject) extendedInfo : null, mY3jR);
        }
        return Unit.INSTANCE;
    }

    public final void aJzbOa5L(String selectedMonthName, long txnDate) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new N1vNRFSd(txnDate, selectedMonthName, null), 3, null);
    }

    public final void ahxwvx7(JsonObject paginationParams, JsonObject extendedInfo, ah.AAnYcst.MY3jR month) {
        if (paginationParams == null) {
            return;
        }
        Object value = this.transactionListState.getValue();
        ah.N1vNRFSd.RFQ3AA8 rfq3aa8 = value instanceof ah.N1vNRFSd.RFQ3AA8 ? (ah.N1vNRFSd.RFQ3AA8) value : null;
        if (rfq3aa8 == null) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new RFQ3AA8(rfq3aa8, paginationParams, extendedInfo, month, null), 3, null);
    }

    public final void c8t6q() {
        qIyFhFZs("listing_swipe_animation_shown", new ArrayList());
    }

    public final void cSLNcU(String txnId) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new W7Cnq5(txnId, null), 3, null);
    }

    public final void e6rmnLZn(String tagName, String selectedMonthName, long txnDate, String source, Double tagAmount) {
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        Intrinsics.checkNotNullParameter(source, "source");
        this.tagName = tagName;
        this.source = source;
        this.navigationTagAmount = tagAmount;
        aJzbOa5L(selectedMonthName, txnDate);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f4 A[PHI: r2
  0x00f4: PHI (r2v6 java.lang.Double) = (r2v5 java.lang.Double), (r2v7 java.lang.Double) binds: [B:74:0x0103, B:70:0x00f2] A[DONT_GENERATE, DONT_INLINE]] */
    public final p020ah.RFQ3AA8 eeGvX4e(List items, String tagName, Double categoryBudget) {
        Object next;
        Object next2;
        String string;
        Double dValueOf;
        Double d10;
        String amount;
        Double doubleOrNull;
        String amount2;
        Double doubleOrNull2;
        List list = items;
        Iterator it2 = list.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.areEqual(((TagSummary) next).getType(), p497q7.SFMiYa.TYPE_DIGITAL_GOLD_RECEIVED_UPPER));
        TagSummary tagSummary = (TagSummary) next;
        Iterator it3 = list.iterator();
        do {
            if (!it3.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it3.next();
        } while (Intrinsics.areEqual(((TagSummary) next2).getType(), p497q7.SFMiYa.TYPE_DIGITAL_GOLD_RECEIVED_UPPER));
        TagSummary tagSummary2 = (TagSummary) next2;
        double dDoubleValue = (tagSummary2 == null || (amount2 = tagSummary2.getAmount()) == null || (doubleOrNull2 = StringsKt.toDoubleOrNull(amount2)) == null) ? 0.0d : doubleOrNull2.doubleValue();
        double dDoubleValue2 = (tagSummary == null || (amount = tagSummary.getAmount()) == null || (doubleOrNull = StringsKt.toDoubleOrNull(amount)) == null) ? 0.0d : doubleOrNull.doubleValue();
        boolean zZDWsfFRp = net.one97.paytm.passbook.consolidatedtags.domain.usecase.N1vNRFSd.eszJ2B0a.zDWsfFRp(tagName);
        boolean z10 = !zZDWsfFRp && dDoubleValue <= 0.0d && dDoubleValue2 > 0.0d;
        if (zZDWsfFRp) {
            string = this.appContext.getString(net.one97.paytm.passbook.Gyx10a.pb_money_invested_summary);
        } else if (z10) {
            if (tagSummary == null || (string = tagSummary.getTitle()) == null) {
                string = this.appContext.getString(net.one97.paytm.passbook.Gyx10a.pb_money_received_summary);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else {
                if (string.length() <= 0) {
                    string = null;
                }
                if (string == null) {
                    string = this.appContext.getString(net.one97.paytm.passbook.Gyx10a.pb_money_received_summary);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
            }
        } else if (tagSummary2 == null || (string = tagSummary2.getTitle()) == null) {
            string = this.appContext.getString(net.one97.paytm.passbook.Gyx10a.pb_money_spent_summary);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            if (string.length() <= 0) {
                string = null;
            }
            if (string == null) {
                string = this.appContext.getString(net.one97.paytm.passbook.Gyx10a.pb_money_spent_summary);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
        }
        String str = string;
        Intrinsics.checkNotNull(str);
        if (z10) {
            dDoubleValue = dDoubleValue2;
        }
        double dAbs = Math.abs(dDoubleValue);
        if (z10) {
            d10 = null;
        } else if (zZDWsfFRp) {
            dValueOf = Double.valueOf(dDoubleValue2);
            if (dValueOf.doubleValue() > 0.0d) {
                d10 = dValueOf;
            } else {
                d10 = null;
            }
        } else {
            if (tagSummary2 != null) {
                dValueOf = Double.valueOf(dDoubleValue2);
                if (dValueOf.doubleValue() > 0.0d) {
                    d10 = dValueOf;
                }
            }
            d10 = null;
        }
        return new p020ah.RFQ3AA8(str, dAbs, d10, Sh.RFQ3AA8.aXYSYCVY(tagName).eszJ2B0a(), (zZDWsfFRp || z10) ? false : true, z10, categoryBudget);
    }

    public final void ewis9(NetworkCustomError networkCustomError, JsonObject paginationParams, JsonObject extendedInfo, ah.AAnYcst.MY3jR month) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new U080F(networkCustomError, this, paginationParams, extendedInfo, month, null), 3, null);
    }

    public final void hLnhOuCL(String txnId) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new GU39Hcg(txnId, null), 3, null);
    }

    /* JADX INFO: renamed from: j7Fl83, reason: from getter */
    public final Qq2TyU2J getSwipeActionEvents() {
        return this.swipeActionEvents;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00ca  */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v9, types: [T, java.util.List] */
    public final void jG8vLKI(final PaymentHistoryResponse data, final ah.AAnYcst.MY3jR month) {
        ArrayList<PaymentHistoryTransactionItems> arrayList;
        String string;
        final TagsSummaryViewModel tagsSummaryViewModel = this;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (data == null || (arrayList = data.getTxns()) == null) {
            arrayList = new ArrayList<>();
        }
        if (arrayList.size() > 1) {
            CollectionsKt.sortWith(arrayList, new XbU7b());
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Object value = tagsSummaryViewModel._transactionListState.getValue();
        ah.N1vNRFSd.RFQ3AA8 rfq3aa8 = value instanceof ah.N1vNRFSd.RFQ3AA8 ? (ah.N1vNRFSd.RFQ3AA8) value : null;
        List listIvfTYNl = rfq3aa8 != null ? rfq3aa8.ivfTYNl() : null;
        if (listIvfTYNl == null) {
            listIvfTYNl = CollectionsKt.emptyList();
        }
        objectRef.element = CollectionsKt.toMutableList((Collection) listIvfTYNl);
        String str = "";
        for (PaymentHistoryTransactionItems paymentHistoryTransactionItems : CollectionsKt.distinct(arrayList)) {
            if (!((List) objectRef.element).contains(paymentHistoryTransactionItems)) {
                final long j10 = tagsSummaryViewModel.nameLogoFetchTime;
                if (month == null) {
                    net.one97.paytm.passbook.utility.JQAVH jqavh = net.one97.paytm.passbook.utility.JQAVH.rtsRj;
                    Long txnDate = paymentHistoryTransactionItems.getTxnDate();
                    string = StringsKt.trim((CharSequence) net.one97.paytm.passbook.utility.NUIvmoc.kOOHmYh(jqavh.cD2sVQK(txnDate != null ? txnDate.longValue() : 0L, "MMMM yyyy"))).toString();
                    if (Intrinsics.areEqual(str, string)) {
                        string = str;
                    } else {
                        Long txnDate2 = paymentHistoryTransactionItems.getTxnDate();
                        Mg.W7Cnq5 w7Cnq5 = new Mg.W7Cnq5(string, txnDate2 != null ? txnDate2.longValue() : 0L, null, null, 12, null);
                        if (!((List) objectRef.element).contains(w7Cnq5)) {
                            ((List) objectRef.element).add(w7Cnq5);
                        }
                    }
                } else {
                    string = str;
                }
                Db8eU7XV.eszJ2B0a.eszJ2B0a(paymentHistoryTransactionItems, true);
                ((List) objectRef.element).add(paymentHistoryTransactionItems);
                net.one97.paytm.passbook.utility.RNKsLmd rNKsLmd = net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a;
                rNKsLmd.hOK23P5(paymentHistoryTransactionItems, CuakH3s9.eszJ2B0a(tagsSummaryViewModel), new Function0() { // from class: net.one97.paytm.passbook.tagsummary.presentation.viewmodel.N1vNRFSd
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TagsSummaryViewModel.yFlnvGrD(j10, tagsSummaryViewModel, booleanRef, objectRef, data, month);
                    }
                });
                tagsSummaryViewModel = this;
                rNKsLmd.ajI4U(paymentHistoryTransactionItems, CuakH3s9.eszJ2B0a(this), new Function0() { // from class: net.one97.paytm.passbook.tagsummary.presentation.viewmodel.XbU7b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TagsSummaryViewModel.roOlr(j10, tagsSummaryViewModel, booleanRef, objectRef, data, month);
                    }
                });
                str = string;
            }
        }
        ?? YTRok27e = net.one97.paytm.passbook.utility.Bv3FS.rtsRj.yTRok27e((List) objectRef.element);
        objectRef.element = YTRok27e;
        List list = (List) YTRok27e;
        JsonElement paginationParams = data != null ? data.getPaginationParams() : null;
        JsonElement extendedInfo = data != null ? data.getExtendedInfo() : null;
        tagsSummaryViewModel.sgsBv(list, paginationParams, extendedInfo instanceof JsonObject ? (JsonObject) extendedInfo : null, month);
        booleanRef.element = true;
    }

    public final void l7N8t() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new Gyx10a(null), 3, null);
    }

    /* JADX INFO: renamed from: lfkSI, reason: from getter */
    public final CWlPQz9u getTagSummaryState() {
        return this.tagSummaryState;
    }

    public final void m9CVKvQy(PaymentHistoryTransactionItems transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new JQAVH(transaction, null), 3, null);
    }

    public final void mVdmkF() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new SFMiYa(null), 3, null);
    }

    public final void mVyDwN() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new AXWzg4r(null), 3, null);
    }

    public final void mam7B() {
        qIyFhFZs("listing_swipe_info_animation_shown", CollectionsKt.arrayListOf(p497q7.SFMiYa.SEARCH_URL_KEYWORD_ORGANIC));
    }

    public final void mnnFu(ah.AAnYcst.MY3jR selectedMonth, String tagName, boolean isActionRefresh) {
        IDClkQ0 iDClkQ0 = this.tagSummaryJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.tagSummaryJob = kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new LNd998w(selectedMonth, this, isActionRefresh, tagName, null), 3, null);
    }

    /* JADX INFO: renamed from: mpAwBV, reason: from getter */
    public final CWlPQz9u getHideTransactionState() {
        return this.hideTransactionState;
    }

    /* JADX INFO: renamed from: mtvoSHYx, reason: from getter */
    public final CWlPQz9u getPulseEvents() {
        return this.pulseEvents;
    }

    /* JADX INFO: renamed from: nuVNgEgU, reason: from getter */
    public final CWlPQz9u getTransactionListState() {
        return this.transactionListState;
    }

    public final void o8XBpFs(p202gi.LNd998w item, PaymentHistoryTransactionItems transaction) {
        long jAdXMZ;
        String str;
        Long txnDate = transaction.getTxnDate();
        if (txnDate != null) {
            jAdXMZ = net.one97.paytm.passbook.utility.JQAVH.rtsRj.adXMZ(txnDate.longValue());
        } else {
            jAdXMZ = 0;
        }
        String strValueOf = String.valueOf(jAdXMZ);
        String lowerCase = item.getName().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (item instanceof gi.LNd998w.AAnYcst) {
            str = net.one97.paytm.passbook.v2.util.Lx1jI.eszJ2B0a.eLbhX59K() ? "direct" : SFConstants.ITEM_TYPE_INTERSTITIAL_BS;
        } else {
            str = null;
        }
        qIyFhFZs("listing_swipe_cta_clicked", CollectionsKt.arrayListOf(lowerCase, str, strValueOf, transaction.getTxnTag(), String.valueOf(transaction.getAmount())));
    }

    public final void p9kPGd(PaymentHistoryTransactionItems transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new O5Z56VT6(transaction, null), 3, null);
    }

    public final void pOWyalWZ() {
        Object value = this.monthListState.getValue();
        ah.MY3jR.AAnYcst aAnYcst = value instanceof ah.MY3jR.AAnYcst ? (ah.MY3jR.AAnYcst) value : null;
        ah.AAnYcst.MY3jR mY3jRIvfTYNl = aAnYcst != null ? aAnYcst.ivfTYNl() : null;
        String str = this.tagName;
        if (str == null) {
            str = "";
        }
        mbqfW(this, mY3jRIvfTYNl, str, false, 4, null);
    }

    public final List rFPiQv6() {
        return (List) this.swipeItemsList.getValue();
    }

    public final void rJf1uA1G(int listIndex, PaymentHistoryTransactionItems transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        qIyFhFZs("listing_swipe_initiated", CollectionsKt.arrayListOf(String.valueOf(listIndex), CollectionsKt.joinToString$default(ywA25jds(transaction), ",", null, null, 0, null, new Function1() { // from class: net.one97.paytm.passbook.tagsummary.presentation.viewmodel.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TagsSummaryViewModel.b1ka9((p202gi.LNd998w) obj);
            }
        }, 30, null)));
    }

    public final void sgsBv(List items, JsonElement paginationParams, JsonObject extendedInfo, ah.AAnYcst.MY3jR month) {
        Objects.toString(items);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new VI3TfJlk(items, paginationParams, extendedInfo, month, null), 3, null);
    }

    public final void sjlceay(p202gi.LNd998w item, PaymentHistoryTransactionItems transaction) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        o8XBpFs(item, transaction);
        if (item instanceof gi.LNd998w.AAnYcst) {
            p9kPGd(transaction);
            return;
        }
        if (item instanceof gi.LNd998w.MY3jR) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new Lx1jI(transaction, null), 3, null);
            return;
        }
        if (!(item instanceof gi.LNd998w.RFQ3AA8)) {
            if (!(item instanceof p202gi.LNd998w.C1381LNd998w)) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            String repeatPaymentUrl = transaction.getRepeatPaymentUrl();
            if (repeatPaymentUrl != null) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new Bv3FS(repeatPaymentUrl, null), 3, null);
            }
        }
    }

    public final void uGNMI(PaymentHistoryTransactionItems transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new MY3jR(transaction, null), 3, null);
    }

    public final void um2Aw(String txnId) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new NUIvmoc(txnId, null), 3, null);
    }

    public final boolean wbdsoq() {
        return ((Boolean) this.isRevampEnabled.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: xh7Miikf, reason: from getter */
    public final CWlPQz9u getTxnSSOTokenError() {
        return this.txnSSOTokenError;
    }

    /* JADX INFO: renamed from: ygu2r, reason: from getter */
    public final String getTagName() {
        return this.tagName;
    }

    /* JADX INFO: renamed from: ytuWpJ, reason: from getter */
    public final CWlPQz9u getMonthListState() {
        return this.monthListState;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0081  */
    public final List ywA25jds(PaymentHistoryTransactionItems txn) {
        String repeatPaymentUrl;
        Intrinsics.checkNotNullParameter(txn, "txn");
        List<String> listRFPiQv6 = rFPiQv6();
        ArrayList arrayList = new ArrayList();
        for (String str : listRFPiQv6) {
            p202gi.LNd998w rfq3aa8 = gi.LNd998w.AAnYcst.eszJ2B0a;
            if (!Intrinsics.areEqual(str, rfq3aa8.getName())) {
                rfq3aa8 = gi.LNd998w.MY3jR.eszJ2B0a;
                if (Intrinsics.areEqual(str, rfq3aa8.getName())) {
                    String txnTag = txn.getTxnTag();
                    if (txnTag == null || txnTag.length() == 0) {
                        rfq3aa8 = null;
                    }
                } else {
                    Integer txnIndicator = txn.getTxnIndicator();
                    if (!Intrinsics.areEqual(str, new gi.LNd998w.RFQ3AA8(txnIndicator != null ? txnIndicator.intValue() : -1).getName()) || (repeatPaymentUrl = txn.getRepeatPaymentUrl()) == null || repeatPaymentUrl.length() == 0) {
                        rfq3aa8 = null;
                    } else {
                        Integer txnIndicator2 = txn.getTxnIndicator();
                        rfq3aa8 = new gi.LNd998w.RFQ3AA8(txnIndicator2 != null ? txnIndicator2.intValue() : -1);
                    }
                }
            }
            if (rfq3aa8 != null) {
                arrayList.add(rfq3aa8);
            }
        }
        return arrayList;
    }

    public final void zqwV0(JsonObject paginationParams, JsonObject extendedInfo, ah.AAnYcst.MY3jR month) {
        IDClkQ0 iDClkQ0 = this.transactionsJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.transactionsJob = kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new AAnYcst(paginationParams, this, month, extendedInfo, null), 3, null);
    }
}

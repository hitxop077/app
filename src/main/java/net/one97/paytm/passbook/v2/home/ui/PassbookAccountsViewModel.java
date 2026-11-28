package net.one97.paytm.passbook.v2.home.ui;

import Mj.UpiMultiPspProfileResponse;
import Oa.zP.COsHXoE;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.passbook.utility.GTMLoader;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p537ri.ButtonCta;
import p537ri.Info;
import p537ri.Instrument;
import p537ri.InstrumentBottomSheet;
import p537ri.Meta;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010#\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ%\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0017\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010!\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'J1\u0010*\u001a\u0014\u0012\u0004\u0012\u00020\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0)0\u000e2\u0006\u0010(\u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\u0016H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010\nJ\u000f\u0010-\u001a\u00020\u001fH\u0002¢\u0006\u0004\b-\u0010.J!\u00102\u001a\u00020\b2\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00101\u001a\u00020\u000fH\u0007¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\b2\b\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b4\u00105J\u001d\u00108\u001a\u00020\b2\u0006\u00106\u001a\u00020\u00192\u0006\u00107\u001a\u00020\u0019¢\u0006\u0004\b8\u00109J\u001f\u0010<\u001a\u00020\b2\b\u0010:\u001a\u0004\u0018\u00010\u00192\u0006\u0010;\u001a\u00020\f¢\u0006\u0004\b<\u0010=J\u001d\u0010A\u001a\u0004\u0018\u00010@2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020>0\u0013¢\u0006\u0004\bA\u0010BJ\u0015\u0010D\u001a\u00020\b2\u0006\u0010C\u001a\u00020\u0019¢\u0006\u0004\bD\u0010\u001cJ\u0015\u0010E\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010\u0013¢\u0006\u0004\bE\u0010FJ\u0015\u0010H\u001a\u00020\b2\u0006\u0010G\u001a\u00020\u0019¢\u0006\u0004\bH\u0010\u001cJ#\u0010M\u001a\u00020\b2\u0014\u0010L\u001a\u0010\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020K\u0018\u00010I¢\u0006\u0004\bM\u0010NJ\u0015\u0010P\u001a\u00020\b2\u0006\u0010O\u001a\u00020\u0019¢\u0006\u0004\bP\u0010\u001cJ\r\u0010Q\u001a\u00020\b¢\u0006\u0004\bQ\u0010\nJ5\u0010T\u001a\u00020\b2\b\u0010R\u001a\u0004\u0018\u00010\u00192\b\u00100\u001a\u0004\u0018\u00010/2\b\u00101\u001a\u0004\u0018\u00010\u000f2\b\u0010S\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\bT\u0010UJ\r\u0010V\u001a\u00020\b¢\u0006\u0004\bV\u0010\nJ\r\u0010W\u001a\u00020\u001f¢\u0006\u0004\bW\u0010.J\u0017\u0010Z\u001a\u00020\b2\b\u0010Y\u001a\u0004\u0018\u00010X¢\u0006\u0004\bZ\u0010[J\u0015\u0010]\u001a\u00020\b2\u0006\u0010\\\u001a\u00020\u000f¢\u0006\u0004\b]\u0010^R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010e\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\bc\u0010dR\u001c\u0010i\u001a\n f*\u0004\u0018\u00010\u00190\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR.\u0010m\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0)0\u000e0j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u001c\u0010o\u001a\b\u0012\u0004\u0012\u00020\u001f0j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010lR\u001c\u0010q\u001a\b\u0012\u0004\u0012\u00020>0j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010lR\u001e\u0010s\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010X0j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010lR*\u0010y\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010F\"\u0004\bw\u0010xR3\u0010\u0082\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020{\u0018\u00010z8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R.\u0010\u0084\u0001\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0006\u0012\u0004\u0018\u00010/0\u000e0j8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010lR#\u0010\u0089\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0086\u00010\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R&\u0010\u008f\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0086\u00010\u008a\u00018\u0006¢\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R&\u0010\u0091\u0001\u001a\u0010\u0012\f\u0012\n f*\u0004\u0018\u00010\u001f0\u001f0j8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0090\u0001\u0010lR&\u0010\u0093\u0001\u001a\u0010\u0012\f\u0012\n f*\u0004\u0018\u00010\u001f0\u001f0j8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010lR\u0018\u0010\u0095\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010hR\u0019\u0010\u0098\u0001\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R&\u0010\u009a\u0001\u001a\u0010\u0012\f\u0012\n f*\u0004\u0018\u00010\u001f0\u001f0j8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0099\u0001\u0010lR&\u0010\u009c\u0001\u001a\u0010\u0012\f\u0012\n f*\u0004\u0018\u00010\u001f0\u001f0j8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009b\u0001\u0010lR\u001c\u0010 \u0001\u001a\u0005\u0018\u00010\u009d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0018\u0010¢\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¡\u0001\u0010hR\u001e\u0010¤\u0001\u001a\t\u0012\u0004\u0012\u00020\b0\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010\u0088\u0001R#\u0010§\u0001\u001a\t\u0012\u0004\u0012\u00020\b0\u008a\u00018\u0006¢\u0006\u0010\n\u0006\b¥\u0001\u0010\u008c\u0001\u001a\u0006\b¦\u0001\u0010\u008e\u0001R&\u0010©\u0001\u001a\u0010\u0012\f\u0012\n f*\u0004\u0018\u00010\u001f0\u001f0j8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¨\u0001\u0010lR!\u0010®\u0001\u001a\n\u0012\u0005\u0012\u00030«\u00010ª\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R\u001f\u0010²\u0001\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0005\b±\u0001\u0010.R(\u0010´\u0001\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b³\u0001\u0010\u0097\u0001\u001a\u0005\b´\u0001\u0010.\"\u0006\bµ\u0001\u0010¶\u0001R\u001e\u0010º\u0001\u001a\t\u0012\u0004\u0012\u00020\u00190·\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R,\u0010½\u0001\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0)0\u000e0j8F¢\u0006\b\u001a\u0006\b»\u0001\u0010¼\u0001R\u001a\u0010¿\u0001\u001a\b\u0012\u0004\u0012\u00020\u001f0j8F¢\u0006\b\u001a\u0006\b¾\u0001\u0010¼\u0001R\u001a\u0010Á\u0001\u001a\b\u0012\u0004\u0012\u00020>0j8F¢\u0006\b\u001a\u0006\bÀ\u0001\u0010¼\u0001R\u001c\u0010Ã\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010X0j8F¢\u0006\b\u001a\u0006\bÂ\u0001\u0010¼\u0001R+\u0010Ç\u0001\u001a\u0019\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0006\u0012\u0004\u0018\u00010/0\u000e0Ä\u00018F¢\u0006\b\u001a\u0006\bÅ\u0001\u0010Æ\u0001R\"\u0010É\u0001\u001a\u0010\u0012\f\u0012\n f*\u0004\u0018\u00010\u001f0\u001f0j8F¢\u0006\b\u001a\u0006\bÈ\u0001\u0010¼\u0001R\"\u0010Ë\u0001\u001a\u0010\u0012\f\u0012\n f*\u0004\u0018\u00010\u001f0\u001f0j8F¢\u0006\b\u001a\u0006\bÊ\u0001\u0010¼\u0001R\"\u0010Í\u0001\u001a\u0010\u0012\f\u0012\n f*\u0004\u0018\u00010\u001f0\u001f0j8F¢\u0006\b\u001a\u0006\bÌ\u0001\u0010¼\u0001R\"\u0010Ï\u0001\u001a\u0010\u0012\f\u0012\n f*\u0004\u0018\u00010\u001f0\u001f0j8F¢\u0006\b\u001a\u0006\bÎ\u0001\u0010¼\u0001R\"\u0010Ñ\u0001\u001a\u0010\u0012\f\u0012\n f*\u0004\u0018\u00010\u001f0\u001f0j8F¢\u0006\b\u001a\u0006\bÐ\u0001\u0010¼\u0001R\u001c\u0010Õ\u0001\u001a\n\u0012\u0005\u0012\u00030«\u00010Ò\u00018F¢\u0006\b\u001a\u0006\bÓ\u0001\u0010Ô\u0001¨\u0006Ö\u0001"}, d2 = {"Lnet/one97/paytm/passbook/v2/home/ui/PassbookAccountsViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lnet/one97/paytm/passbook/v2/home/domain/usecase/Lx1jI;", "passbookAccountUseCaseCollection", "Lkotlinx/coroutines/UjGBKKw;", "dispatcherIo", "<init>", "(Lnet/one97/paytm/passbook/v2/home/domain/usecase/Lx1jI;Lkotlinx/coroutines/UjGBKKw;)V", "", "lfkSI", "()V", "mtvoSHYx", "Lnet/one97/paytm/passbook/v2/home/ui/MY3jR;", "state", "Lkotlin/Pair;", "", "", "rOicYIrx", "(Lnet/one97/paytm/passbook/v2/home/ui/MY3jR;)Lkotlin/Pair;", "", "Lvi/MY3jR;", "list", "Lnet/one97/paytm/passbook/v2/home/ui/VVpVRy;", "uGNMI", "(Ljava/util/List;)Lnet/one97/paytm/passbook/v2/home/ui/VVpVRy;", "", "label", "nuVNgEgU", "(Ljava/lang/String;)V", "Lvi/N1vNRFSd$AAnYcst;", "data", "", "fromProfileCache", "j7Fl83", "(Lvi/N1vNRFSd$AAnYcst;Z)V", "LMg/SFMiYa;", "bannerPos", "LMg/U080F;", "dQccS3", "(LMg/SFMiYa;)LMg/U080F;", "isRefreshed", "Ljava/util/concurrent/CopyOnWriteArrayList;", "hLnhOuCL", "(ZLnet/one97/paytm/passbook/v2/home/ui/VVpVRy;)Lkotlin/Pair;", "nMgzJAb", "lAA5v0F", "()Z", "Lri/GU39Hcg;", "instrument", "pos", "lLajV96G", "(Lri/GU39Hcg;I)V", "xaBTL6e", "(Lri/GU39Hcg;)V", "url", "appendFileFinderString", "lRish", "(Ljava/lang/String;Ljava/lang/String;)V", "acrefID", "checkBalanceState", "rjEcYLh", "(Ljava/lang/String;Lnet/one97/paytm/passbook/v2/home/ui/MY3jR;)V", "Lvi/RFQ3AA8;", "updatedInstruments", "Lvi/W7Cnq5;", "xtQACAHT", "(Ljava/util/List;)Lvi/W7Cnq5;", "screenName", "nTsRtF9", "m8rcW6", "()Ljava/util/List;", "it", "yFlnvGrD", "Lnet/one97/paytm/pluginupi/common/utils/GMtmhHQ;", "Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;", "LMj/U080F;", "upiPluginEither", "jG8vLKI", "(Lnet/one97/paytm/pluginupi/common/utils/GMtmhHQ;)V", "category", "roOlr", "ywA25jds", "errorMsg", "errorCode", "e6rmnLZn", "(Ljava/lang/String;Lri/GU39Hcg;Ljava/lang/Integer;Ljava/lang/String;)V", "rFPiQv6", "ygu2r", "Lxi/RFQ3AA8;", p497q7.SFMiYa.KEY_DETAILS, "cSLNcU", "(Lxi/RFQ3AA8;)V", "count", "pOWyalWZ", "(I)V", "njNibPNp", "Lnet/one97/paytm/passbook/v2/home/domain/usecase/Lx1jI;", "vo5p9AUA", "Lkotlinx/coroutines/UjGBKKw;", "gmzPK", "I", "TOP_AD_BANNER_ORDER", "kotlin.jvm.PlatformType", "zYD7SXW6", "Ljava/lang/String;", RkpDetection.RKP_TAG, "Landroidx/lifecycle/AfGFIA;", "xINpNt2d", "Landroidx/lifecycle/AfGFIA;", "_upperViewList", "fdmP9GD", "_passbookIsAuthFailure", "vskcqLTQ", "_topWidgetInstrument", "pz7TsV", "_scratchCardDetails", "dNE3s", "Ljava/util/List;", "getCategoriesResponse", "setCategoriesResponse", "(Ljava/util/List;)V", "categoriesResponse", "", "Lri/HicDZW;", "i2VlO", "Ljava/util/Map;", "rGuJugJ", "()Ljava/util/Map;", "setBottomSheetMap", "(Ljava/util/Map;)V", "bottomSheetMap", "zigsCJW", "_getUpiBal", "Lkotlinx/coroutines/flow/AliKj1I;", "Lxi/MY3jR;", "ca3iT", "Lkotlinx/coroutines/flow/AliKj1I;", "_showErrorBottomSheet", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "bBHqyf", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "eeGvX4e", "()Lkotlinx/coroutines/flow/Qq2TyU2J;", "showErrorBottomSheet", "xnFvJEz", "_refreshLater", "cOkM2", "_refreshOnError", "sRtu3PUY", "identifierCount", "ytgMq", "Z", "isRenderedFromProfileCache", "lw3QOa", "_fallbackToProfile", "qLTwSRg", "_animateSound", "Lvi/LNd998w;", "kEFka3", "Lvi/LNd998w;", "tempError", "nhkrxQ", "pulseEventCategory", "gzG2nSGx", "_scrollToTopEvents", "aunfN", "kwniG", "scrollToTopEvents", "lxTJQA", "_loadingStateLiveData", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lvi/AAnYcst;", "c7YX1WU9", "Lkotlinx/coroutines/flow/ItX6BnZf;", "_downloadComplete", "unpHX", "Lkotlin/Lazy;", "mpAwBV", "isSfEnabled", "jac3rpKK", "isCheckBalanceInProgress", "xh7Miikf", "(Z)V", "", "egwiL", "Ljava/util/Set;", "autoFetchedAccRefIds", "aJzbOa5L", "()Landroidx/lifecycle/AfGFIA;", "upperViewList", "rJZoEBN", "passbookIsAuthFailure", "mbqfW", "topWidgetInstrument", "eGN7m5", "scratchCardDetails", "Landroidx/lifecycle/ZKBAd;", "hOufK", "()Landroidx/lifecycle/ZKBAd;", "getUpiBal", "gUh8W", "refreshLater", "kYt7w", "refreshOnError", "cS1hSU", "fallbackToProfile", "vtWRdB6", "animateSound", "lJEvO", "loadingStateLiveData", "Lkotlinx/coroutines/flow/CWlPQz9u;", "aaT6EaG", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "downloadComplete", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PassbookAccountsViewModel extends androidx.lifecycle.Q5YIo {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public final kotlinx.coroutines.flow.Qq2TyU2J scrollToTopEvents;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final kotlinx.coroutines.flow.Qq2TyU2J showErrorBottomSheet;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public kotlinx.coroutines.flow.ItX6BnZf _downloadComplete;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public androidx.lifecycle.AfGFIA _refreshOnError;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public kotlinx.coroutines.flow.AliKj1I _showErrorBottomSheet;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public List categoriesResponse;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public final Set autoFetchedAccRefIds;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public androidx.lifecycle.AfGFIA _passbookIsAuthFailure;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final int TOP_AD_BANNER_ORDER;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final kotlinx.coroutines.flow.AliKj1I _scrollToTopEvents;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public Map bottomSheetMap;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public boolean isCheckBalanceInProgress;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public p658vi.LNd998w tempError;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public androidx.lifecycle.AfGFIA _fallbackToProfile;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public androidx.lifecycle.AfGFIA _loadingStateLiveData;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public String pulseEventCategory;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final net.one97.paytm.passbook.v2.home.domain.usecase.Lx1jI passbookAccountUseCaseCollection;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public androidx.lifecycle.AfGFIA _scratchCardDetails;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public androidx.lifecycle.AfGFIA _animateSound;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public String identifierCount;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public final Lazy isSfEnabled;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final kotlinx.coroutines.UjGBKKw dispatcherIo;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public androidx.lifecycle.AfGFIA _topWidgetInstrument;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public androidx.lifecycle.AfGFIA _upperViewList;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public androidx.lifecycle.AfGFIA _refreshLater;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public boolean isRenderedFromProfileCache;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final String TAG;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public androidx.lifecycle.AfGFIA _getUpiBal;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Instrument $instrument;
        final /* synthetic */ int $pos;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Instrument instrument, int i10, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$instrument = instrument;
            this.$pos = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = PassbookAccountsViewModel.this.new AAnYcst(this.$instrument, this.$pos, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            net.one97.paytm.passbook.common.compose.IMpOqqn mY3jR;
            String title;
            String subtitle;
            PassbookAccountsViewModel passbookAccountsViewModel;
            Instrument instrument;
            int i10;
            Meta meta;
            ButtonCta buttonCta;
            ButtonCta buttonCta2;
            Meta meta2;
            Meta meta3;
            Info info;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            String checkBalanceActionCode = null;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                Map bottomSheetMap = PassbookAccountsViewModel.this.getBottomSheetMap();
                if (bottomSheetMap != null) {
                    Instrument instrument2 = this.$instrument;
                    InstrumentBottomSheet instrumentBottomSheet = (InstrumentBottomSheet) bottomSheetMap.get((instrument2 == null || (meta2 = instrument2.getMeta()) == null) ? null : meta2.getCheckBalanceActionCode());
                    if (instrumentBottomSheet != null) {
                        PassbookAccountsViewModel passbookAccountsViewModel2 = PassbookAccountsViewModel.this;
                        Instrument instrument3 = this.$instrument;
                        int i12 = this.$pos;
                        kotlinx.coroutines.flow.AliKj1I aliKj1I = passbookAccountsViewModel2._showErrorBottomSheet;
                        String logoUrl = instrumentBottomSheet.getLogoUrl();
                        if (logoUrl == null || logoUrl.length() <= 0) {
                            String logoUrl2 = instrument3 != null ? instrument3.getLogoUrl() : null;
                            String str = "";
                            if (instrument3 == null || (title = instrument3.getTitle()) == null) {
                                title = "";
                            }
                            if (instrument3 != null && (subtitle = instrument3.getSubtitle()) != null) {
                                str = subtitle;
                            }
                            mY3jR = new net.one97.paytm.passbook.common.compose.IMpOqqn.MY3jR(logoUrl2, title, str);
                        } else {
                            mY3jR = new net.one97.paytm.passbook.common.compose.IMpOqqn.RFQ3AA8(instrumentBottomSheet.getLogoUrl());
                        }
                        net.one97.paytm.passbook.common.compose.IMpOqqn iMpOqqn = mY3jR;
                        String heading = instrumentBottomSheet.getHeading();
                        String string = (heading == null || heading.length() <= 0) ? passbookAccountsViewModel2.passbookAccountUseCaseCollection.eLbhX59K().getString(net.one97.paytm.passbook.Gyx10a.pb_error_title) : instrumentBottomSheet.getHeading();
                        String msg = instrumentBottomSheet.getMsg();
                        String string2 = (msg == null || msg.length() <= 0) ? passbookAccountsViewModel2.passbookAccountUseCaseCollection.eLbhX59K().getString(net.one97.paytm.passbook.Gyx10a.pb_error_msg) : instrumentBottomSheet.getMsg();
                        List<ButtonCta> btnCta = instrumentBottomSheet.getBtnCta();
                        String text = (btnCta == null || (buttonCta2 = (ButtonCta) CollectionsKt.getOrNull(btnCta, 0)) == null) ? null : buttonCta2.getText();
                        List<ButtonCta> btnCta2 = instrumentBottomSheet.getBtnCta();
                        p716xi.MY3jR mY3jR2 = new p716xi.MY3jR(new net.one97.paytm.passbook.common.compose.H8UuVVi(iMpOqqn, string, string2, text, (btnCta2 == null || (buttonCta = (ButtonCta) CollectionsKt.getOrNull(btnCta2, 0)) == null) ? null : buttonCta.getDeeplink()), Boxing.boxInt(i12), instrument3, "Single API failure", (instrument3 == null || (meta = instrument3.getMeta()) == null) ? null : meta.getCheckBalanceActionCode());
                        this.L$0 = qLaNltKD;
                        this.L$1 = passbookAccountsViewModel2;
                        this.L$2 = instrument3;
                        this.I$0 = i12;
                        this.label = 1;
                        if (aliKj1I.emit(mY3jR2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        passbookAccountsViewModel = passbookAccountsViewModel2;
                        instrument = instrument3;
                        i10 = i12;
                    }
                    return Unit.INSTANCE;
                }
                PassbookAccountsViewModel.this._getUpiBal.setValue(new Pair(Boxing.boxInt(this.$pos), this.$instrument));
                return Unit.INSTANCE;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = this.I$0;
            instrument = (Instrument) this.L$2;
            passbookAccountsViewModel = (PassbookAccountsViewModel) this.L$1;
            ResultKt.throwOnFailure(obj);
            net.one97.paytm.passbook.v2.home.domain.usecase.VVpVRy vVpVRyIvfTYNl = passbookAccountsViewModel.passbookAccountUseCaseCollection.ivfTYNl();
            String str2 = passbookAccountsViewModel.pulseEventCategory;
            String action = (instrument == null || (info = instrument.getInfo()) == null) ? null : info.getAction();
            String strValueOf = String.valueOf(i10);
            String title2 = instrument != null ? instrument.getTitle() : null;
            if (instrument != null && (meta3 = instrument.getMeta()) != null) {
                checkBalanceActionCode = meta3.getCheckBalanceActionCode();
            }
            vVpVRyIvfTYNl.eszJ2B0a(str2, action, CollectionsKt.arrayListOf(strValueOf, title2, "Single API failure", checkBalanceActionCode, "carousel view"), "", "/uth_passbook_myaccounts");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ String $screenName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String str, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$screenName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PassbookAccountsViewModel.this.new LNd998w(this.$screenName, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.passbook.v2.home.domain.usecase.JQAVH jqavhZDWsfFRp = PassbookAccountsViewModel.this.passbookAccountUseCaseCollection.zDWsfFRp();
                String str = this.$screenName;
                String str2 = PassbookAccountsViewModel.this.identifierCount;
                this.label = 1;
                obj = jqavhZDWsfFRp.eszJ2B0a(str, str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            p658vi.N1vNRFSd n1vNRFSd = (p658vi.N1vNRFSd) obj;
            if (n1vNRFSd instanceof vi.N1vNRFSd.AAnYcst) {
                PassbookAccountsViewModel.this.j7Fl83((vi.N1vNRFSd.AAnYcst) n1vNRFSd, false);
                PassbookAccountsViewModel.this.nuVNgEgU("api");
            } else {
                if (!(n1vNRFSd instanceof vi.N1vNRFSd.MY3jR)) {
                    throw new NoWhenBranchMatchedException();
                }
                vi.N1vNRFSd.MY3jR mY3jR = (vi.N1vNRFSd.MY3jR) n1vNRFSd;
                if (mY3jR.eszJ2B0a().aXYSYCVY() == 401) {
                    PassbookAccountsViewModel.this._passbookIsAuthFailure.setValue(Boxing.boxBoolean(true));
                } else {
                    PassbookAccountsViewModel.this.tempError = mY3jR.eszJ2B0a();
                    PassbookAccountsViewModel.this._fallbackToProfile.setValue(Boxing.boxBoolean(true));
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $accRefId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$accRefId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = PassbookAccountsViewModel.this.new MY3jR(this.$accRefId, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM429constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = this.$accRefId;
                    Result.Companion companion = Result.INSTANCE;
                    net.one97.paytm.passbook.MY3jR mY3jRAXYSYCVY = net.one97.paytm.passbook.AAnYcst.aXYSYCVY();
                    this.label = 1;
                    obj = mY3jRAXYSYCVY.getPostpaidBalance(str, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                objM429constructorimpl = Result.m429constructorimpl((p537ri.Bv3FS) obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = null;
            }
            p537ri.Bv3FS bv3FS = (p537ri.Bv3FS) objM429constructorimpl;
            String strEszJ2B0a = bv3FS != null ? bv3FS.eszJ2B0a() : null;
            String strAXYSYCVY = bv3FS != null ? bv3FS.aXYSYCVY() : null;
            PassbookAccountsViewModel.this.rjEcYLh(this.$accRefId, (strEszJ2B0a == null || strAXYSYCVY == null) ? net.one97.paytm.passbook.v2.home.ui.MY3jR.RFQ3AA8.eszJ2B0a : new net.one97.paytm.passbook.v2.home.ui.MY3jR.AAnYcst(strEszJ2B0a, strAXYSYCVY, null, true, 4, null));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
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
            return PassbookAccountsViewModel.this.new N1vNRFSd(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = PassbookAccountsViewModel.this._scrollToTopEvents;
                Unit unit = Unit.INSTANCE;
                this.label = 1;
                if (aliKj1I.emit(unit, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $appendFileFinderString;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str, String str2, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$url = str;
            this.$appendFileFinderString = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PassbookAccountsViewModel.this.new RFQ3AA8(this.$url, this.$appendFileFinderString, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            p597th.MY3jR mY3jRAXYSYCVY;
            NetworkCustomError networkCustomErrorAXYSYCVY;
            p597th.MY3jR mY3jRAXYSYCVY2;
            String filePath;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Thread.currentThread().getName();
                net.one97.paytm.passbook.v2.home.domain.usecase.RFQ3AA8 rfq3aa8AXYSYCVY = PassbookAccountsViewModel.this.passbookAccountUseCaseCollection.aXYSYCVY();
                String str = this.$url;
                String str2 = this.$appendFileFinderString;
                this.label = 1;
                obj = rfq3aa8AXYSYCVY.eszJ2B0a(str, str2, this);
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
            String message = null;
            if (aAnYcst == null || aAnYcst.eLbhX59K() != p597th.XbU7b.SUCCESS) {
                Integer numBoxInt = (aAnYcst == null || (mY3jRAXYSYCVY2 = aAnYcst.aXYSYCVY()) == null) ? null : Boxing.boxInt(mY3jRAXYSYCVY2.eLbhX59K());
                if (aAnYcst != null && (mY3jRAXYSYCVY = aAnYcst.aXYSYCVY()) != null && (networkCustomErrorAXYSYCVY = mY3jRAXYSYCVY.aXYSYCVY()) != null) {
                    message = networkCustomErrorAXYSYCVY.getMessage();
                }
                Ac.HicDZW.aXYSYCVY(6, "Audio File fail", numBoxInt + "---" + message + "---" + this.$url);
            } else {
                p537ri.MY3jR mY3jR = (p537ri.MY3jR) aAnYcst.eszJ2B0a();
                if (mY3jR == null || (filePath = mY3jR.getFilePath()) == null) {
                    String str3 = this.$url;
                    p537ri.MY3jR mY3jR2 = (p537ri.MY3jR) aAnYcst.eszJ2B0a();
                    Ac.HicDZW.aXYSYCVY(6, "Audio File fail", (mY3jR2 != null ? mY3jR2.getError() : null) + "---" + str3);
                } else {
                    PassbookAccountsViewModel.this._downloadComplete.setValue(new p658vi.AAnYcst.C2298AAnYcst(filePath));
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $errorCode;
        final /* synthetic */ String $errorMsg;
        final /* synthetic */ Instrument $instrument;
        final /* synthetic */ Integer $pos;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(String str, Integer num, Instrument instrument, String str2, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$errorMsg = str;
            this.$pos = num;
            this.$instrument = instrument;
            this.$errorCode = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PassbookAccountsViewModel.this.new W7Cnq5(this.$errorMsg, this.$pos, this.$instrument, this.$errorCode, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = PassbookAccountsViewModel.this._showErrorBottomSheet;
                net.one97.paytm.passbook.common.compose.IMpOqqn.AAnYcst aAnYcst = new net.one97.paytm.passbook.common.compose.IMpOqqn.AAnYcst(net.one97.paytm.passbook.SFMiYa.placeholder_receive_money);
                String string = PassbookAccountsViewModel.this.passbookAccountUseCaseCollection.eLbhX59K().getString(net.one97.paytm.passbook.Gyx10a.pb_error_title);
                String str = this.$errorMsg;
                p716xi.MY3jR mY3jR = new p716xi.MY3jR(new net.one97.paytm.passbook.common.compose.H8UuVVi(aAnYcst, string, (str == null || str.length() == 0) ? PassbookAccountsViewModel.this.passbookAccountUseCaseCollection.eLbhX59K().getString(net.one97.paytm.passbook.Gyx10a.pb_error_msg) : this.$errorMsg, PassbookAccountsViewModel.this.passbookAccountUseCaseCollection.eLbhX59K().getString(net.one97.paytm.passbook.Gyx10a.pb_error_cta), null, 16, null), this.$pos, this.$instrument, "PMS failure", this.$errorCode);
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ net.one97.paytm.pluginupi.common.utils.GMtmhHQ $upiPluginEither;
        int label;
        final /* synthetic */ PassbookAccountsViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(net.one97.paytm.pluginupi.common.utils.GMtmhHQ gMtmhHQ, PassbookAccountsViewModel passbookAccountsViewModel, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$upiPluginEither = gMtmhHQ;
            this.this$0 = passbookAccountsViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new XbU7b(this.$upiPluginEither, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$upiPluginEither instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) {
                    net.one97.paytm.passbook.v2.home.domain.usecase.MY3jR mY3jREszJ2B0a = this.this$0.passbookAccountUseCaseCollection.eszJ2B0a();
                    UpiMultiPspProfileResponse upiMultiPspProfileResponse = (UpiMultiPspProfileResponse) ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) this.$upiPluginEither).eLbhX59K();
                    this.label = 1;
                    obj = mY3jREszJ2B0a.eszJ2B0a(upiMultiPspProfileResponse, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    this.this$0.nMgzJAb();
                }
                this.this$0._fallbackToProfile.setValue(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p658vi.N1vNRFSd n1vNRFSd = (p658vi.N1vNRFSd) obj;
            if (n1vNRFSd instanceof vi.N1vNRFSd.AAnYcst) {
                this.this$0.j7Fl83((vi.N1vNRFSd.AAnYcst) n1vNRFSd, true);
                this.this$0.nuVNgEgU("fallback");
            } else {
                this.this$0.nMgzJAb();
            }
            this.this$0._fallbackToProfile.setValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public PassbookAccountsViewModel(net.one97.paytm.passbook.v2.home.domain.usecase.Lx1jI passbookAccountUseCaseCollection, kotlinx.coroutines.UjGBKKw dispatcherIo) {
        Intrinsics.checkNotNullParameter(passbookAccountUseCaseCollection, "passbookAccountUseCaseCollection");
        Intrinsics.checkNotNullParameter(dispatcherIo, "dispatcherIo");
        this.passbookAccountUseCaseCollection = passbookAccountUseCaseCollection;
        this.dispatcherIo = dispatcherIo;
        this.TOP_AD_BANNER_ORDER = -100;
        this.TAG = PassbookAccountsViewModel.class.getSimpleName();
        this._upperViewList = new androidx.lifecycle.AfGFIA();
        this._passbookIsAuthFailure = new androidx.lifecycle.AfGFIA();
        this._topWidgetInstrument = new androidx.lifecycle.AfGFIA();
        this._scratchCardDetails = new androidx.lifecycle.AfGFIA(null);
        this._getUpiBal = new androidx.lifecycle.AfGFIA();
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY = kotlinx.coroutines.flow.RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._showErrorBottomSheet = aliKj1IAXYSYCVY;
        this.showErrorBottomSheet = kotlinx.coroutines.flow.Lx1jI.eszJ2B0a(aliKj1IAXYSYCVY);
        Boolean bool = Boolean.FALSE;
        this._refreshLater = new androidx.lifecycle.AfGFIA(bool);
        this._refreshOnError = new androidx.lifecycle.AfGFIA(bool);
        this.identifierCount = "";
        this._fallbackToProfile = new androidx.lifecycle.AfGFIA(bool);
        this._animateSound = new androidx.lifecycle.AfGFIA(bool);
        this.pulseEventCategory = "uth_passbook";
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY2 = kotlinx.coroutines.flow.RNKsLmd.aXYSYCVY(0, 1, null, 5, null);
        this._scrollToTopEvents = aliKj1IAXYSYCVY2;
        this.scrollToTopEvents = kotlinx.coroutines.flow.Lx1jI.eszJ2B0a(aliKj1IAXYSYCVY2);
        this._loadingStateLiveData = new androidx.lifecycle.AfGFIA(bool);
        this._downloadComplete = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(vi.AAnYcst.MY3jR.eszJ2B0a);
        this.isSfEnabled = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.JmXmcSi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(PassbookAccountsViewModel.ytuWpJ());
            }
        });
        this.autoFetchedAccRefIds = new LinkedHashSet();
    }

    public static final Unit ahxwvx7(PassbookAccountsViewModel passbookAccountsViewModel, boolean z10) {
        if (!z10) {
            passbookAccountsViewModel.mtvoSHYx();
        }
        return Unit.INSTANCE;
    }

    public static final Unit jcL6PiUV(PassbookAccountsViewModel passbookAccountsViewModel, Instrument instrument) {
        passbookAccountsViewModel.xaBTL6e(instrument);
        return Unit.INSTANCE;
    }

    public static final Unit mnnFu(PassbookAccountsViewModel passbookAccountsViewModel, boolean z10) {
        passbookAccountsViewModel._animateSound.setValue(Boolean.valueOf(z10));
        return Unit.INSTANCE;
    }

    private final boolean mpAwBV() {
        return ((Boolean) this.isSfEnabled.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void nuVNgEgU(String label) {
        this.passbookAccountUseCaseCollection.ivfTYNl().eszJ2B0a(this.pulseEventCategory, "passbook_accounts_section_loaded", CollectionsKt.arrayListOf(label, null, null, null, "carousel view"), "", "/uth_passbook_myaccounts");
    }

    public static final Unit o8XBpFs(PassbookAccountsViewModel passbookAccountsViewModel) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(passbookAccountsViewModel), null, null, passbookAccountsViewModel.new N1vNRFSd(null), 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit wbdsoq(PassbookAccountsViewModel passbookAccountsViewModel, boolean z10) {
        if (z10) {
            passbookAccountsViewModel.lfkSI();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ytuWpJ() {
        int iAx4dV = GTMLoader.eszJ2B0a.ax4dV();
        return iAx4dV == Mg.SFMiYa.ABOVE_ACCOUNT.getValue() || iAx4dV == Mg.SFMiYa.BELOW_ACCOUNT.getValue();
    }

    public static final Unit zqwV0(PassbookAccountsViewModel passbookAccountsViewModel, Instrument instrument, int i10) {
        passbookAccountsViewModel.lLajV96G(instrument, i10);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: aJzbOa5L, reason: from getter */
    public final androidx.lifecycle.AfGFIA get_upperViewList() {
        return this._upperViewList;
    }

    public final kotlinx.coroutines.flow.CWlPQz9u aaT6EaG() {
        return this._downloadComplete;
    }

    /* JADX INFO: renamed from: cS1hSU, reason: from getter */
    public final androidx.lifecycle.AfGFIA get_fallbackToProfile() {
        return this._fallbackToProfile;
    }

    public final void cSLNcU(p716xi.RFQ3AA8 details) {
        Objects.toString(details);
        this._scratchCardDetails.postValue(details);
    }

    public final void e6rmnLZn(String errorMsg, Instrument instrument, Integer pos, String errorCode) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), null, null, new W7Cnq5(errorMsg, pos, instrument, errorCode, null), 3, null);
    }

    /* JADX INFO: renamed from: eGN7m5, reason: from getter */
    public final androidx.lifecycle.AfGFIA get_scratchCardDetails() {
        return this._scratchCardDetails;
    }

    /* JADX INFO: renamed from: eeGvX4e, reason: from getter */
    public final kotlinx.coroutines.flow.Qq2TyU2J getShowErrorBottomSheet() {
        return this.showErrorBottomSheet;
    }

    /* JADX INFO: renamed from: gUh8W, reason: from getter */
    public final androidx.lifecycle.AfGFIA get_refreshLater() {
        return this._refreshLater;
    }

    public final Pair hLnhOuCL(boolean isRefreshed, VVpVRy state) {
        List listOZ7qYn;
        List listOZ7qYn2;
        Boolean boolValueOf = Boolean.valueOf(isRefreshed);
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        if (mpAwBV()) {
            int iAx4dV = GTMLoader.eszJ2B0a.ax4dV();
            Mg.SFMiYa sFMiYa = Mg.SFMiYa.ABOVE_ACCOUNT;
            if (iAx4dV == sFMiYa.getValue() && (listOZ7qYn2 = state.oZ7qYn()) != null && !listOZ7qYn2.isEmpty()) {
                copyOnWriteArrayList.add(dQccS3(sFMiYa));
            }
        }
        copyOnWriteArrayList.add(new Mg.U080F(22, new p716xi.AAnYcst(state)));
        if (mpAwBV()) {
            int iAx4dV2 = GTMLoader.eszJ2B0a.ax4dV();
            Mg.SFMiYa sFMiYa2 = Mg.SFMiYa.BELOW_ACCOUNT;
            if (iAx4dV2 == sFMiYa2.getValue() && (listOZ7qYn = state.oZ7qYn()) != null && !listOZ7qYn.isEmpty()) {
                copyOnWriteArrayList.add(dQccS3(sFMiYa2));
            }
        }
        return new Pair(boolValueOf, copyOnWriteArrayList);
    }

    public final androidx.lifecycle.ZKBAd hOufK() {
        return this._getUpiBal;
    }

    public final void j7Fl83(vi.N1vNRFSd.AAnYcst data, boolean fromProfileCache) {
        this.isRenderedFromProfileCache = fromProfileCache;
        this.categoriesResponse = data.aXYSYCVY();
        this.bottomSheetMap = data.eszJ2B0a();
        this._upperViewList.setValue(hLnhOuCL(true, uGNMI(data.aXYSYCVY())));
        p658vi.RFQ3AA8 rfq3aa8ELbhX59K = data.eLbhX59K();
        if (rfq3aa8ELbhX59K != null) {
            this._topWidgetInstrument.setValue(rfq3aa8ELbhX59K);
        }
        this._loadingStateLiveData.setValue(Boolean.FALSE);
    }

    public final void jG8vLKI(net.one97.paytm.pluginupi.common.utils.GMtmhHQ upiPluginEither) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), null, null, new XbU7b(upiPluginEither, this, null), 3, null);
    }

    /* JADX INFO: renamed from: kYt7w, reason: from getter */
    public final androidx.lifecycle.AfGFIA get_refreshOnError() {
        return this._refreshOnError;
    }

    /* JADX INFO: renamed from: kwniG, reason: from getter */
    public final kotlinx.coroutines.flow.Qq2TyU2J getScrollToTopEvents() {
        return this.scrollToTopEvents;
    }

    public final boolean lAA5v0F() {
        p658vi.MY3jR mY3jR;
        List list = this.categoriesResponse;
        if (list != null && (mY3jR = (p658vi.MY3jR) CollectionsKt.getOrNull(list, 0)) != null) {
            p658vi.W7Cnq5 w7Cnq5IvfTYNl = mY3jR.ivfTYNl();
            String strZDWsfFRp = w7Cnq5IvfTYNl != null ? w7Cnq5IvfTYNl.zDWsfFRp() : null;
            if (strZDWsfFRp != null && strZDWsfFRp.length() != 0) {
                return true;
            }
            List listELbhX59K = mY3jR.eLbhX59K();
            if (listELbhX59K != null) {
                List list2 = listELbhX59K;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (((p658vi.RFQ3AA8) it2.next()).eLbhX59K() instanceof net.one97.paytm.passbook.v2.home.ui.MY3jR.AAnYcst) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: lJEvO, reason: from getter */
    public final androidx.lifecycle.AfGFIA get_loadingStateLiveData() {
        return this._loadingStateLiveData;
    }

    public final void lLajV96G(Instrument instrument, int pos) {
        if (this.isCheckBalanceInProgress) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), null, null, new AAnYcst(instrument, pos, null), 3, null);
    }

    public final void lRish(String url, String appendFileFinderString) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(appendFileFinderString, "appendFileFinderString");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), this.dispatcherIo, null, new RFQ3AA8(url, appendFileFinderString, null), 2, null);
    }

    public final void lfkSI() {
        this._refreshOnError.setValue(Boolean.TRUE);
    }

    public final List m8rcW6() {
        p658vi.MY3jR mY3jR;
        List listELbhX59K;
        List list = this.categoriesResponse;
        if (list == null || (mY3jR = (p658vi.MY3jR) CollectionsKt.getOrNull(list, 0)) == null || (listELbhX59K = mY3jR.eLbhX59K()) == null) {
            return null;
        }
        return CollectionsKt.toList(listELbhX59K);
    }

    /* JADX INFO: renamed from: mbqfW, reason: from getter */
    public final androidx.lifecycle.AfGFIA get_topWidgetInstrument() {
        return this._topWidgetInstrument;
    }

    public final void mtvoSHYx() {
        this._refreshLater.setValue(Boolean.TRUE);
    }

    public final void nMgzJAb() {
        this._upperViewList.setValue(hLnhOuCL(true, new VVpVRy(false, false, null, this.tempError, null, null, new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.U080F
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PassbookAccountsViewModel.wbdsoq(this.njNibPNp, ((Boolean) obj).booleanValue());
            }
        }, null, null, 438, null)));
        this._loadingStateLiveData.setValue(Boolean.FALSE);
        nuVNgEgU("failure");
    }

    public final void nTsRtF9(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.categoriesResponse = null;
        this.autoFetchedAccRefIds.clear();
        this.isRenderedFromProfileCache = false;
        androidx.lifecycle.AfGFIA afGFIA = this._refreshLater;
        Boolean bool = Boolean.FALSE;
        afGFIA.setValue(bool);
        this._refreshOnError.setValue(bool);
        this._upperViewList.setValue(hLnhOuCL(false, new VVpVRy(true, false, null, null, null, null, null, null, null, 510, null)));
        androidx.lifecycle.AfGFIA afGFIA2 = this._loadingStateLiveData;
        Boolean bool2 = Boolean.TRUE;
        afGFIA2.setValue(bool2);
        if (this.passbookAccountUseCaseCollection.eLbhX59K().isNetworkAvailable()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), null, null, new LNd998w(screenName, null), 3, null);
        } else {
            this.tempError = new p658vi.LNd998w(this.passbookAccountUseCaseCollection.eLbhX59K().getString(net.one97.paytm.passbook.Gyx10a.passbook_no_internet_msg), -1);
            this._fallbackToProfile.setValue(bool2);
        }
    }

    public final void pOWyalWZ(int count) {
        p716xi.RFQ3AA8 rfq3aa8;
        p716xi.RFQ3AA8 rfq3aa8AXYSYCVY = null;
        if (count > 0 && (rfq3aa8 = (p716xi.RFQ3AA8) this._scratchCardDetails.getValue()) != null) {
            rfq3aa8AXYSYCVY = p716xi.RFQ3AA8.aXYSYCVY(rfq3aa8, count, null, 2, null);
        }
        cSLNcU(rfq3aa8AXYSYCVY);
    }

    public final void rFPiQv6() {
        ArrayList arrayList;
        this.autoFetchedAccRefIds.clear();
        List list = this.categoriesResponse;
        if (list != null) {
            List<p658vi.MY3jR> list2 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (p658vi.MY3jR mY3jR : list2) {
                List listELbhX59K = mY3jR.eLbhX59K();
                if (listELbhX59K != null) {
                    List<p658vi.RFQ3AA8> list3 = listELbhX59K;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                    for (p658vi.RFQ3AA8 rfq3aa8 : list3) {
                        net.one97.paytm.passbook.v2.home.ui.MY3jR mY3jRELbhX59K = rfq3aa8.eLbhX59K();
                        net.one97.paytm.passbook.v2.home.ui.MY3jR.RFQ3AA8 rfq3aa9 = net.one97.paytm.passbook.v2.home.ui.MY3jR.RFQ3AA8.eszJ2B0a;
                        arrayList.add(p658vi.RFQ3AA8.aXYSYCVY(rfq3aa8, null, null, null, 0.0f, 0.0f, null, (Intrinsics.areEqual(mY3jRELbhX59K, rfq3aa9) || (mY3jRELbhX59K != null && SFMiYa.aXYSYCVY(mY3jRELbhX59K))) ? mY3jRELbhX59K : rfq3aa9, 63, null));
                    }
                } else {
                    arrayList = null;
                }
                arrayList2.add(p658vi.MY3jR.aXYSYCVY(mY3jR, null, arrayList, null, null, 9, null));
            }
            this.categoriesResponse = arrayList2;
            this._upperViewList.postValue(hLnhOuCL(false, uGNMI(arrayList2)));
        }
    }

    /* JADX INFO: renamed from: rGuJugJ, reason: from getter */
    public final Map getBottomSheetMap() {
        return this.bottomSheetMap;
    }

    /* JADX INFO: renamed from: rJZoEBN, reason: from getter */
    public final androidx.lifecycle.AfGFIA get_passbookIsAuthFailure() {
        return this._passbookIsAuthFailure;
    }

    public final Pair rOicYIrx(net.one97.paytm.passbook.v2.home.ui.MY3jR state) {
        if (state instanceof net.one97.paytm.passbook.v2.home.ui.MY3jR.C1798MY3jR) {
            Double doubleOrNull = StringsKt.toDoubleOrNull(((net.one97.paytm.passbook.v2.home.ui.MY3jR.C1798MY3jR) state).eszJ2B0a());
            return new Pair(1, Double.valueOf(doubleOrNull != null ? doubleOrNull.doubleValue() : 0.0d));
        }
        if (!(state instanceof net.one97.paytm.passbook.v2.home.ui.MY3jR.AAnYcst)) {
            return new Pair(0, Double.valueOf(0.0d));
        }
        Double doubleOrNull2 = StringsKt.toDoubleOrNull(((net.one97.paytm.passbook.v2.home.ui.MY3jR.AAnYcst) state).eszJ2B0a());
        return new Pair(1, Double.valueOf(doubleOrNull2 != null ? doubleOrNull2.doubleValue() : 0.0d));
    }

    public final void rjEcYLh(String acrefID, net.one97.paytm.passbook.v2.home.ui.MY3jR checkBalanceState) {
        p658vi.MY3jR mY3jR;
        List listELbhX59K;
        Info info;
        String action;
        Meta meta;
        net.one97.paytm.passbook.v2.home.ui.MY3jR checkBalanceState2 = checkBalanceState;
        Intrinsics.checkNotNullParameter(checkBalanceState2, "checkBalanceState");
        List list = this.categoriesResponse;
        if (list == null || (mY3jR = (p658vi.MY3jR) CollectionsKt.firstOrNull(list)) == null || (listELbhX59K = mY3jR.eLbhX59K()) == null) {
            return;
        }
        List<p658vi.RFQ3AA8> list2 = listELbhX59K;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (p658vi.RFQ3AA8 rfq3aa8AXYSYCVY : list2) {
            if (acrefID != null) {
                Instrument instrumentOsx7Pl0E = rfq3aa8AXYSYCVY.osx7Pl0E();
                Pair pairFindAnyOf$default = null;
                if (Intrinsics.areEqual((instrumentOsx7Pl0E == null || (meta = instrumentOsx7Pl0E.getMeta()) == null) ? null : meta.getAccRefId(), acrefID)) {
                    Instrument instrumentOsx7Pl0E2 = rfq3aa8AXYSYCVY.osx7Pl0E();
                    if (instrumentOsx7Pl0E2 != null && (info = instrumentOsx7Pl0E2.getInfo()) != null && (action = info.getAction()) != null) {
                        pairFindAnyOf$default = StringsKt.findAnyOf$default(action, CollectionsKt.listOf((Object[]) new String[]{CJRConstants.UPI_CHECK_BALANCE, "UPI_CREDIT_CHECK_LIMIT", "UPI_CREDIT_LINE_CHECK_LIMIT"}), 0, false, 6, null);
                    }
                    if (pairFindAnyOf$default != null) {
                        rfq3aa8AXYSYCVY = p658vi.RFQ3AA8.aXYSYCVY(rfq3aa8AXYSYCVY, null, null, null, 0.0f, 0.0f, null, checkBalanceState2, 63, null);
                    }
                }
            }
            arrayList.add(rfq3aa8AXYSYCVY);
            checkBalanceState2 = checkBalanceState;
        }
        List mutableList = CollectionsKt.toMutableList((Collection) list);
        mutableList.set(0, p658vi.MY3jR.aXYSYCVY((p658vi.MY3jR) mutableList.get(0), null, arrayList, xtQACAHT(arrayList), null, 9, null));
        this.categoriesResponse = mutableList;
        this._upperViewList.setValue(hLnhOuCL(false, uGNMI(mutableList)));
    }

    public final void roOlr(String category) {
        Intrinsics.checkNotNullParameter(category, "category");
        this.pulseEventCategory = category;
    }

    public final VVpVRy uGNMI(List list) {
        return new VVpVRy(false, this.isRenderedFromProfileCache, list, null, new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.VI3TfJlk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PassbookAccountsViewModel.zqwV0(this.njNibPNp, (Instrument) obj, ((Integer) obj2).intValue());
            }
        }, new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.Gyx10a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PassbookAccountsViewModel.jcL6PiUV(this.njNibPNp, (Instrument) obj);
            }
        }, new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.NUIvmoc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PassbookAccountsViewModel.ahxwvx7(this.njNibPNp, ((Boolean) obj).booleanValue());
            }
        }, new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.O5Z56VT6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PassbookAccountsViewModel.mnnFu(this.njNibPNp, ((Boolean) obj).booleanValue());
            }
        }, new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.AXWzg4r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PassbookAccountsViewModel.o8XBpFs(this.njNibPNp);
            }
        }, 8, null);
    }

    /* JADX INFO: renamed from: vtWRdB6, reason: from getter */
    public final androidx.lifecycle.AfGFIA get_animateSound() {
        return this._animateSound;
    }

    public final void xaBTL6e(Instrument instrument) {
        Meta meta;
        String accRefId = (instrument == null || (meta = instrument.getMeta()) == null) ? null : meta.getAccRefId();
        if (accRefId == null || StringsKt.isBlank(accRefId) || !this.autoFetchedAccRefIds.add(accRefId)) {
            return;
        }
        rjEcYLh(accRefId, net.one97.paytm.passbook.v2.home.ui.MY3jR.LNd998w.eszJ2B0a);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), null, null, new MY3jR(accRefId, null), 3, null);
    }

    public final void xh7Miikf(boolean z10) {
        this.isCheckBalanceInProgress = z10;
    }

    public final p658vi.W7Cnq5 xtQACAHT(List updatedInstruments) {
        net.one97.paytm.passbook.v2.home.ui.MY3jR mY3jRELbhX59K;
        Meta meta;
        Intrinsics.checkNotNullParameter(updatedInstruments, "updatedInstruments");
        Iterator it2 = updatedInstruments.iterator();
        double dDoubleValue = 0.0d;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            Integer numValueOf = null;
            if (!it2.hasNext()) {
                break;
            }
            p658vi.RFQ3AA8 rfq3aa8 = (p658vi.RFQ3AA8) it2.next();
            Instrument instrumentOsx7Pl0E = rfq3aa8.osx7Pl0E();
            if (instrumentOsx7Pl0E != null && (meta = instrumentOsx7Pl0E.getMeta()) != null) {
                numValueOf = Integer.valueOf(meta.getTotalBalFactor());
            }
            int value = PNhZ1c.TOTAL_BALANCE.getValue();
            if (numValueOf != null && numValueOf.intValue() == value) {
                Pair pairROicYIrx = rOicYIrx(rfq3aa8.eLbhX59K());
                int iIntValue = ((Number) pairROicYIrx.component1()).intValue();
                dDoubleValue += ((Number) pairROicYIrx.component2()).doubleValue();
                i11 += iIntValue;
                i12++;
                if (iIntValue > 0 && ((mY3jRELbhX59K = rfq3aa8.eLbhX59K()) == null || !SFMiYa.aXYSYCVY(mY3jRELbhX59K))) {
                    i10++;
                }
            } else {
                int value2 = PNhZ1c.TOTAL_COUNT.getValue();
                if (numValueOf != null && numValueOf.intValue() == value2) {
                    i12++;
                }
            }
        }
        if (i10 != 0 && i11 > 0) {
            return new p658vi.W7Cnq5(String.valueOf(dDoubleValue), i12, i11, true);
        }
        return null;
    }

    public final void yFlnvGrD(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        this.identifierCount = it2;
    }

    public final boolean ygu2r() {
        return GTMLoader.eszJ2B0a.l7N8t();
    }

    public final void ywA25jds() {
        if (lAA5v0F()) {
            nTsRtF9("home");
        }
    }

    public final Mg.U080F dQccS3(Mg.SFMiYa bannerPos) {
        return new Mg.U080F(13, new Mg.MY3jR(GTMLoader.eszJ2B0a.asrpyB(), bannerPos.getValue(), null, null, Integer.parseInt(COsHXoE.sHjNSLQoB)));
    }
}

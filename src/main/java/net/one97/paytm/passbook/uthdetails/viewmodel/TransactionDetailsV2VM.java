package net.one97.paytm.passbook.uthdetails.viewmodel;

import Hg.CtaMap;
import Hg.EntityDetails;
import Hg.Instrument;
import Hg.InstrumentCtasMap;
import Hg.LogoOrder;
import Hg.PassbookTransactionHistoryResponse;
import Jg.UthSearchFilterMetaDataModel;
import Kg.Message;
import Kg.PayeeDetails;
import Kg.PayerDetails;
import Kg.Timeline;
import Kg.TimelineDetail;
import Kg.TimelineResponse;
import Mj.UpiSinglePspBankAccount;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.CuakH3s9;
import com.google.gson.Gson;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.passbook.utility.PassbookAppUtils;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.VX4rr;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.base.VPBBaseViewModel;
import net.one97.paytm.passbook.caching.db.PassbookCacheDB;
import net.one97.paytm.passbook.ptl.utility.ppsevent.PPSUtility;
import net.one97.paytm.passbook.uthdetails.KPH7ZX6;
import net.one97.paytm.passbook.uthdetails.PxxW8Q1;
import net.one97.paytm.passbook.uthlisting.domain.usercase.JQAVH;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.JmXmcSi;
import net.one97.paytm.passbook.utility.NUIvmoc;
import net.one97.paytm.passbook.utility.RNKsLmd;
import net.one97.paytm.passbook.utility.SFMiYa;
import net.one97.paytm.passbook.utility.UvR31Td;
import net.one97.storefront.view.activity.SFSliderActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\bQ\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B?\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\t\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0014\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J1\u0010\u0018\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00132\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u0002H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\u00132\b\u0010&\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b'\u0010(J#\u0010-\u001a\u00020\u00132\b\u0010*\u001a\u0004\u0018\u00010)2\b\b\u0002\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b/\u0010!J!\u00102\u001a\u00020\u00132\b\u00100\u001a\u0004\u0018\u00010\u00112\u0006\u00101\u001a\u00020\u0011H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\u00132\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107J\u0019\u0010:\u001a\u00020\u00132\b\u00109\u001a\u0004\u0018\u000108H\u0002¢\u0006\u0004\b:\u0010;J\u001d\u0010>\u001a\u0010\u0012\f\u0012\n =*\u0004\u0018\u00010\u00020\u00020<H\u0016¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020\u0013¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\u0013¢\u0006\u0004\bB\u0010AJE\u0010J\u001a\u00020\u00132\b\u0010C\u001a\u0004\u0018\u00010\u00112\b\u0010D\u001a\u0004\u0018\u00010\u00112\b\u0010F\u001a\u0004\u0018\u00010E2\b\u0010G\u001a\u0004\u0018\u00010\u00112\u0006\u0010H\u001a\u00020\u00112\u0006\u0010I\u001a\u00020+¢\u0006\u0004\bJ\u0010KJ \u0010M\u001a\u00020\u00112\u0006\u0010L\u001a\u00020\u00112\u0006\u0010H\u001a\u00020\u0011H\u0087@¢\u0006\u0004\bM\u0010NJ=\u0010P\u001a\u00020\u00132\b\u0010C\u001a\u0004\u0018\u00010\u00112\b\u0010D\u001a\u0004\u0018\u00010\u00112\b\u0010G\u001a\u0004\u0018\u00010\u00112\u0006\u0010H\u001a\u00020\u00112\b\b\u0002\u0010O\u001a\u00020+¢\u0006\u0004\bP\u0010QJ\u0015\u0010R\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\bR\u0010!J\u0017\u0010T\u001a\u00020\u00132\b\u0010S\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bT\u0010UJ!\u0010W\u001a\u00020\u00132\b\u0010S\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010V\u001a\u00020+¢\u0006\u0004\bW\u0010XJ\r\u0010Y\u001a\u00020\u0013¢\u0006\u0004\bY\u0010AJo\u0010a\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00110^j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0011`_2*\u0010]\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\\\u0012\u0004\u0012\u00020\u00110[0Z\"\u000e\u0012\u0004\u0012\u00020\\\u0012\u0004\u0012\u00020\u00110[2 \b\u0002\u0010`\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010^j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u0001`_¢\u0006\u0004\ba\u0010bJQ\u0010c\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010^j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u0001`_2*\u0010]\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\\\u0012\u0004\u0012\u00020\u00110[0Z\"\u000e\u0012\u0004\u0012\u00020\\\u0012\u0004\u0012\u00020\u00110[¢\u0006\u0004\bc\u0010dJ\u0017\u0010g\u001a\u00020\u00132\b\u0010f\u001a\u0004\u0018\u00010e¢\u0006\u0004\bg\u0010hJ\u0015\u0010k\u001a\u00020\u00132\u0006\u0010j\u001a\u00020i¢\u0006\u0004\bk\u0010lJ\r\u0010m\u001a\u00020E¢\u0006\u0004\bm\u0010nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010tR$\u0010~\u001a\u0004\u0018\u00010w8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R*\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R+\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0080\u0001\u001a\u0006\b\u0087\u0001\u0010\u0082\u0001\"\u0006\b\u0088\u0001\u0010\u0084\u0001R+\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008a\u0001\u0010\u0080\u0001\u001a\u0006\b\u008b\u0001\u0010\u0082\u0001\"\u0006\b\u008c\u0001\u0010\u0084\u0001R+\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010\u0080\u0001\u001a\u0006\b\u008f\u0001\u0010\u0082\u0001\"\u0006\b\u0090\u0001\u0010\u0084\u0001R+\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0092\u0001\u0010\u0080\u0001\u001a\u0006\b\u0093\u0001\u0010\u0082\u0001\"\u0006\b\u0094\u0001\u0010\u0084\u0001R+\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0096\u0001\u0010\u0080\u0001\u001a\u0006\b\u0097\u0001\u0010\u0082\u0001\"\u0006\b\u0098\u0001\u0010\u0084\u0001R+\u0010 \u0001\u001a\u0004\u0018\u00010E8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R)\u0010¤\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¡\u0001\u0010\u0080\u0001\u001a\u0006\b¢\u0001\u0010\u0082\u0001\"\u0006\b£\u0001\u0010\u0084\u0001R)\u0010«\u0001\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0006\b©\u0001\u0010ª\u0001R)\u0010¯\u0001\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¬\u0001\u0010¦\u0001\u001a\u0006\b\u00ad\u0001\u0010¨\u0001\"\u0006\b®\u0001\u0010ª\u0001R+\u0010³\u0001\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b°\u0001\u0010\u0080\u0001\u001a\u0006\b±\u0001\u0010\u0082\u0001\"\u0006\b²\u0001\u0010\u0084\u0001R+\u0010·\u0001\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b´\u0001\u0010\u0080\u0001\u001a\u0006\bµ\u0001\u0010\u0082\u0001\"\u0006\b¶\u0001\u0010\u0084\u0001R)\u0010¾\u0001\u001a\u00020\\8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001\"\u0006\b¼\u0001\u0010½\u0001R(\u0010Ä\u0001\u001a\u00020E8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¿\u0001\u0010À\u0001\u001a\u0005\bÁ\u0001\u0010n\"\u0006\bÂ\u0001\u0010Ã\u0001R)\u0010È\u0001\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÅ\u0001\u0010¦\u0001\u001a\u0006\bÆ\u0001\u0010¨\u0001\"\u0006\bÇ\u0001\u0010ª\u0001R*\u0010Ð\u0001\u001a\u00030É\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÊ\u0001\u0010Ë\u0001\u001a\u0006\bÌ\u0001\u0010Í\u0001\"\u0006\bÎ\u0001\u0010Ï\u0001R)\u0010Ô\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÑ\u0001\u0010\u0080\u0001\u001a\u0006\bÒ\u0001\u0010\u0082\u0001\"\u0006\bÓ\u0001\u0010\u0084\u0001R!\u0010Ú\u0001\u001a\u00030Õ\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÖ\u0001\u0010×\u0001\u001a\u0006\bØ\u0001\u0010Ù\u0001R,\u0010â\u0001\u001a\u0005\u0018\u00010Û\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÜ\u0001\u0010Ý\u0001\u001a\u0006\bÞ\u0001\u0010ß\u0001\"\u0006\bà\u0001\u0010á\u0001R'\u0010å\u0001\u001a\u0010\u0012\f\u0012\n =*\u0004\u0018\u00010\u00020\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0001\u0010ä\u0001R*\u0010ë\u0001\u001a\u0004\u0018\u00010i8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bæ\u0001\u0010ç\u0001\u001a\u0006\bè\u0001\u0010é\u0001\"\u0005\bê\u0001\u0010lR*\u0010ñ\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bì\u0001\u0010í\u0001\u001a\u0006\bî\u0001\u0010ï\u0001\"\u0005\bð\u0001\u0010U¨\u0006ò\u0001"}, d2 = {"Lnet/one97/paytm/passbook/uthdetails/viewmodel/TransactionDetailsV2VM;", "Lnet/one97/paytm/passbook/base/VPBBaseViewModel;", "Lnet/one97/paytm/passbook/uthdetails/KPH7ZX6;", "Lnet/one97/paytm/passbook/uthlisting/domain/usercase/JQAVH;", "fetchUTHMetadataUseCase", "Lnet/one97/paytm/passbook/uthdetails/PxxW8Q1;", "repository", "Lkotlinx/coroutines/UjGBKKw;", "dispatcherIo", "dispatcherMain", "dispatcherDefault", "Landroid/app/Application;", "application", "<init>", "(Lnet/one97/paytm/passbook/uthlisting/domain/usercase/JQAVH;Lnet/one97/paytm/passbook/uthdetails/PxxW8Q1;Lkotlinx/coroutines/UjGBKKw;Lkotlinx/coroutines/UjGBKKw;Lkotlinx/coroutines/UjGBKKw;Landroid/app/Application;)V", "LHg/AXWzg4r;", "data", "", "errorMsg", "", "rOicYIrx", "(LHg/AXWzg4r;Ljava/lang/String;)V", "Lcom/paytm/network/model/NetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "mpAwBV", "(LHg/AXWzg4r;Ljava/lang/String;Lcom/paytm/network/model/NetworkCustomError;)V", "Lth/AAnYcst;", "response", "mtvoSHYx", "(Lth/AAnYcst;)V", "LHg/JQAVH;", "instrument", "aaT6EaG", "(LHg/JQAVH;)V", "state", "lfkSI", "(Lnet/one97/paytm/passbook/uthdetails/KPH7ZX6;)V", "LHg/VI3TfJlk;", "logoOrder", "cS1hSU", "(LHg/VI3TfJlk;)V", "", "url", "", "isAspectRatioMatched", "nuVNgEgU", "(Ljava/lang/Object;Z)V", "hOufK", "mobileNumber", "defaultValue", "o8XBpFs", "(Ljava/lang/String;Ljava/lang/String;)V", "LHg/LNd998w;", SDKConstants.CTA_ID_CHECK_BALANCE, "pYrsb", "(LHg/LNd998w;)V", "LKg/GU39Hcg;", "timelineResponse", "xtQACAHT", "(LKg/GU39Hcg;)V", "Lio/reactivex/rxjava3/subjects/MY3jR;", "kotlin.jvm.PlatformType", "hdY4U1I", "()Lio/reactivex/rxjava3/subjects/MY3jR;", "fxjjp3L", "()V", "j7Fl83", "txnId", "source", "", "extraTxnDate", SDKConstants.KEY_SSO_TOKEN, "customerID", "isDarkModeEnabled", "rFPiQv6", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Z)V", "safeSSOToken", "t6NhO2", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showRetry", "vtWRdB6", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "lJEvO", "passbookTransactionHistoryResponse", "lLajV96G", "(LHg/AXWzg4r;)V", "onlyTimeline", "xaBTL6e", "(LHg/AXWzg4r;Z)V", "aJzbOa5L", "", "Lkotlin/Pair;", "", "label", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "kHUok5hr", "([Lkotlin/Pair;Ljava/util/ArrayList;)Ljava/util/ArrayList;", "mO2eijT", "([Lkotlin/Pair;)Ljava/util/ArrayList;", "Landroid/os/Bundle;", "arguments", "dQccS3", "(Landroid/os/Bundle;)V", "LMj/AXWzg4r;", "upiSinglePspBankAccount", "m9CVKvQy", "(LMj/AXWzg4r;)V", "mbqfW", "()J", "njNibPNp", "Lnet/one97/paytm/passbook/uthlisting/domain/usercase/JQAVH;", "vo5p9AUA", "Lnet/one97/paytm/passbook/uthdetails/PxxW8Q1;", "gmzPK", "Lkotlinx/coroutines/UjGBKKw;", "zYD7SXW6", "xINpNt2d", "Lnet/one97/paytm/passbook/caching/db/uthDetailsFeedback/GU39Hcg;", "fdmP9GD", "Lnet/one97/paytm/passbook/caching/db/uthDetailsFeedback/GU39Hcg;", "m8rcW6", "()Lnet/one97/paytm/passbook/caching/db/uthDetailsFeedback/GU39Hcg;", "setFeedbackUthCacheRules", "(Lnet/one97/paytm/passbook/caching/db/uthDetailsFeedback/GU39Hcg;)V", "feedbackUthCacheRules", "vskcqLTQ", "Ljava/lang/String;", "kwniG", "()Ljava/lang/String;", "wbdsoq", "(Ljava/lang/String;)V", "mStreamSource", "pz7TsV", "nTsRtF9", "yFlnvGrD", "mExtraTransID", "dNE3s", "getMExtraAccNo", "xh7Miikf", "mExtraAccNo", "i2VlO", "getMExtraAccType", "jG8vLKI", "mExtraAccType", "zigsCJW", "getMExtraTxnDateEpoch", "roOlr", "mExtraTxnDateEpoch", "ca3iT", "getTxnDateTimeEpoch", "kD6QDVn", "txnDateTimeEpoch", "bBHqyf", "Ljava/lang/Long;", "getTxnDate", "()Ljava/lang/Long;", "hLnhOuCL", "(Ljava/lang/Long;)V", "txnDate", "xnFvJEz", "gUh8W", "setMOpenSource", "mOpenSource", "cOkM2", "Z", "kYt7w", "()Z", "setMOpenTag", "(Z)V", "mOpenTag", "sRtu3PUY", "rJZoEBN", "setMOpenInBottomSheet", "mOpenInBottomSheet", "ytgMq", "getMMerchantType", "e6rmnLZn", "mMerchantType", "lw3QOa", "eGN7m5", "nMgzJAb", "mStatus", "qLTwSRg", "I", "eeGvX4e", "()I", "rjEcYLh", "(I)V", "mTagCount", "kEFka3", "J", "uGNMI", "setMTxnDateLabel", "(J)V", "mTxnDateLabel", "nhkrxQ", "rGuJugJ", "setCacheEnabled", SFSliderActivity.CACHE_ENABLED, "Lnet/one97/paytm/passbook/ptl/utility/ppsevent/AAnYcst;", "gzG2nSGx", "Lnet/one97/paytm/passbook/ptl/utility/ppsevent/AAnYcst;", "ywA25jds", "()Lnet/one97/paytm/passbook/ptl/utility/ppsevent/AAnYcst;", "setTxnPpsEvent", "(Lnet/one97/paytm/passbook/ptl/utility/ppsevent/AAnYcst;)V", "isTxnPpsEvent", "aunfN", "zqwV0", "setPassbookType", "passbookType", "Landroid/content/Context;", "lxTJQA", "Lkotlin/Lazy;", "ygu2r", "()Landroid/content/Context;", "viewModelContext", "LJg/Bv3FS;", "c7YX1WU9", "LJg/Bv3FS;", "jcL6PiUV", "()LJg/Bv3FS;", "setSearchFilterMetaDataModel", "(LJg/Bv3FS;)V", "searchFilterMetaDataModel", "unpHX", "Lio/reactivex/rxjava3/subjects/MY3jR;", "stateBehaviorSubject", "jac3rpKK", "LMj/AXWzg4r;", "ahxwvx7", "()LMj/AXWzg4r;", "pOWyalWZ", "selectedVpaSource", "egwiL", "LHg/AXWzg4r;", "mnnFu", "()LHg/AXWzg4r;", "cSLNcU", "transactionHistoryResponse", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TransactionDetailsV2VM extends VPBBaseViewModel<KPH7ZX6> {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public String passbookType;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public Long txnDate;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public UthSearchFilterMetaDataModel searchFilterMetaDataModel;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public boolean mOpenTag;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public String txnDateTimeEpoch;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public String mExtraAccNo;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public PassbookTransactionHistoryResponse transactionHistoryResponse;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public net.one97.paytm.passbook.caching.db.uthDetailsFeedback.GU39Hcg feedbackUthCacheRules;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final UjGBKKw dispatcherIo;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public net.one97.paytm.passbook.ptl.utility.ppsevent.AAnYcst isTxnPpsEvent;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public String mExtraAccType;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public UpiSinglePspBankAccount selectedVpaSource;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public long mTxnDateLabel;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public String mStatus;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public final Lazy viewModelContext;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public boolean cacheEnabled;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final JQAVH fetchUTHMetadataUseCase;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String mExtraTransID;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public int mTagCount;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public boolean mOpenInBottomSheet;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public p269io.reactivex.rxjava3.subjects.MY3jR stateBehaviorSubject;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final PxxW8Q1 repository;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String mStreamSource;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final UjGBKKw dispatcherDefault;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public String mOpenSource;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public String mMerchantType;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final UjGBKKw dispatcherMain;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public String mExtraTxnDateEpoch;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TransactionDetailsV2VM.this.t6NhO2(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ String $customerID;
        final /* synthetic */ Long $extraTxnDate;
        final /* synthetic */ boolean $isDarkModeEnabled;
        final /* synthetic */ String $safeSSOToken;
        final /* synthetic */ String $source;
        final /* synthetic */ String $txnId;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ p597th.AAnYcst $result;
            int label;
            final /* synthetic */ TransactionDetailsV2VM this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(TransactionDetailsV2VM transactionDetailsV2VM, p597th.AAnYcst aAnYcst, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = transactionDetailsV2VM;
                this.$result = aAnYcst;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$result, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.mtvoSHYx(this.$result);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(String str, String str2, Long l10, String str3, String str4, boolean z10, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$txnId = str;
            this.$source = str2;
            this.$extraTxnDate = l10;
            this.$safeSSOToken = str3;
            this.$customerID = str4;
            this.$isDarkModeEnabled = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TransactionDetailsV2VM.this.new GU39Hcg(this.$txnId, this.$source, this.$extraTxnDate, this.$safeSSOToken, this.$customerID, this.$isDarkModeEnabled, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x00ba, code lost:
        
            if (kotlinx.coroutines.HicDZW.dUI84(r1, r2, r16) == r10) goto L21;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                r16 = this;
                r9 = r16
                java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r9.label
                r11 = 3
                r1 = 2
                r2 = 1
                r12 = 0
                if (r0 == 0) goto L4b
                if (r0 == r2) goto L28
                if (r0 == r1) goto L21
                if (r0 != r11) goto L19
                kotlin.ResultKt.throwOnFailure(r17)
                goto Lbd
            L19:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L21:
                kotlin.ResultKt.throwOnFailure(r17)
                r0 = r17
                goto La5
            L28:
                java.lang.Object r0 = r9.L$5
                java.lang.String r0 = (java.lang.String) r0
                java.lang.Object r2 = r9.L$4
                java.lang.String r2 = (java.lang.String) r2
                java.lang.Object r3 = r9.L$3
                java.lang.Long r3 = (java.lang.Long) r3
                java.lang.Object r4 = r9.L$2
                java.lang.String r4 = (java.lang.String) r4
                java.lang.Object r5 = r9.L$1
                java.lang.String r5 = (java.lang.String) r5
                java.lang.Object r6 = r9.L$0
                net.one97.paytm.passbook.uthdetails.PxxW8Q1 r6 = (net.one97.paytm.passbook.uthdetails.PxxW8Q1) r6
                kotlin.ResultKt.throwOnFailure(r17)
                r7 = r6
                r6 = r5
                r5 = r0
                r0 = r4
                r4 = r2
                r2 = r17
                goto L84
            L4b:
                kotlin.ResultKt.throwOnFailure(r17)
                net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM r0 = net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM.this
                net.one97.paytm.passbook.uthdetails.PxxW8Q1 r6 = net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM.i8UtiT(r0)
                java.lang.String r5 = r9.$txnId
                java.lang.String r4 = r9.$source
                java.lang.Long r3 = r9.$extraTxnDate
                java.lang.String r0 = r9.$safeSSOToken
                net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM r7 = net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM.this
                java.lang.String r7 = r7.getMOpenSource()
                net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM r8 = net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM.this
                java.lang.String r13 = r9.$safeSSOToken
                java.lang.String r14 = r9.$customerID
                r9.L$0 = r6
                r9.L$1 = r5
                r9.L$2 = r4
                r9.L$3 = r3
                r9.L$4 = r0
                r9.L$5 = r7
                r9.label = r2
                java.lang.Object r2 = r8.t6NhO2(r13, r14, r9)
                if (r2 != r10) goto L7d
                goto Lbc
            L7d:
                r15 = r4
                r4 = r0
                r0 = r15
                r15 = r6
                r6 = r5
                r5 = r7
                r7 = r15
            L84:
                java.lang.String r2 = (java.lang.String) r2
                r8 = r6
                r6 = r2
                r2 = r0
                r0 = r7
                java.lang.String r7 = r9.$customerID
                r13 = r8
                boolean r8 = r9.$isDarkModeEnabled
                r9.L$0 = r12
                r9.L$1 = r12
                r9.L$2 = r12
                r9.L$3 = r12
                r9.L$4 = r12
                r9.L$5 = r12
                r9.label = r1
                r1 = r13
                java.lang.Object r0 = r0.zDWsfFRp(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                if (r0 != r10) goto La5
                goto Lbc
            La5:
                th.AAnYcst r0 = (p597th.AAnYcst) r0
                net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM r1 = net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM.this
                kotlinx.coroutines.UjGBKKw r1 = net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM.n40GqHTQ(r1)
                net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM$GU39Hcg$MY3jR r2 = new net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM$GU39Hcg$MY3jR
                net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM r3 = net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM.this
                r2.<init>(r3, r0, r12)
                r9.label = r11
                java.lang.Object r0 = kotlinx.coroutines.HicDZW.dUI84(r1, r2, r9)
                if (r0 != r10) goto Lbd
            Lbc:
                return r10
            Lbd:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM.GU39Hcg.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ KPH7ZX6 $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(KPH7ZX6 kph7zx6, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$state = kph7zx6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TransactionDetailsV2VM.this.new HicDZW(this.$state, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            TransactionDetailsV2VM.this.stateBehaviorSubject.onNext(this.$state);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ String $customerID;
        final /* synthetic */ boolean $showRetry;
        final /* synthetic */ String $source;
        final /* synthetic */ String $ssoToken;
        final /* synthetic */ String $txnId;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ p597th.AAnYcst $result;
            final /* synthetic */ boolean $showRetry;
            int label;
            final /* synthetic */ TransactionDetailsV2VM this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(TransactionDetailsV2VM transactionDetailsV2VM, p597th.AAnYcst aAnYcst, boolean z10, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = transactionDetailsV2VM;
                this.$result = aAnYcst;
                this.$showRetry = z10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$result, this.$showRetry, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.stateBehaviorSubject.onNext(new KPH7ZX6.VI3TfJlk(this.$result, this.$showRetry));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String str, String str2, String str3, String str4, boolean z10, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$txnId = str;
            this.$source = str2;
            this.$ssoToken = str3;
            this.$customerID = str4;
            this.$showRetry = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TransactionDetailsV2VM.this.new LNd998w(this.$txnId, this.$source, this.$ssoToken, this.$customerID, this.$showRetry, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0053, code lost:
        
            if (kotlinx.coroutines.HicDZW.dUI84(r1, r3, r10) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.throwOnFailure(r11)
                r9 = r10
                goto L56
            L13:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L1b:
                kotlin.ResultKt.throwOnFailure(r11)
                r9 = r10
                goto L3b
            L20:
                kotlin.ResultKt.throwOnFailure(r11)
                net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM r11 = net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM.this
                net.one97.paytm.passbook.uthdetails.PxxW8Q1 r4 = net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM.i8UtiT(r11)
                java.lang.String r5 = r10.$txnId
                java.lang.String r6 = r10.$source
                java.lang.String r7 = r10.$ssoToken
                java.lang.String r8 = r10.$customerID
                r10.label = r3
                r9 = r10
                java.lang.Object r11 = r4.eLbhX59K(r5, r6, r7, r8, r9)
                if (r11 != r0) goto L3b
                goto L55
            L3b:
                th.AAnYcst r11 = (p597th.AAnYcst) r11
                net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM r1 = net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM.this
                kotlinx.coroutines.UjGBKKw r1 = net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM.n40GqHTQ(r1)
                net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM$LNd998w$MY3jR r3 = new net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM$LNd998w$MY3jR
                net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM r4 = net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM.this
                boolean r5 = r9.$showRetry
                r6 = 0
                r3.<init>(r4, r11, r5, r6)
                r9.label = r2
                java.lang.Object r11 = kotlinx.coroutines.HicDZW.dUI84(r1, r3, r10)
                if (r11 != r0) goto L56
            L55:
                return r0
            L56:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM.LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ Instrument $instrument;
        int label;
        final /* synthetic */ TransactionDetailsV2VM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Instrument jqavh, TransactionDetailsV2VM transactionDetailsV2VM, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$instrument = jqavh;
            this.this$0 = transactionDetailsV2VM;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new N1vNRFSd(this.$instrument, this.this$0, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x003d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ArrayList<LogoOrder> logoOrder;
            List mutableList;
            ArrayList<LogoOrder> logoOrder2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (RNKsLmd.eszJ2B0a.elpzZmY(this.$instrument.getCountryCode())) {
                    EntityDetails entityDetails = this.$instrument.getEntityDetails();
                    if (entityDetails == null || (logoOrder2 = entityDetails.getLogoOrder()) == null) {
                        mutableList = null;
                    } else {
                        mutableList = CollectionsKt.toMutableList((Collection) logoOrder2);
                    }
                } else {
                    EntityDetails entityDetails2 = this.$instrument.getEntityDetails();
                    if (entityDetails2 == null || (logoOrder = entityDetails2.getLogoOrder()) == null) {
                        mutableList = null;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : logoOrder) {
                            LogoOrder logoOrder3 = (LogoOrder) obj2;
                            if (!Intrinsics.areEqual(logoOrder3.getType(), PassbookAppUtils.TYPE_PHONENUMBER) && !Intrinsics.areEqual(logoOrder3.getType(), PassbookAppUtils.TYPE_CONTACT_INITIALS)) {
                                arrayList.add(obj2);
                            }
                        }
                        mutableList = CollectionsKt.toMutableList((Collection) arrayList);
                    }
                }
                JmXmcSi jmXmcSi = JmXmcSi.eszJ2B0a;
                Instrument jqavh = this.$instrument;
                String logoUrl = jqavh != null ? jqavh.getLogoUrl() : null;
                this.label = 1;
                obj = jmXmcSi.zDWsfFRp(mutableList, logoUrl, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.cS1hSU((LogoOrder) obj);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $onlyTimeline;
        final /* synthetic */ PassbookTransactionHistoryResponse $passbookTransactionHistoryResponse;
        int I$0;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        final /* synthetic */ TransactionDetailsV2VM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(PassbookTransactionHistoryResponse aXWzg4r, boolean z10, TransactionDetailsV2VM transactionDetailsV2VM, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$passbookTransactionHistoryResponse = aXWzg4r;
            this.$onlyTimeline = z10;
            this.this$0 = transactionDetailsV2VM;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$passbookTransactionHistoryResponse, this.$onlyTimeline, this.this$0, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:43:0x00b9  */
        /* JADX WARN: Code duplicated, block: B:45:0x00bf  */
        /* JADX WARN: Code duplicated, block: B:46:0x00cc  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Timeline timeline;
            boolean z10;
            TransactionDetailsV2VM transactionDetailsV2VM;
            int i10;
            Timeline xbU7b;
            int i11;
            List<TimelineDetail> timeline2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i12 = this.label;
            if (i12 == 0) {
                ResultKt.throwOnFailure(obj);
                PassbookTransactionHistoryResponse aXWzg4r = this.$passbookTransactionHistoryResponse;
                if (aXWzg4r == null || (timeline = aXWzg4r.getTimeline()) == null) {
                    this.this$0.stateBehaviorSubject.onNext(KPH7ZX6.AAnYcst.eszJ2B0a);
                } else {
                    z10 = this.$onlyTimeline;
                    transactionDetailsV2VM = this.this$0;
                    TimelineResponse timelineResponse = timeline.getTimelineResponse();
                    List<TimelineDetail> timeline3 = timelineResponse != null ? timelineResponse.getTimeline() : null;
                    i10 = (timeline3 == null || timeline3.isEmpty() || timeline.isAvailable() == null || !timeline.isAvailable().booleanValue()) ? 0 : 1;
                    if (i10 != 0 && z10) {
                        transactionDetailsV2VM.stateBehaviorSubject.onNext(new KPH7ZX6.SFMiYa(timeline));
                        this.L$0 = transactionDetailsV2VM;
                        this.L$1 = timeline;
                        this.Z$0 = z10;
                        this.I$0 = i10;
                        this.label = 1;
                        if (VX4rr.aXYSYCVY(20L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        xbU7b = timeline;
                        i11 = i10;
                    } else if (i10 == 0 && timeline.getTimelineResponse() != null && (timeline2 = timeline.getTimelineResponse().getTimeline()) != null && !timeline2.isEmpty()) {
                        transactionDetailsV2VM.xtQACAHT(timeline.getTimelineResponse());
                        transactionDetailsV2VM.stateBehaviorSubject.onNext(new KPH7ZX6.VVpVRy(timeline.getTimelineResponse(), z10));
                    } else if (timeline.getApiInputParams() != null) {
                        transactionDetailsV2VM.stateBehaviorSubject.onNext(new KPH7ZX6.U080F(timeline));
                    } else {
                        transactionDetailsV2VM.stateBehaviorSubject.onNext(KPH7ZX6.AAnYcst.eszJ2B0a);
                    }
                }
                return Unit.INSTANCE;
            }
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i11 = this.I$0;
            z10 = this.Z$0;
            xbU7b = (Timeline) this.L$1;
            transactionDetailsV2VM = (TransactionDetailsV2VM) this.L$0;
            ResultKt.throwOnFailure(obj);
            i10 = i11;
            timeline = xbU7b;
            if (i10 == 0) {
                if (timeline.getApiInputParams() != null) {
                    transactionDetailsV2VM.stateBehaviorSubject.onNext(new KPH7ZX6.U080F(timeline));
                } else {
                    transactionDetailsV2VM.stateBehaviorSubject.onNext(KPH7ZX6.AAnYcst.eszJ2B0a);
                }
            } else if (timeline.getApiInputParams() != null) {
                transactionDetailsV2VM.stateBehaviorSubject.onNext(new KPH7ZX6.U080F(timeline));
            } else {
                transactionDetailsV2VM.stateBehaviorSubject.onNext(KPH7ZX6.AAnYcst.eszJ2B0a);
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
        final /* synthetic */ String $defaultValue;
        final /* synthetic */ String $mobileNumber;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ TransactionDetailsV2VM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(String str, TransactionDetailsV2VM transactionDetailsV2VM, String str2, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$mobileNumber = str;
            this.this$0 = transactionDetailsV2VM;
            this.$defaultValue = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            W7Cnq5 w7Cnq5 = new W7Cnq5(this.$mobileNumber, this.this$0, this.$defaultValue, continuation);
            w7Cnq5.L$0 = obj;
            return w7Cnq5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            p269io.reactivex.rxjava3.subjects.MY3jR mY3jR;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
                String str = this.$mobileNumber;
                if (str != null) {
                    TransactionDetailsV2VM transactionDetailsV2VM = this.this$0;
                    String str2 = this.$defaultValue;
                    p269io.reactivex.rxjava3.subjects.MY3jR mY3jR2 = transactionDetailsV2VM.stateBehaviorSubject;
                    RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
                    this.L$0 = qLaNltKD;
                    this.L$1 = mY3jR2;
                    this.label = 1;
                    obj = rNKsLmd.kOOHmYh(str, str2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mY3jR = mY3jR2;
                } else {
                    this.this$0.stateBehaviorSubject.onNext(new KPH7ZX6.W7Cnq5(this.$defaultValue));
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mY3jR = (p269io.reactivex.rxjava3.subjects.MY3jR) this.L$1;
            ResultKt.throwOnFailure(obj);
            mY3jR.onNext(new KPH7ZX6.W7Cnq5((String) obj));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ Instrument $instrument;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ TransactionDetailsV2VM this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;

            public MY3jR(Continuation<? super MY3jR> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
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
                RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
                this.label = 1;
                Object objOFBLnx7 = rNKsLmd.oFBLnx7(this);
                return objOFBLnx7 == coroutine_suspended ? coroutine_suspended : objOFBLnx7;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Instrument jqavh, TransactionDetailsV2VM transactionDetailsV2VM, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$instrument = jqavh;
            this.this$0 = transactionDetailsV2VM;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            XbU7b xbU7b = new XbU7b(this.$instrument, this.this$0, continuation);
            xbU7b.L$0 = obj;
            return xbU7b;
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0094  */
        /* JADX WARN: Code duplicated, block: B:31:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:33:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:35:0x00b0  */
        /* JADX WARN: Code duplicated, block: B:38:0x00b7  */
        /* JADX WARN: Code duplicated, block: B:43:0x00e8 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:46:0x00ed  */
        /* JADX WARN: Code duplicated, block: B:50:0x0102  */
        /* JADX WARN: Code duplicated, block: B:51:0x0110  */
        /* JADX WARN: Code duplicated, block: B:54:0x0117  */
        /* JADX WARN: Code duplicated, block: B:57:0x0129  */
        /* JADX WARN: Code duplicated, block: B:59:0x013b  */
        /* JADX WARN: Code duplicated, block: B:63:0x0146  */
        /* JADX WARN: Code duplicated, block: B:64:0x0148  */
        /* JADX WARN: Code duplicated, block: B:68:0x0163  */
        /* JADX WARN: Code duplicated, block: B:71:0x016a  */
        /* JADX WARN: Code duplicated, block: B:80:0x013e A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x009e -> B:72:0x0180). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00b3 -> B:72:0x0180). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00bd -> B:72:0x0180). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00e6 -> B:44:0x00e9). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0114 -> B:72:0x0180). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x0167 -> B:72:0x0180). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x016a -> B:72:0x0180). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:57:0x0129
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 418
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM.XbU7b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransactionDetailsV2VM(JQAVH fetchUTHMetadataUseCase, PxxW8Q1 repository, UjGBKKw dispatcherIo, UjGBKKw dispatcherMain, UjGBKKw dispatcherDefault, Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(fetchUTHMetadataUseCase, "fetchUTHMetadataUseCase");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(dispatcherIo, "dispatcherIo");
        Intrinsics.checkNotNullParameter(dispatcherMain, "dispatcherMain");
        Intrinsics.checkNotNullParameter(dispatcherDefault, "dispatcherDefault");
        Intrinsics.checkNotNullParameter(application, "application");
        this.fetchUTHMetadataUseCase = fetchUTHMetadataUseCase;
        this.repository = repository;
        this.dispatcherIo = dispatcherIo;
        this.dispatcherMain = dispatcherMain;
        this.dispatcherDefault = dispatcherDefault;
        this.mOpenSource = "";
        this.isTxnPpsEvent = net.one97.paytm.passbook.ptl.utility.ppsevent.AAnYcst.C1751AAnYcst.eszJ2B0a;
        this.passbookType = "";
        this.viewModelContext = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.uthdetails.viewmodel.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TransactionDetailsV2VM.sjlceay(this.njNibPNp);
            }
        });
        p269io.reactivex.rxjava3.subjects.MY3jR mY3jRSMxPLer = p269io.reactivex.rxjava3.subjects.MY3jR.sMxPLer();
        Intrinsics.checkNotNullExpressionValue(mY3jRSMxPLer, "create(...)");
        this.stateBehaviorSubject = mY3jRSMxPLer;
    }

    public static final Unit bbHLTg0(UthSearchFilterMetaDataModel it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void lAA5v0F(TransactionDetailsV2VM transactionDetailsV2VM, PassbookTransactionHistoryResponse aXWzg4r, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        transactionDetailsV2VM.xaBTL6e(aXWzg4r, z10);
    }

    public static final Unit lRish(TransactionDetailsV2VM transactionDetailsV2VM, List secondInstrument) {
        InstrumentCtasMap ctasMap;
        CtaMap checkBalance;
        Intrinsics.checkNotNullParameter(secondInstrument, "secondInstrument");
        int i10 = 0;
        for (Object obj : secondInstrument) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Instrument jqavh = (Instrument) obj;
            if (!transactionDetailsV2VM.mOpenInBottomSheet && (ctasMap = jqavh.getCtasMap()) != null && (checkBalance = ctasMap.getCheckBalance()) != null) {
                transactionDetailsV2VM.pYrsb(checkBalance);
            }
            i10 = i11;
        }
        return Unit.INSTANCE;
    }

    public static final Context sjlceay(TransactionDetailsV2VM transactionDetailsV2VM) {
        return transactionDetailsV2VM.getApplication().getApplicationContext();
    }

    public static /* synthetic */ void ytuWpJ(TransactionDetailsV2VM transactionDetailsV2VM, PassbookTransactionHistoryResponse aXWzg4r, String str, NetworkCustomError networkCustomError, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            networkCustomError = null;
        }
        transactionDetailsV2VM.mpAwBV(aXWzg4r, str, networkCustomError);
    }

    public static /* synthetic */ ArrayList zY0gbzI(TransactionDetailsV2VM transactionDetailsV2VM, Pair[] pairArr, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            arrayList = null;
        }
        return transactionDetailsV2VM.kHUok5hr(pairArr, arrayList);
    }

    public static final Unit znIff() {
        return Unit.INSTANCE;
    }

    public final void aJzbOa5L() {
        UpiSinglePspBankAccount upiSinglePspBankAccount = this.selectedVpaSource;
        if (upiSinglePspBankAccount != null) {
            p269io.reactivex.rxjava3.subjects.MY3jR mY3jR = this.stateBehaviorSubject;
            String ifsc = upiSinglePspBankAccount.getIfsc();
            String maskedAccountNumber = upiSinglePspBankAccount.getMaskedAccountNumber();
            mY3jR.onNext(new KPH7ZX6.MY3jR(ifsc, maskedAccountNumber != null ? StringsKt.takeLast(maskedAccountNumber, 4) : null));
        }
    }

    public final void aaT6EaG(Instrument instrument) {
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new N1vNRFSd(instrument, this, null), 3, null);
    }

    /* JADX INFO: renamed from: ahxwvx7, reason: from getter */
    public final UpiSinglePspBankAccount getSelectedVpaSource() {
        return this.selectedVpaSource;
    }

    public final void cS1hSU(LogoOrder logoOrder) {
        if (logoOrder == null) {
            lfkSI(KPH7ZX6.LNd998w.eszJ2B0a);
            return;
        }
        Object objValueOf = null;
        if (StringsKt.equals$default(logoOrder.getType(), "STRING", false, 2, null) || StringsKt.equals$default(logoOrder.getType(), PassbookAppUtils.TYPE_CONTACT_INITIALS, false, 2, null)) {
            lfkSI(new KPH7ZX6.XbU7b(logoOrder.getValue(), logoOrder.getName()));
            return;
        }
        String type = logoOrder.getType();
        if (Intrinsics.areEqual(type, PassbookAppUtils.TYPE_URL)) {
            objValueOf = String.valueOf(logoOrder.getValue());
        } else if (Intrinsics.areEqual(type, PassbookAppUtils.TYPE_PHONENUMBER)) {
            objValueOf = !RNKsLmd.eszJ2B0a.nyeBEo(String.valueOf(logoOrder.getValue())) ? Uri.parse(String.valueOf(logoOrder.getValue())) : String.valueOf(logoOrder.getValue());
        }
        nuVNgEgU(objValueOf, logoOrder.isAspectRatioMatched());
    }

    public final void cSLNcU(PassbookTransactionHistoryResponse aXWzg4r) {
        this.transactionHistoryResponse = aXWzg4r;
    }

    public final void dQccS3(Bundle arguments) {
        if (arguments != null) {
            String string = arguments.getString("passbookType");
            if (string != null) {
                this.passbookType = string;
            }
            String string2 = arguments.getString("openSource");
            if (string2 != null) {
                this.mOpenSource = string2;
            }
            this.mOpenInBottomSheet = arguments.getBoolean("openInBottomSheet", false);
            this.mOpenTag = arguments.getBoolean("openTag", false);
            this.mTxnDateLabel = arguments.getLong(CJRConstants.PASS_DATE_TIME_LABEL_KEY, 0L);
            this.cacheEnabled = arguments.getBoolean(CJRConstants.PASS_IS_CACHE_CHECK_DETAIL_KEY, false);
            String string3 = arguments.getString("PASS_IS_PPS_EVENT");
            if (string3 != null) {
                net.one97.paytm.passbook.ptl.utility.ppsevent.AAnYcst aAnYcstZDWsfFRp = PPSUtility.eszJ2B0a.zDWsfFRp(string3);
                this.isTxnPpsEvent = aAnYcstZDWsfFRp;
                if (Intrinsics.areEqual(aAnYcstZDWsfFRp, net.one97.paytm.passbook.ptl.utility.ppsevent.AAnYcst.MY3jR.eszJ2B0a)) {
                    this.mOpenSource = "UTH_PPS";
                }
            }
            String string4 = arguments.getString(CJRConstants.PASS_UTH_METADATA_KEY);
            if (string4 != null) {
                this.searchFilterMetaDataModel = (UthSearchFilterMetaDataModel) new Gson().fromJson(string4, UthSearchFilterMetaDataModel.class);
            }
        }
    }

    public final void e6rmnLZn(String str) {
        this.mMerchantType = str;
    }

    /* JADX INFO: renamed from: eGN7m5, reason: from getter */
    public final String getMStatus() {
        return this.mStatus;
    }

    /* JADX INFO: renamed from: eeGvX4e, reason: from getter */
    public final int getMTagCount() {
        return this.mTagCount;
    }

    public final void fxjjp3L() {
        String str = this.mExtraTransID;
        String str2 = this.mStreamSource;
        Long l10 = this.txnDate;
        String strQ1ORKN = NUIvmoc.q1ORKN(ygu2r());
        String strUTIfLNK0 = NUIvmoc.uTIfLNK0(ygu2r());
        if (strUTIfLNK0 == null) {
            strUTIfLNK0 = "";
        }
        rFPiQv6(str, str2, l10, strQ1ORKN, strUTIfLNK0, BgOcqi.eszJ2B0a.osx7Pl0E());
    }

    /* JADX INFO: renamed from: gUh8W, reason: from getter */
    public final String getMOpenSource() {
        return this.mOpenSource;
    }

    public final void hLnhOuCL(Long l10) {
        this.txnDate = l10;
    }

    public final void hOufK(Instrument instrument) {
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), this.dispatcherIo, null, new XbU7b(instrument, this, null), 2, null);
    }

    @Override // net.one97.paytm.passbook.base.VPBBaseViewModel
    /* JADX INFO: renamed from: hdY4U1I, reason: from getter */
    public p269io.reactivex.rxjava3.subjects.MY3jR getStateBehaviorSubject() {
        return this.stateBehaviorSubject;
    }

    public final void j7Fl83() {
        this.feedbackUthCacheRules = net.one97.paytm.passbook.caching.db.uthDetailsFeedback.GU39Hcg.aXYSYCVY.eszJ2B0a(PassbookCacheDB.INSTANCE.eLbhX59K(getApplication()));
    }

    public final void jG8vLKI(String str) {
        this.mExtraAccType = str;
    }

    /* JADX INFO: renamed from: jcL6PiUV, reason: from getter */
    public final UthSearchFilterMetaDataModel getSearchFilterMetaDataModel() {
        return this.searchFilterMetaDataModel;
    }

    public final void kD6QDVn(String str) {
        this.txnDateTimeEpoch = str;
    }

    public final ArrayList kHUok5hr(Pair[] label, ArrayList labels) {
        String txnType;
        Intrinsics.checkNotNullParameter(label, "label");
        ArrayList arrayList = new ArrayList(7);
        int i10 = 0;
        while (true) {
            if (i10 >= 7) {
                break;
            }
            arrayList.add("");
            i10++;
        }
        String str = this.mStatus;
        if (str == null) {
            str = "";
        }
        arrayList.add(0, str);
        String str2 = this.mStreamSource;
        if (str2 == null) {
            str2 = "";
        }
        arrayList.add(1, str2);
        PassbookTransactionHistoryResponse aXWzg4r = this.transactionHistoryResponse;
        if (aXWzg4r == null || (txnType = aXWzg4r.getTxnType()) == null) {
            txnType = "";
        }
        arrayList.add(2, txnType);
        arrayList.add(3, this.mOpenSource);
        String str3 = this.mMerchantType;
        arrayList.add(4, str3 != null ? str3 : "");
        for (Pair pair : label) {
            arrayList.set(((Number) pair.getFirst()).intValue(), pair.getSecond());
        }
        if (labels != null) {
            Iterator it2 = labels.iterator();
            while (it2.hasNext()) {
                String str4 = (String) it2.next();
                if (str4 != null) {
                    arrayList.add(str4);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: kYt7w, reason: from getter */
    public final boolean getMOpenTag() {
        return this.mOpenTag;
    }

    /* JADX INFO: renamed from: kwniG, reason: from getter */
    public final String getMStreamSource() {
        return this.mStreamSource;
    }

    public final void lJEvO(Instrument instrument) {
        Intrinsics.checkNotNullParameter(instrument, "instrument");
        aaT6EaG(instrument);
        hOufK(instrument);
    }

    public final void lLajV96G(PassbookTransactionHistoryResponse passbookTransactionHistoryResponse) {
        Timeline timeline;
        TimelineResponse timelineResponse;
        List<Message> messageList;
        String message;
        ArrayList<String> referenceIds;
        Timeline timeline2;
        TimelineResponse timelineResponse2;
        List<Message> messageList2;
        String message2;
        Timeline timeline3;
        TimelineResponse timelineResponse3;
        List<Message> messageList3;
        String message3;
        String txnDescription;
        int i10 = 2;
        String str = null;
        byte b10 = 0;
        byte b11 = 0;
        byte b12 = 0;
        byte b13 = 0;
        byte b14 = 0;
        byte b15 = 0;
        byte b16 = 0;
        byte b17 = 0;
        byte b18 = 0;
        byte b19 = 0;
        lAA5v0F(this, passbookTransactionHistoryResponse, false, 2, null);
        SFMiYa.eszJ2B0a.eszJ2B0a(passbookTransactionHistoryResponse != null ? passbookTransactionHistoryResponse.getSecondInstrument() : null, new Function1() { // from class: net.one97.paytm.passbook.uthdetails.viewmodel.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TransactionDetailsV2VM.lRish(this.njNibPNp, (List) obj);
            }
        });
        this.stateBehaviorSubject.onNext(new KPH7ZX6.GU39Hcg(passbookTransactionHistoryResponse));
        if (passbookTransactionHistoryResponse == null || (txnDescription = passbookTransactionHistoryResponse.getTxnDescription()) == null) {
            if (passbookTransactionHistoryResponse == null || (timeline = passbookTransactionHistoryResponse.getTimeline()) == null || (timelineResponse = timeline.getTimelineResponse()) == null || (messageList = timelineResponse.getMessageList()) == null) {
                String notes = passbookTransactionHistoryResponse != null ? passbookTransactionHistoryResponse.getNotes() : null;
                if (notes != null && notes.length() != 0) {
                    this.stateBehaviorSubject.onNext(new KPH7ZX6.HicDZW(passbookTransactionHistoryResponse != null ? passbookTransactionHistoryResponse.getNotes() : null, b14 == true ? 1 : 0, i10, b13 == true ? 1 : 0));
                } else if (Intrinsics.areEqual(passbookTransactionHistoryResponse != null ? passbookTransactionHistoryResponse.getStatus() : null, "PENDING")) {
                    this.stateBehaviorSubject.onNext(new KPH7ZX6.HicDZW(b12 == true ? 1 : 0, b11 == true ? 1 : 0, i10, b10 == true ? 1 : 0));
                }
            } else {
                ArrayList arrayList = new ArrayList();
                for (Object obj : messageList) {
                    if (Intrinsics.areEqual(((Message) obj).getType(), SDKConstants.HYBRID_LEVEL_PRIMARY)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty() || (message = ((Message) arrayList.get(0)).getMessage()) == null || message.length() == 0) {
                    String notes2 = passbookTransactionHistoryResponse.getNotes();
                    if (notes2 != null && notes2.length() != 0) {
                        this.stateBehaviorSubject.onNext(new KPH7ZX6.HicDZW(passbookTransactionHistoryResponse.getNotes(), b16 == true ? 1 : 0, i10, b15 == true ? 1 : 0));
                    }
                } else {
                    this.stateBehaviorSubject.onNext(new KPH7ZX6.HicDZW(((Message) arrayList.get(0)).getMessage(), b18 == true ? 1 : 0, i10, b17 == true ? 1 : 0));
                }
            }
        } else if (txnDescription.length() > 0) {
            this.stateBehaviorSubject.onNext(new KPH7ZX6.HicDZW(str, txnDescription, 1, b19 == true ? 1 : 0));
        }
        if (passbookTransactionHistoryResponse != null && (timeline3 = passbookTransactionHistoryResponse.getTimeline()) != null && (timelineResponse3 = timeline3.getTimelineResponse()) != null && (messageList3 = timelineResponse3.getMessageList()) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : messageList3) {
                if (Intrinsics.areEqual(((Message) obj2).getType(), SDKConstants.HYBRID_LEVEL_SECONDARY)) {
                    arrayList2.add(obj2);
                }
            }
            if (!arrayList2.isEmpty() && (message3 = ((Message) arrayList2.get(0)).getMessage()) != null && message3.length() != 0) {
                p269io.reactivex.rxjava3.subjects.MY3jR mY3jR = this.stateBehaviorSubject;
                String message4 = ((Message) arrayList2.get(0)).getMessage();
                if (message4 == null) {
                    message4 = "";
                }
                mY3jR.onNext(new KPH7ZX6.Lx1jI(message4));
            }
        }
        if (passbookTransactionHistoryResponse != null && (timeline2 = passbookTransactionHistoryResponse.getTimeline()) != null && (timelineResponse2 = timeline2.getTimelineResponse()) != null && (messageList2 = timelineResponse2.getMessageList()) != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : messageList2) {
                if (Intrinsics.areEqual(((Message) obj3).getType(), "TERTIARY")) {
                    arrayList3.add(obj3);
                }
            }
            if (!arrayList3.isEmpty() && (message2 = ((Message) arrayList3.get(0)).getMessage()) != null && message2.length() != 0) {
                p269io.reactivex.rxjava3.subjects.MY3jR mY3jR2 = this.stateBehaviorSubject;
                String message5 = ((Message) arrayList3.get(0)).getMessage();
                mY3jR2.onNext(new KPH7ZX6.Bv3FS(message5 != null ? message5 : ""));
            }
        }
        if (passbookTransactionHistoryResponse == null || (referenceIds = passbookTransactionHistoryResponse.getReferenceIds()) == null) {
            this.stateBehaviorSubject.onNext(new KPH7ZX6.JQAVH(new ArrayList()));
        } else {
            this.stateBehaviorSubject.onNext(new KPH7ZX6.JQAVH(referenceIds));
        }
    }

    public final void lfkSI(KPH7ZX6 state) {
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), this.dispatcherMain, null, new HicDZW(state, null), 2, null);
    }

    /* JADX INFO: renamed from: m8rcW6, reason: from getter */
    public final net.one97.paytm.passbook.caching.db.uthDetailsFeedback.GU39Hcg getFeedbackUthCacheRules() {
        return this.feedbackUthCacheRules;
    }

    public final void m9CVKvQy(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        Intrinsics.checkNotNullParameter(upiSinglePspBankAccount, "upiSinglePspBankAccount");
        this.stateBehaviorSubject.onNext(new KPH7ZX6.O5Z56VT6(upiSinglePspBankAccount));
    }

    public final ArrayList mO2eijT(Pair... label) {
        String str;
        String txnType;
        Intrinsics.checkNotNullParameter(label, "label");
        ArrayList arrayList = new ArrayList(4);
        int i10 = 0;
        while (true) {
            str = "";
            if (i10 >= 4) {
                break;
            }
            arrayList.add("");
            i10++;
        }
        PassbookTransactionHistoryResponse aXWzg4r = this.transactionHistoryResponse;
        if (aXWzg4r != null && (txnType = aXWzg4r.getTxnType()) != null) {
            str = txnType;
        }
        arrayList.add(2, str);
        for (Pair pair : label) {
            arrayList.set(((Number) pair.getFirst()).intValue(), pair.getSecond());
        }
        return arrayList;
    }

    public final long mbqfW() {
        Long txnDate;
        PassbookTransactionHistoryResponse aXWzg4r = this.transactionHistoryResponse;
        if (aXWzg4r == null || (txnDate = aXWzg4r.getTxnDate()) == null) {
            return -1L;
        }
        return txnDate.longValue();
    }

    /* JADX INFO: renamed from: mnnFu, reason: from getter */
    public final PassbookTransactionHistoryResponse getTransactionHistoryResponse() {
        return this.transactionHistoryResponse;
    }

    public final void mpAwBV(PassbookTransactionHistoryResponse data, String errorMsg, NetworkCustomError error) {
        String alertMessage;
        if ((error == null || error.getStatusCode() != -1) && error != null && UvR31Td.osx7Pl0E(error)) {
            this.stateBehaviorSubject.onNext(new KPH7ZX6.RFQ3AA8(error));
            return;
        }
        if (error != null && (alertMessage = error.getAlertMessage()) != null) {
            errorMsg = alertMessage;
        }
        rOicYIrx(data, errorMsg);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.paytm.network.model.NetworkCustomError] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    public final void mtvoSHYx(p597th.AAnYcst response) {
        p597th.MY3jR mY3jRAXYSYCVY;
        Object objAXYSYCVY = null;
        p597th.XbU7b xbU7bELbhX59K = response != null ? response.eLbhX59K() : null;
        if ((xbU7bELbhX59K == null ? -1 : MY3jR.eszJ2B0a[xbU7bELbhX59K.ordinal()]) != 1) {
            PassbookTransactionHistoryResponse aXWzg4r = response != null ? (PassbookTransactionHistoryResponse) response.eszJ2B0a() : null;
            if (response != null && (mY3jRAXYSYCVY = response.aXYSYCVY()) != null) {
                objAXYSYCVY = mY3jRAXYSYCVY.aXYSYCVY();
            }
            ytuWpJ(this, aXWzg4r, null, objAXYSYCVY, 2, null);
            return;
        }
        PassbookTransactionHistoryResponse aXWzg4r2 = (PassbookTransactionHistoryResponse) response.eszJ2B0a();
        if (!TextUtils.isEmpty(aXWzg4r2 != null ? aXWzg4r2.getStatus() : null)) {
            if (StringsKt.equals(aXWzg4r2 != null ? aXWzg4r2.getStatus() : null, "FAILURE", true)) {
                if (!TextUtils.isEmpty(aXWzg4r2 != null ? aXWzg4r2.getResponseCode() : null)) {
                    ytuWpJ(this, aXWzg4r2, aXWzg4r2 != null ? aXWzg4r2.getMessage() : null, null, 4, null);
                    return;
                }
            }
        }
        this.stateBehaviorSubject.onNext(new KPH7ZX6.NUIvmoc((PassbookTransactionHistoryResponse) response.eszJ2B0a()));
    }

    public final void nMgzJAb(String str) {
        this.mStatus = str;
    }

    /* JADX INFO: renamed from: nTsRtF9, reason: from getter */
    public final String getMExtraTransID() {
        return this.mExtraTransID;
    }

    public final void nuVNgEgU(Object url, boolean isAspectRatioMatched) {
        if (url != null) {
            lfkSI(new KPH7ZX6.N1vNRFSd(url, isAspectRatioMatched));
        } else {
            lfkSI(KPH7ZX6.LNd998w.eszJ2B0a);
        }
    }

    public final void o8XBpFs(String mobileNumber, String defaultValue) {
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), this.dispatcherMain, null, new W7Cnq5(mobileNumber, this, defaultValue, null), 2, null);
    }

    public final void pOWyalWZ(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        this.selectedVpaSource = upiSinglePspBankAccount;
    }

    public final void pYrsb(CtaMap checkBalance) {
        HashMap<String, String> value = checkBalance.getValue();
        if (value != null) {
            String str = value.get("ifsc");
            String str2 = value.get("accountNumber");
            p269io.reactivex.rxjava3.subjects.MY3jR mY3jR = this.stateBehaviorSubject;
            if (str == null) {
                str = "";
            }
            if (str2 == null) {
                str2 = "";
            }
            mY3jR.onNext(new KPH7ZX6.MY3jR(str, str2));
        }
    }

    public final void rFPiQv6(String txnId, String source, Long extraTxnDate, String ssoToken, String customerID, boolean isDarkModeEnabled) {
        TransactionDetailsV2VM transactionDetailsV2VM;
        Intrinsics.checkNotNullParameter(customerID, "customerID");
        if (ssoToken != null) {
            transactionDetailsV2VM = this;
            if (Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), this.dispatcherIo, null, transactionDetailsV2VM.new GU39Hcg(txnId, source, extraTxnDate, ssoToken, customerID, isDarkModeEnabled, null), 2, null) != null) {
                return;
            }
        } else {
            transactionDetailsV2VM = this;
        }
        transactionDetailsV2VM.stateBehaviorSubject.onNext(new KPH7ZX6.RFQ3AA8(null, 1, 0 == true ? 1 : 0));
        Unit unit = Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: rGuJugJ, reason: from getter */
    public final boolean getCacheEnabled() {
        return this.cacheEnabled;
    }

    /* JADX INFO: renamed from: rJZoEBN, reason: from getter */
    public final boolean getMOpenInBottomSheet() {
        return this.mOpenInBottomSheet;
    }

    public final void rOicYIrx(PassbookTransactionHistoryResponse data, String errorMsg) {
        this.stateBehaviorSubject.onNext(new KPH7ZX6.Gyx10a(data, errorMsg));
    }

    public final void rjEcYLh(int i10) {
        this.mTagCount = i10;
    }

    public final void roOlr(String str) {
        this.mExtraTxnDateEpoch = str;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object t6NhO2(String str, String str2, Continuation continuation) {
        AAnYcst aAnYcst;
        TransactionDetailsV2VM transactionDetailsV2VM;
        TransactionDetailsV2VM transactionDetailsV2VM2;
        String orDefault;
        HashMap<String, String> routingInfo;
        HashMap<String, String> routingInfo2;
        String str3;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        AAnYcst aAnYcst2 = aAnYcst;
        Object objQLLw0g = aAnYcst2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objQLLw0g);
            net.one97.paytm.passbook.metadata.RFQ3AA8 rfq3aa8 = net.one97.paytm.passbook.metadata.RFQ3AA8.eszJ2B0a;
            UjGBKKw ujGBKKwAXYSYCVY = Q5YIo.aXYSYCVY();
            JQAVH jqavh = this.fetchUTHMetadataUseCase;
            Function1 function1 = new Function1() { // from class: net.one97.paytm.passbook.uthdetails.viewmodel.MY3jR
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TransactionDetailsV2VM.bbHLTg0((UthSearchFilterMetaDataModel) obj);
                }
            };
            Function0 function0 = new Function0() { // from class: net.one97.paytm.passbook.uthdetails.viewmodel.AAnYcst
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TransactionDetailsV2VM.znIff();
                }
            };
            aAnYcst2.L$0 = this;
            aAnYcst2.L$1 = this;
            aAnYcst2.label = 1;
            objQLLw0g = net.one97.paytm.passbook.metadata.RFQ3AA8.qLLw0g(rfq3aa8, function1, function0, ujGBKKwAXYSYCVY, jqavh, false, false, str, str2, false, false, aAnYcst2, 768, null);
            if (objQLLw0g == coroutine_suspended) {
                return coroutine_suspended;
            }
            transactionDetailsV2VM = this;
            transactionDetailsV2VM2 = transactionDetailsV2VM;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            transactionDetailsV2VM = (TransactionDetailsV2VM) aAnYcst2.L$1;
            transactionDetailsV2VM2 = (TransactionDetailsV2VM) aAnYcst2.L$0;
            ResultKt.throwOnFailure(objQLLw0g);
        }
        transactionDetailsV2VM.searchFilterMetaDataModel = (UthSearchFilterMetaDataModel) objQLLw0g;
        UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel = transactionDetailsV2VM2.searchFilterMetaDataModel;
        if (uthSearchFilterMetaDataModel == null || (routingInfo = uthSearchFilterMetaDataModel.getRoutingInfo()) == null) {
            orDefault = null;
        } else {
            pi.W7Cnq5.MY3jR mY3jR = p477pi.W7Cnq5.Companion;
            Long lBoxLong = Boxing.boxLong(transactionDetailsV2VM2.mTxnDateLabel);
            UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel2 = transactionDetailsV2VM2.searchFilterMetaDataModel;
            orDefault = routingInfo.getOrDefault(mY3jR.eszJ2B0a(lBoxLong, Boxing.boxLong((uthSearchFilterMetaDataModel2 == null || (routingInfo2 = uthSearchFilterMetaDataModel2.getRoutingInfo()) == null || (str3 = routingInfo2.get("UTH_V1_FROM_DATE")) == null) ? 0L : Long.parseLong(str3))).name(), GTMLoader.eszJ2B0a.vBYu1());
        }
        String str4 = orDefault != null ? orDefault : null;
        return str4 == null ? GTMLoader.eszJ2B0a.vBYu1() : str4;
    }

    /* JADX INFO: renamed from: uGNMI, reason: from getter */
    public final long getMTxnDateLabel() {
        return this.mTxnDateLabel;
    }

    public final void vtWRdB6(String txnId, String source, String ssoToken, String customerID, boolean showRetry) {
        Intrinsics.checkNotNullParameter(customerID, "customerID");
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), this.dispatcherIo, null, new LNd998w(txnId, source, ssoToken, customerID, showRetry, null), 2, null);
    }

    public final void wbdsoq(String str) {
        this.mStreamSource = str;
    }

    public final void xaBTL6e(PassbookTransactionHistoryResponse passbookTransactionHistoryResponse, boolean onlyTimeline) {
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new RFQ3AA8(passbookTransactionHistoryResponse, onlyTimeline, this, null), 3, null);
    }

    public final void xh7Miikf(String str) {
        this.mExtraAccNo = str;
    }

    public final void xtQACAHT(TimelineResponse timelineResponse) {
        PassbookTransactionHistoryResponse aXWzg4r = this.transactionHistoryResponse;
        String txnIndicator = aXWzg4r != null ? aXWzg4r.getTxnIndicator() : null;
        if (Intrinsics.areEqual(txnIndicator, "2")) {
            PayerDetails payerDetails = timelineResponse != null ? timelineResponse.getPayerDetails() : null;
            if (payerDetails != null) {
                p269io.reactivex.rxjava3.subjects.MY3jR mY3jR = this.stateBehaviorSubject;
                String ifsc = payerDetails.getIfsc();
                String bankAccount = payerDetails.getBankAccount();
                mY3jR.onNext(new KPH7ZX6.MY3jR(ifsc, bankAccount != null ? StringsKt.takeLast(bankAccount, 4) : null));
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(txnIndicator, "1")) {
            PayeeDetails payeeDetails = timelineResponse != null ? timelineResponse.getPayeeDetails() : null;
            if (payeeDetails != null) {
                p269io.reactivex.rxjava3.subjects.MY3jR mY3jR2 = this.stateBehaviorSubject;
                String ifsc2 = payeeDetails.getIfsc();
                String bankAccount2 = payeeDetails.getBankAccount();
                mY3jR2.onNext(new KPH7ZX6.MY3jR(ifsc2, bankAccount2 != null ? StringsKt.takeLast(bankAccount2, 4) : null));
            }
        }
    }

    public final void yFlnvGrD(String str) {
        this.mExtraTransID = str;
    }

    public final Context ygu2r() {
        Object value = this.viewModelContext.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Context) value;
    }

    /* JADX INFO: renamed from: ywA25jds, reason: from getter */
    public final net.one97.paytm.passbook.ptl.utility.ppsevent.AAnYcst getIsTxnPpsEvent() {
        return this.isTxnPpsEvent;
    }

    /* JADX INFO: renamed from: zqwV0, reason: from getter */
    public final String getPassbookType() {
        return this.passbookType;
    }
}

package net.one97.paytm.referral.viewmodel;

import android.telephony.PhoneNumberUtils;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.ZKBAd;
import com.google.gson.Gson;
import com.paytm.contactsSdk.api.ContactsProvider;
import com.paytm.contactsSdk.api.callback.ContactWithMultipleQueryCallback;
import com.paytm.contactsSdk.api.enumeration.ContactsErrorType;
import com.paytm.contactsSdk.api.model.ProfileWithMultipleQueryData;
import com.paytm.contactsSdk.models.ContactModel;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.referral.model.AXWzg4r;
import net.one97.paytm.referral.model.Jg4Z0Io9;
import net.one97.paytm.referral.model.JmXmcSi;
import net.one97.paytm.referral.model.LksRT6;
import net.one97.paytm.referral.model.Lx1jI;
import net.one97.paytm.referral.model.NUIvmoc;
import net.one97.paytm.referral.model.RkdvoZ;
import net.one97.paytm.referral.model.U080F;
import net.one97.paytm.referral.model.XR9Xco;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\bQ\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b!\b\u0017\u0018\u0000 é\u00022\u00020\u00012\u00020\u0002:\u0004ê\u0002ë\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\u000e\u001a\u00020\r2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0010\u001a\u00020\r2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\r2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\r2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u0019\u0010\u001b\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010&\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020\r2\u0006\u0010#\u001a\u00020\"2\u0006\u0010(\u001a\u00020\u001eH\u0002¢\u0006\u0004\b)\u0010*J/\u0010.\u001a\u00020\r2\u0016\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020,2\u0006\u00100\u001a\u00020$H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\r2\u0006\u00106\u001a\u000203H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\rH\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\n2\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\rH\u0002¢\u0006\u0004\b?\u0010:J7\u0010B\u001a\u0012\u0012\u0004\u0012\u00020$0\u001dj\b\u0012\u0004\u0012\u00020$`\u001f2\u0016\u0010A\u001a\u0012\u0012\u0004\u0012\u00020@0\u001dj\b\u0012\u0004\u0012\u00020@`\u001fH\u0002¢\u0006\u0004\bB\u0010CJ5\u0010F\u001a\u00020\r2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\"0D2\u0016\u0010A\u001a\u0012\u0012\u0004\u0012\u00020@0\u001dj\b\u0012\u0004\u0012\u00020@`\u001fH\u0002¢\u0006\u0004\bF\u0010GJ\u001f\u0010J\u001a\u00020\r2\u0006\u0010H\u001a\u00020\"2\u0006\u0010I\u001a\u00020@H\u0002¢\u0006\u0004\bJ\u0010KJ'\u0010L\u001a\u00020\r2\u0016\u0010A\u001a\u0012\u0012\u0004\u0012\u00020@0\u001dj\b\u0012\u0004\u0012\u00020@`\u001fH\u0002¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\rH\u0002¢\u0006\u0004\bN\u0010:J\u001f\u0010Q\u001a\u00020\r2\u0006\u0010O\u001a\u00020$2\u0006\u0010P\u001a\u00020\nH\u0002¢\u0006\u0004\bQ\u0010RJ\u0017\u0010S\u001a\u00020\r2\u0006\u0010P\u001a\u00020\nH\u0002¢\u0006\u0004\bS\u0010TJ\u0017\u0010V\u001a\u00020\n2\u0006\u0010U\u001a\u00020\u001eH\u0002¢\u0006\u0004\bV\u0010WJ\u0017\u0010X\u001a\u00020\r2\u0006\u0010U\u001a\u00020\u001eH\u0002¢\u0006\u0004\bX\u0010YJ\u0017\u0010Z\u001a\u00020\r2\u0006\u0010U\u001a\u00020\u001eH\u0002¢\u0006\u0004\bZ\u0010YJ\u001f\u0010[\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001fH\u0002¢\u0006\u0004\b[\u0010\\J\u000f\u0010^\u001a\u00020]H\u0007¢\u0006\u0004\b^\u0010_J\u0015\u0010a\u001a\u00020\r2\u0006\u0010`\u001a\u00020$¢\u0006\u0004\ba\u0010bJ\u0015\u0010e\u001a\u00020\r2\u0006\u0010d\u001a\u00020c¢\u0006\u0004\be\u0010fJ\u000f\u0010g\u001a\u0004\u0018\u00010c¢\u0006\u0004\bg\u0010hJ\u0013\u0010k\u001a\b\u0012\u0004\u0012\u00020j0i¢\u0006\u0004\bk\u0010lJ\u0013\u0010n\u001a\b\u0012\u0004\u0012\u00020m0i¢\u0006\u0004\bn\u0010lJ\u0013\u0010p\u001a\b\u0012\u0004\u0012\u00020o0i¢\u0006\u0004\bp\u0010lJ\r\u0010q\u001a\u00020$¢\u0006\u0004\bq\u0010rJ%\u0010u\u001a\u00020\r2\u0006\u0010s\u001a\u00020$2\u0006\u0010t\u001a\u00020$2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\bu\u0010vJ7\u0010x\u001a\u00020\r2\u0006\u0010s\u001a\u00020$2\u0006\u0010t\u001a\u00020$2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010w\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\bx\u0010yJ\r\u0010z\u001a\u00020$¢\u0006\u0004\bz\u0010rJ\u001d\u0010{\u001a\u00020\r2\u0006\u0010s\u001a\u00020$2\u0006\u0010(\u001a\u00020\u001e¢\u0006\u0004\b{\u0010|J!\u0010~\u001a\u0016\u0012\u0004\u0012\u00020}\u0018\u00010\u001dj\n\u0012\u0004\u0012\u00020}\u0018\u0001`\u001f¢\u0006\u0004\b~\u0010\\J\u0015\u0010\u007f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u007f\u0010TJ\u001a\u0010\u0082\u0001\u001a\u00020\r2\b\u0010\u0081\u0001\u001a\u00030\u0080\u0001¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u000f\u0010\u0084\u0001\u001a\u00020\r¢\u0006\u0005\b\u0084\u0001\u0010:J \u0010\u0087\u0001\u001a\u00020\r2\u000e\u0010\u0086\u0001\u001a\t\u0012\u0004\u0012\u00020$0\u0085\u0001¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u001b\u0010\u0089\u0001\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0005\b\u0089\u0001\u0010\u001cJ\u0018\u0010\u008a\u0001\u001a\u00020$2\u0006\u0010s\u001a\u00020$¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J$\u0010\u008e\u0001\u001a\u00020\r2\u0007\u0010\u008c\u0001\u001a\u00020$2\t\b\u0002\u0010\u008d\u0001\u001a\u00020,¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\"\u0010\u0091\u0001\u001a\u00020\r2\u0007\u0010\u008c\u0001\u001a\u00020$2\u0007\u0010\u0090\u0001\u001a\u00020,¢\u0006\u0006\b\u0091\u0001\u0010\u008f\u0001J\u0017\u0010\u0092\u0001\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u001e¢\u0006\u0005\b\u0092\u0001\u0010YJ\u0017\u0010\u0093\u0001\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u001e¢\u0006\u0005\b\u0093\u0001\u0010YJ\u000f\u0010\u0094\u0001\u001a\u00020\r¢\u0006\u0005\b\u0094\u0001\u0010:J\u000f\u0010\u0095\u0001\u001a\u00020\r¢\u0006\u0005\b\u0095\u0001\u0010:J8\u0010\u0097\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f2\u0017\u0010\u0096\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f¢\u0006\u0005\b\u0097\u0001\u0010CJ\u0018\u0010\u0099\u0001\u001a\u00020\r2\u0007\u0010\u0098\u0001\u001a\u00020$¢\u0006\u0005\b\u0099\u0001\u0010bJ\u0013\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009a\u0001¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u0011\u0010\u009d\u0001\u001a\u0004\u0018\u00010$¢\u0006\u0005\b\u009d\u0001\u0010rJ\u0011\u0010\u009e\u0001\u001a\u0004\u0018\u00010$¢\u0006\u0005\b\u009e\u0001\u0010rJ\u0013\u0010 \u0001\u001a\u0005\u0018\u00010\u009f\u0001¢\u0006\u0006\b \u0001\u0010¡\u0001J\u001b\u0010£\u0001\u001a\u00020$2\t\u0010¢\u0001\u001a\u0004\u0018\u00010$¢\u0006\u0006\b£\u0001\u0010\u008b\u0001J'\u0010¤\u0001\u001a\u00020\r2\u0016\u0010A\u001a\u0012\u0012\u0004\u0012\u00020@0\u001dj\b\u0012\u0004\u0012\u00020@`\u001f¢\u0006\u0005\b¤\u0001\u0010MJ\u000f\u0010¥\u0001\u001a\u00020$¢\u0006\u0005\b¥\u0001\u0010rJ\u0018\u0010§\u0001\u001a\u00020\r2\u0007\u0010¦\u0001\u001a\u00020$¢\u0006\u0005\b§\u0001\u0010bJ\u0018\u0010¨\u0001\u001a\u00020\r2\u0007\u0010¦\u0001\u001a\u00020$¢\u0006\u0005\b¨\u0001\u0010bJ4\u0010¬\u0001\u001a&\u0012\u0004\u0012\u00020$\u0012\u0005\u0012\u00030ª\u0001\u0018\u00010©\u0001j\u0012\u0012\u0004\u0012\u00020$\u0012\u0005\u0012\u00030ª\u0001\u0018\u0001`«\u0001¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u000f\u0010®\u0001\u001a\u00020$¢\u0006\u0005\b®\u0001\u0010rJ\u0010\u0010¯\u0001\u001a\u00020,¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u000f\u0010±\u0001\u001a\u00020$¢\u0006\u0005\b±\u0001\u0010rJ\"\u0010´\u0001\u001a\u00020$2\u0007\u0010²\u0001\u001a\u00020\n2\u0007\u0010³\u0001\u001a\u00020$¢\u0006\u0006\b´\u0001\u0010µ\u0001J\u0010\u0010¶\u0001\u001a\u00020\n¢\u0006\u0006\b¶\u0001\u0010·\u0001J\u0019\u0010¹\u0001\u001a\u00020\r2\u0007\u0010¸\u0001\u001a\u00020,¢\u0006\u0006\b¹\u0001\u0010º\u0001J\u001f\u0010»\u0001\u001a\u00020\r2\u0006\u0010O\u001a\u00020$2\u0006\u0010P\u001a\u00020\n¢\u0006\u0005\b»\u0001\u0010RJ\u001f\u0010¼\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f¢\u0006\u0005\b¼\u0001\u0010\\JB\u0010¿\u0001\u001a\u00020\r2\u0017\u0010½\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f2\u0017\u0010¾\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f¢\u0006\u0006\b¿\u0001\u0010À\u0001J\u001f\u0010Á\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f¢\u0006\u0005\bÁ\u0001\u0010\\J\u000f\u0010Â\u0001\u001a\u00020\r¢\u0006\u0005\bÂ\u0001\u0010:J\u0019\u0010Ä\u0001\u001a\u00020$2\u0007\u0010Ã\u0001\u001a\u00020$¢\u0006\u0006\bÄ\u0001\u0010\u008b\u0001J,\u0010É\u0001\u001a\u00020$2\b\u0010Æ\u0001\u001a\u00030Å\u00012\u0007\u0010Ç\u0001\u001a\u00020$2\u0007\u0010È\u0001\u001a\u00020$¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001J\u0019\u0010Ì\u0001\u001a\u00020\n2\u0007\u0010Ë\u0001\u001a\u00020$¢\u0006\u0006\bÌ\u0001\u0010Í\u0001J\u0019\u0010Ï\u0001\u001a\u00020\n2\u0007\u0010Î\u0001\u001a\u00020$¢\u0006\u0006\bÏ\u0001\u0010Í\u0001J\u0018\u0010Ñ\u0001\u001a\u00020\r2\u0007\u0010Ð\u0001\u001a\u00020$¢\u0006\u0005\bÑ\u0001\u0010bJ\u000f\u0010Ò\u0001\u001a\u00020\r¢\u0006\u0005\bÒ\u0001\u0010:J\u0018\u0010Ô\u0001\u001a\u00020,2\u0007\u0010Ó\u0001\u001a\u00020$¢\u0006\u0005\bÔ\u0001\u00102J\u000f\u0010Õ\u0001\u001a\u00020$¢\u0006\u0005\bÕ\u0001\u0010rJ\u0010\u0010Ö\u0001\u001a\u00020\n¢\u0006\u0006\bÖ\u0001\u0010·\u0001J\u0018\u0010Ø\u0001\u001a\u00020\r2\u0007\u0010×\u0001\u001a\u00020$¢\u0006\u0005\bØ\u0001\u0010bJ\u0018\u0010Ù\u0001\u001a\u00020\r2\u0007\u0010×\u0001\u001a\u00020$¢\u0006\u0005\bÙ\u0001\u0010bJ\u001f\u0010Ú\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f¢\u0006\u0005\bÚ\u0001\u0010\\J\u0013\u0010Û\u0001\u001a\u00020\rH\u0086@¢\u0006\u0006\bÛ\u0001\u0010Ü\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0001\u0010Þ\u0001R+\u0010ã\u0001\u001a\u0014\u0012\u0004\u0012\u00020$0ß\u0001j\t\u0012\u0004\u0012\u00020$`à\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0001\u0010â\u0001R.\u0010é\u0001\u001a\b\u0012\u0004\u0012\u00020\b0i8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bä\u0001\u0010å\u0001\u001a\u0005\bæ\u0001\u0010l\"\u0006\bç\u0001\u0010è\u0001R!\u0010ì\u0001\u001a\b\u0012\u0004\u0012\u00020,0i8\u0006¢\u0006\u000f\n\u0006\bê\u0001\u0010å\u0001\u001a\u0005\bë\u0001\u0010lR.\u0010ð\u0001\u001a\b\u0012\u0004\u0012\u00020,0i8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bí\u0001\u0010å\u0001\u001a\u0005\bî\u0001\u0010l\"\u0006\bï\u0001\u0010è\u0001R/\u0010õ\u0001\u001a\t\u0012\u0005\u0012\u00030ñ\u00010i8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bò\u0001\u0010å\u0001\u001a\u0005\bó\u0001\u0010l\"\u0006\bô\u0001\u0010è\u0001R\u001f\u0010÷\u0001\u001a\b\u0012\u0004\u0012\u00020m0i8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bö\u0001\u0010å\u0001R+\u0010û\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f8\u0006¢\u0006\u000f\n\u0006\bø\u0001\u0010ù\u0001\u001a\u0005\bú\u0001\u0010\\R7\u0010ÿ\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bü\u0001\u0010ù\u0001\u001a\u0005\bý\u0001\u0010\\\"\u0005\bþ\u0001\u0010MR7\u0010\u0083\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0080\u0002\u0010ù\u0001\u001a\u0005\b\u0081\u0002\u0010\\\"\u0005\b\u0082\u0002\u0010MR(\u0010\u0089\u0002\u001a\u00020]8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0084\u0002\u0010\u0085\u0002\u001a\u0005\b\u0086\u0002\u0010_\"\u0006\b\u0087\u0002\u0010\u0088\u0002R)\u0010\u008e\u0002\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008a\u0002\u0010\u008b\u0002\u001a\u0006\b\u008c\u0002\u0010°\u0001\"\u0006\b\u008d\u0002\u0010º\u0001R\u001f\u0010\u0090\u0002\u001a\b\u0012\u0004\u0012\u00020j0i8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0002\u0010å\u0001R'\u0010\u0092\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0002\u0010ù\u0001R!\u0010\u0095\u0002\u001a\b\u0012\u0004\u0012\u00020$0i8\u0006¢\u0006\u000f\n\u0006\b\u0093\u0002\u0010å\u0001\u001a\u0005\b\u0094\u0002\u0010lR\u0019\u0010\u0098\u0002\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0002\u0010\u0097\u0002R'\u0010\u009c\u0002\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0099\u0002\u0010\u0097\u0002\u001a\u0005\b\u009a\u0002\u0010r\"\u0005\b\u009b\u0002\u0010bR.\u0010 \u0002\u001a\b\u0012\u0004\u0012\u00020$0i8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u009d\u0002\u0010å\u0001\u001a\u0005\b\u009e\u0002\u0010l\"\u0006\b\u009f\u0002\u0010è\u0001R'\u0010¤\u0002\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¡\u0002\u0010\u0097\u0002\u001a\u0005\b¢\u0002\u0010r\"\u0005\b£\u0002\u0010bR'\u0010¨\u0002\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¥\u0002\u0010\u0097\u0002\u001a\u0005\b¦\u0002\u0010r\"\u0005\b§\u0002\u0010bR)\u0010¬\u0002\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b©\u0002\u0010\u008b\u0002\u001a\u0006\bª\u0002\u0010°\u0001\"\u0006\b«\u0002\u0010º\u0001R\u001a\u0010d\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0002\u0010®\u0002R(\u0010³\u0002\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¯\u0002\u0010°\u0002\u001a\u0006\b±\u0002\u0010·\u0001\"\u0005\b²\u0002\u0010TR.\u0010·\u0002\u001a\b\u0012\u0004\u0012\u00020,0i8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b´\u0002\u0010å\u0001\u001a\u0005\bµ\u0002\u0010l\"\u0006\b¶\u0002\u0010è\u0001R(\u0010»\u0002\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¸\u0002\u0010°\u0002\u001a\u0006\b¹\u0002\u0010·\u0001\"\u0005\bº\u0002\u0010TR\u001f\u0010½\u0002\u001a\b\u0012\u0004\u0012\u00020o0i8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0002\u0010å\u0001R\u0019\u0010¿\u0002\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0002\u0010\u0097\u0002R-\u0010Â\u0002\u001a\u0014\u0012\u0005\u0012\u00030Å\u00010\u001dj\t\u0012\u0005\u0012\u00030Å\u0001`\u001f8\u0006¢\u0006\u000f\n\u0006\bÀ\u0002\u0010ù\u0001\u001a\u0005\bÁ\u0002\u0010\\R-\u0010Æ\u0002\u001a\u0014\u0012\u0005\u0012\u00030Ã\u00020\u001dj\t\u0012\u0005\u0012\u00030Ã\u0002`\u001f8\u0006¢\u0006\u000f\n\u0006\bÄ\u0002\u0010ù\u0001\u001a\u0005\bÅ\u0002\u0010\\R(\u0010Ê\u0002\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÇ\u0002\u0010°\u0002\u001a\u0006\bÈ\u0002\u0010·\u0001\"\u0005\bÉ\u0002\u0010TR\"\u0010Î\u0002\u001a\t\u0012\u0005\u0012\u00030Ë\u00020i8\u0006¢\u0006\u000f\n\u0006\bÌ\u0002\u0010å\u0001\u001a\u0005\bÍ\u0002\u0010lR7\u0010Ò\u0002\u001a\u0012\u0012\u0004\u0012\u00020$0\u001dj\b\u0012\u0004\u0012\u00020$`\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÏ\u0002\u0010ù\u0001\u001a\u0005\bÐ\u0002\u0010\\\"\u0005\bÑ\u0002\u0010MR)\u0010Ö\u0002\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÓ\u0002\u0010\u008b\u0002\u001a\u0006\bÔ\u0002\u0010°\u0001\"\u0006\bÕ\u0002\u0010º\u0001Rg\u0010Ü\u0002\u001a@\u0012\u0004\u0012\u00020$\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f0©\u0001j\u001f\u0012\u0004\u0012\u00020$\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f`«\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b×\u0002\u0010Ø\u0002\u001a\u0006\bÙ\u0002\u0010\u00ad\u0001\"\u0006\bÚ\u0002\u0010Û\u0002R\u001f\u0010ß\u0002\u001a\u00020,8\u0006X\u0086D¢\u0006\u0010\n\u0006\bÝ\u0002\u0010\u008b\u0002\u001a\u0006\bÞ\u0002\u0010°\u0001R\u001f\u0010â\u0002\u001a\u00020,8\u0006X\u0086D¢\u0006\u0010\n\u0006\bà\u0002\u0010\u008b\u0002\u001a\u0006\bá\u0002\u0010°\u0001R\u001f\u0010å\u0002\u001a\u00020,8\u0006X\u0086D¢\u0006\u0010\n\u0006\bã\u0002\u0010\u008b\u0002\u001a\u0006\bä\u0002\u0010°\u0001R\u001f\u0010è\u0002\u001a\u00020,8\u0006X\u0086D¢\u0006\u0010\n\u0006\bæ\u0002\u0010\u008b\u0002\u001a\u0006\bç\u0002\u0010°\u0001¨\u0006ì\u0002"}, d2 = {"Lnet/one97/paytm/referral/viewmodel/ContactReferralViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lcom/paytm/contactsSdk/api/callback/ContactWithMultipleQueryCallback;", "Lwm/LNd998w;", "repository", "<init>", "(Lwm/LNd998w;)V", "Lxm/MY3jR;", "Lnet/one97/paytm/referral/model/JmXmcSi;", "result", "", "isFromDirectShare", "isRfDashboardGoldVisible", "", "cC1u7", "(Lxm/MY3jR;ZZ)V", "ahGz5t", "referralMain", "bbHLTg0", "(Lnet/one97/paytm/referral/model/JmXmcSi;)V", "kHUok5hr", "(Lnet/one97/paytm/referral/model/JmXmcSi;Z)V", "sisiEl", "(Lxm/MY3jR;)V", "eeLOeo0r", "Lcom/paytm/contactsSdk/api/model/ProfileWithMultipleQueryData;", "contactProfile", "ziEMq", "(Lcom/paytm/contactsSdk/api/model/ProfileWithMultipleQueryData;)V", "Ljava/util/ArrayList;", "Lnet/one97/paytm/referral/model/W7Cnq5;", "Lkotlin/collections/ArrayList;", "fxjjp3L", "(Lcom/paytm/contactsSdk/api/model/ProfileWithMultipleQueryData;)Ljava/util/ArrayList;", "Lcom/paytm/contactsSdk/models/ContactModel;", "sdkContact", "", "mapKey", "dQccS3", "(Lcom/paytm/contactsSdk/models/ContactModel;Ljava/lang/String;)Lnet/one97/paytm/referral/model/W7Cnq5;", "contactData", "mO2eijT", "(Lcom/paytm/contactsSdk/models/ContactModel;Lnet/one97/paytm/referral/model/W7Cnq5;)V", "currentBatchOfContacts", "", "progress", "nTsRtF9", "(Ljava/util/ArrayList;I)V", "stringVal", "vvJ24K", "(Ljava/lang/String;)I", "Lnet/one97/paytm/referral/viewmodel/ContactReferralViewModel$AAnYcst;", "eexffCIX", "()Lnet/one97/paytm/referral/viewmodel/ContactReferralViewModel$AAnYcst;", "buckets", "bx8pGa", "(Lnet/one97/paytm/referral/viewmodel/ContactReferralViewModel$AAnYcst;)V", "jeZdGEk", "()V", "", "char", "lAA5v0F", "(C)Z", "hvhb3", "Lnet/one97/paytm/referral/model/U080F;", "referees", "rOicYIrx", "(Ljava/util/ArrayList;)Ljava/util/ArrayList;", "", "contactModels", "dalcauvV", "(Ljava/util/List;Ljava/util/ArrayList;)V", "contactModel", "referee", "t6NhO2", "(Lcom/paytm/contactsSdk/models/ContactModel;Lnet/one97/paytm/referral/model/U080F;)V", "lJEvO", "(Ljava/util/ArrayList;)V", "dPwO8aR", "inputQuery", "isCustomContactRequired", "jHZuq", "(Ljava/lang/String;Z)V", "vOPeUOp", "(Z)V", SFMiYa.CONTACT_MSG, "vX83xAS8", "(Lnet/one97/paytm/referral/model/W7Cnq5;)Z", "zY0gbzI", "(Lnet/one97/paytm/referral/model/W7Cnq5;)V", "lRish", "um2Aw", "()Ljava/util/ArrayList;", "Lnet/one97/paytm/referral/model/Lx1jI;", "sjlceay", "()Lnet/one97/paytm/referral/model/Lx1jI;", "mobile", "x2wCHV", "(Ljava/lang/String;)V", "Lnet/one97/paytm/referral/model/RkdvoZ;", "referralsInfo", "vZVj6pRS", "(Lnet/one97/paytm/referral/model/RkdvoZ;)V", "ewis9", "()Lnet/one97/paytm/referral/model/RkdvoZ;", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/paytm/referral/model/JQAVH;", "kD6QDVn", "()Landroidx/lifecycle/AfGFIA;", "Lnet/one97/paytm/referral/model/IMpOqqn;", "p9kPGd", "Lnet/one97/paytm/referral/model/NUIvmoc;", "smw6jwGK", "sgsBv", "()Ljava/lang/String;", Item.KEY_TAG, "group", "cS1hSU", "(Ljava/lang/String;Ljava/lang/String;Z)V", "isMC", "rGuJugJ", "(Ljava/lang/String;Ljava/lang/String;ZZZ)V", "jcL6PiUV", "aJzbOa5L", "(Ljava/lang/String;Lnet/one97/paytm/referral/model/W7Cnq5;)V", "Lnet/one97/paytm/referral/model/N1vNRFSd;", "zqwV0", "m8rcW6", "Lnet/one97/storefront/modal/SanitizedResponseModel;", "sfSanitizedResponse", "vY04b", "(Lnet/one97/storefront/modal/SanitizedResponseModel;)V", "e6rmnLZn", "", "comsKeywordsList", "hOufK", "(Ljava/util/List;)V", "onContactBatchAvailable", "roOlr", "(Ljava/lang/String;)Ljava/lang/String;", "filterName", "position", "i8UtiT", "(Ljava/lang/String;I)V", "indexToMove", "jU0WYe", "hk3cm", "pYrsb", "p5ixf7A", "jbLylZb7", "list", "c8t6q", "termsUrl", "mVyDwN", "Lnet/one97/paytm/referral/model/LNd998w;", "kYt7w", "()Lnet/one97/paytm/referral/model/LNd998w;", "mtvoSHYx", "ytuWpJ", "Lnet/one97/paytm/referral/model/AXWzg4r;", "mVdmkF", "()Lnet/one97/paytm/referral/model/AXWzg4r;", "name", "m9CVKvQy", "qIyFhFZs", "jG8vLKI", "url", "p7HVIC", "cD2sVQK", "Ljava/util/HashMap;", "Lnet/one97/paytm/referral/model/MY3jR;", "Lkotlin/collections/HashMap;", "aVvcBYIN", "()Ljava/util/HashMap;", "kwniG", "eGN7m5", "()I", "xh7Miikf", "isMc", "defaultMessage", "l7N8t", "(ZLjava/lang/String;)Ljava/lang/String;", "xaBTL6e", "()Z", "selectedIndex", "znIff", "(I)V", "ovlLw", "wbdsoq", "searchFilteredList", "searchListOfAllContacts", "puVo4fuE", "(Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "nuVNgEgU", "rjEcYLh", p524r4.HicDZW.KEY_PHONE, "f65E22u", "Lnet/one97/paytm/referral/model/AAnYcst;", "bonusDetail", "cashbackText", "pointsText", "gUh8W", "(Lnet/one97/paytm/referral/model/AAnYcst;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "inputNumber", "mHsPVeZ1", "(Ljava/lang/String;)Z", "number", "bJqVw", "referralCode", "tsmgBj0M", "vtWRdB6", "code", "lLajV96G", "rJf1uA1G", "gSaZIdj", "newReferralCode", "lOS5q", "yTRok27e", "mam7B", "mbqfW", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "njNibPNp", "Lwm/LNd998w;", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "vo5p9AUA", "Ljava/util/HashSet;", "contactIndexList", "gmzPK", "Landroidx/lifecycle/AfGFIA;", "getReferralData", "setReferralData", "(Landroidx/lifecycle/AfGFIA;)V", "referralData", "zYD7SXW6", "ygu2r", "contactRefreshed", "xINpNt2d", "uGNMI", "setCampaignStatus", "campaignStatus", "Lcom/paytm/network/model/NetworkCustomError;", "fdmP9GD", "pOWyalWZ", "setNetworkCustomErrorCode", "networkCustomErrorCode", "vskcqLTQ", "tAndCData", "pz7TsV", "Ljava/util/ArrayList;", "lfkSI", "filteredListOfContact", "dNE3s", "nMgzJAb", "setListOfAllContacts", "listOfAllContacts", "i2VlO", "getListOfAllWhatsappContacts", "setListOfAllWhatsappContacts", "listOfAllWhatsappContacts", "zigsCJW", "Lnet/one97/paytm/referral/model/Lx1jI;", "getProgressContactData", "setProgressContactData", "(Lnet/one97/paytm/referral/model/Lx1jI;)V", "progressContactData", "ca3iT", "I", "eeGvX4e", "setCampaignPosition", "campaignPosition", "bBHqyf", "otherCampaignLink", "xnFvJEz", "suffledSugesstionList", "cOkM2", "b1ka9", "referralCodeMutableLiveData", "sRtu3PUY", "Ljava/lang/String;", "searchQuery", "ytgMq", "mpAwBV", "setCurrentTag", "currentTag", "lw3QOa", "ahxwvx7", "setComsJsonErrorType", "comsJsonErrorType", "qLTwSRg", "cSLNcU", "setNoCampaignReason", "noCampaignReason", "kEFka3", "o8XBpFs", "setComJsonErrorString", "comJsonErrorString", "nhkrxQ", "ywA25jds", "setFavoriteListSize", "favoriteListSize", "gzG2nSGx", "Lnet/one97/paytm/referral/model/RkdvoZ;", "aunfN", "Z", "uahdTd", "setCustomContact", "isCustomContact", "lxTJQA", "j7Fl83", "setEventObservable", "eventObservable", "c7YX1WU9", "gQqCm", "i79wcYC", "isWhatsAppInstalled", "unpHX", "referralCodeStatus", "jac3rpKK", "userMobileNo", "egwiL", "xtQACAHT", "displayBonusDataList", "Lnet/one97/paytm/referral/model/Jg4Z0Io9;", "hPPIn", "getListOfOfferTags", "listOfOfferTags", "tEbMphw", "iu8f9oI", "setMultiReferralScreen", "isMultiReferralScreen", "Lnet/one97/paytm/referral/model/XbU7b;", "vzUOf", "mnnFu", "comsKeywords", "tsE7SX", "rFPiQv6", "setFilterList", "filterList", "rNBr2J6", "getSelectedFilter", "setSelectedFilter", "selectedFilter", "gWHlGdCk", "Ljava/util/HashMap;", "getFilterMapContactList", "setFilterMapContactList", "(Ljava/util/HashMap;)V", "filterMapContactList", "mmRtg", "bxY7oY", "VALID_CODE", "iAc5tE", "hLnhOuCL", "ONLY_NUMBERS_ERROR", "jjhZYMmG", "yFlnvGrD", "LENGTH_ERROR", "xDFeab8G", "rJZoEBN", "BLANK_CODE", "kTQyJgB", "AAnYcst", "MY3jR", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class ContactReferralViewModel extends Q5YIo implements ContactWithMultipleQueryCallback {
    public static final int qfNLGfG = 8;

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public boolean isCustomContact;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public AfGFIA otherCampaignLink;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public boolean isWhatsAppInstalled;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final AfGFIA referralCodeMutableLiveData;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public int campaignPosition;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public ArrayList listOfAllContacts;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public final ArrayList displayBonusDataList;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public AfGFIA networkCustomErrorCode;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public HashMap filterMapContactList;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public AfGFIA referralData;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public RkdvoZ referralsInfo;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public final ArrayList listOfOfferTags;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public ArrayList listOfAllWhatsappContacts;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public final int ONLY_NUMBERS_ERROR;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public String userMobileNo;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public final int LENGTH_ERROR;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public String comJsonErrorString;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public AfGFIA comsJsonErrorType;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public AfGFIA eventObservable;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public final int VALID_CODE;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public int favoriteListSize;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final p691wm.LNd998w repository;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final ArrayList filteredListOfContact;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public String noCampaignReason;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public int selectedFilter;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public String searchQuery;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public boolean isMultiReferralScreen;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public ArrayList filterList;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public AfGFIA referralCodeStatus;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public HashSet contactIndexList;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public AfGFIA tAndCData;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public final AfGFIA comsKeywords;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public final int BLANK_CODE;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public AfGFIA campaignStatus;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final ArrayList suffledSugesstionList;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public String currentTag;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final AfGFIA contactRefreshed;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public Lx1jI progressContactData;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final ArrayList aXYSYCVY;
        public final ArrayList eLbhX59K;
        public final ArrayList eszJ2B0a;
        public final ArrayList ivfTYNl;
        public final ArrayList osx7Pl0E;
        public final ArrayList zDWsfFRp;

        public AAnYcst(ArrayList whatsAppList, ArrayList whatsAppAndKeywordList, ArrayList whatsAppFavoriteAndKeywordList, ArrayList favoriteList, ArrayList favoriteAndWhatsAppList, ArrayList keywordList) {
            Intrinsics.checkNotNullParameter(whatsAppList, "whatsAppList");
            Intrinsics.checkNotNullParameter(whatsAppAndKeywordList, "whatsAppAndKeywordList");
            Intrinsics.checkNotNullParameter(whatsAppFavoriteAndKeywordList, "whatsAppFavoriteAndKeywordList");
            Intrinsics.checkNotNullParameter(favoriteList, "favoriteList");
            Intrinsics.checkNotNullParameter(favoriteAndWhatsAppList, "favoriteAndWhatsAppList");
            Intrinsics.checkNotNullParameter(keywordList, "keywordList");
            this.eszJ2B0a = whatsAppList;
            this.aXYSYCVY = whatsAppAndKeywordList;
            this.eLbhX59K = whatsAppFavoriteAndKeywordList;
            this.zDWsfFRp = favoriteList;
            this.ivfTYNl = favoriteAndWhatsAppList;
            this.osx7Pl0E = keywordList;
        }

        public final ArrayList aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public final ArrayList eLbhX59K() {
            return this.osx7Pl0E;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, aAnYcst.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, aAnYcst.osx7Pl0E);
        }

        public final ArrayList eszJ2B0a() {
            return this.ivfTYNl;
        }

        public int hashCode() {
            return (((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31) + this.osx7Pl0E.hashCode();
        }

        public final ArrayList ivfTYNl() {
            return this.eLbhX59K;
        }

        public final ArrayList osx7Pl0E() {
            return this.eszJ2B0a;
        }

        public String toString() {
            return "SortedContactBuckets(whatsAppList=" + this.eszJ2B0a + ", whatsAppAndKeywordList=" + this.aXYSYCVY + ", whatsAppFavoriteAndKeywordList=" + this.eLbhX59K + ", favoriteList=" + this.zDWsfFRp + ", favoriteAndWhatsAppList=" + this.ivfTYNl + ", keywordList=" + this.osx7Pl0E + ")";
        }

        public final ArrayList zDWsfFRp() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements RNKsLmd {
        public final /* synthetic */ ArrayList vo5p9AUA;

        public GU39Hcg(ArrayList arrayList) {
            this.vo5p9AUA = arrayList;
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p720xm.MY3jR result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (result.zDWsfFRp() == p720xm.AAnYcst.SUCCESS) {
                ContactReferralViewModel contactReferralViewModel = ContactReferralViewModel.this;
                List listEmptyList = (List) result.eszJ2B0a();
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                contactReferralViewModel.dalcauvV(listEmptyList, this.vo5p9AUA);
            }
            ContactReferralViewModel.this.lJEvO(this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public HicDZW(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements RNKsLmd {

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[p720xm.AAnYcst.values().length];
                try {
                    iArr[p720xm.AAnYcst.SUCCESS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[p720xm.AAnYcst.ERROR.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                eszJ2B0a = iArr;
            }
        }

        public JQAVH() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p720xm.MY3jR result) {
            Intrinsics.checkNotNullParameter(result, "result");
            int i10 = MY3jR.eszJ2B0a[result.zDWsfFRp().ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    return;
                }
                ContactReferralViewModel.this.getNetworkCustomErrorCode().postValue(result.aXYSYCVY());
                return;
            }
            NUIvmoc nUIvmoc = (NUIvmoc) result.eszJ2B0a();
            if (nUIvmoc != null) {
                ContactReferralViewModel.this.referralCodeStatus.postValue(nUIvmoc);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements RNKsLmd {
        public final /* synthetic */ boolean gmzPK;
        public final /* synthetic */ boolean vo5p9AUA;

        public LNd998w(boolean z10, boolean z11) {
            this.vo5p9AUA = z10;
            this.gmzPK = z11;
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p720xm.MY3jR result) {
            Intrinsics.checkNotNullParameter(result, "result");
            ContactReferralViewModel.this.cC1u7(result, this.vo5p9AUA, this.gmzPK);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[p720xm.AAnYcst.values().length];
                try {
                    iArr[p720xm.AAnYcst.SUCCESS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                eszJ2B0a = iArr;
            }
        }

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(ContactReferralViewModel contactReferralViewModel, p720xm.MY3jR mY3jR) {
            net.one97.paytm.referral.model.XbU7b xbU7b;
            if (MY3jR.eszJ2B0a[mY3jR.zDWsfFRp().ordinal()] == 1 && (xbU7b = (net.one97.paytm.referral.model.XbU7b) mY3jR.eszJ2B0a()) != null) {
                contactReferralViewModel.getComsKeywords().postValue(xbU7b);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ContactReferralViewModel.this.new N1vNRFSd(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ZKBAd zKBAdDUI84 = ContactReferralViewModel.this.repository.dUI84();
            final ContactReferralViewModel contactReferralViewModel = ContactReferralViewModel.this;
            zKBAdDUI84.observeForever(new HicDZW(new Function1() { // from class: net.one97.paytm.referral.viewmodel.MY3jR
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ContactReferralViewModel.N1vNRFSd.invokeSuspend$lambda$1(contactReferralViewModel, (p720xm.MY3jR) obj2);
                }
            }));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[p720xm.AAnYcst.values().length];
            try {
                iArr[p720xm.AAnYcst.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p720xm.AAnYcst.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements RNKsLmd {

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[p720xm.AAnYcst.values().length];
                try {
                    iArr[p720xm.AAnYcst.SUCCESS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[p720xm.AAnYcst.ERROR.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                eszJ2B0a = iArr;
            }
        }

        public W7Cnq5() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p720xm.MY3jR result) {
            Intrinsics.checkNotNullParameter(result, "result");
            ContactReferralViewModel contactReferralViewModel = ContactReferralViewModel.this;
            if (MY3jR.eszJ2B0a[result.zDWsfFRp().ordinal()] != 1) {
                return;
            }
            AfGFIA afGFIA = contactReferralViewModel.tAndCData;
            Object objEszJ2B0a = result.eszJ2B0a();
            Intrinsics.checkNotNull(objEszJ2B0a);
            afGFIA.postValue(objEszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements RNKsLmd {

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[p720xm.AAnYcst.values().length];
                try {
                    iArr[p720xm.AAnYcst.SUCCESS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[p720xm.AAnYcst.ERROR.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                eszJ2B0a = iArr;
            }
        }

        public XbU7b() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p720xm.MY3jR result) {
            Intrinsics.checkNotNullParameter(result, "result");
            ContactReferralViewModel contactReferralViewModel = ContactReferralViewModel.this;
            if (MY3jR.eszJ2B0a[result.zDWsfFRp().ordinal()] != 1) {
                return;
            }
            AfGFIA afGFIA = contactReferralViewModel.otherCampaignLink;
            Object objEszJ2B0a = result.eszJ2B0a();
            Intrinsics.checkNotNull(objEszJ2B0a);
            afGFIA.postValue(objEszJ2B0a);
        }
    }

    public ContactReferralViewModel(p691wm.LNd998w repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
        this.contactIndexList = new HashSet();
        this.referralData = new AfGFIA();
        this.contactRefreshed = new AfGFIA();
        this.campaignStatus = new AfGFIA();
        this.networkCustomErrorCode = new AfGFIA();
        this.tAndCData = new AfGFIA();
        this.filteredListOfContact = new ArrayList();
        this.listOfAllContacts = new ArrayList();
        this.listOfAllWhatsappContacts = new ArrayList();
        this.progressContactData = new Lx1jI();
        this.otherCampaignLink = new AfGFIA();
        this.suffledSugesstionList = new ArrayList();
        this.referralCodeMutableLiveData = new AfGFIA();
        this.searchQuery = "";
        this.currentTag = "";
        this.comsJsonErrorType = new AfGFIA();
        this.noCampaignReason = "";
        this.comJsonErrorString = "";
        this.eventObservable = new AfGFIA();
        this.isWhatsAppInstalled = true;
        this.referralCodeStatus = new AfGFIA();
        this.userMobileNo = "";
        this.displayBonusDataList = new ArrayList();
        this.listOfOfferTags = new ArrayList();
        this.comsKeywords = new AfGFIA();
        this.filterList = new ArrayList();
        this.filterMapContactList = new HashMap();
        this.ONLY_NUMBERS_ERROR = 2;
        this.LENGTH_ERROR = 3;
        this.BLANK_CODE = 4;
    }

    public static /* synthetic */ void aaT6EaG(ContactReferralViewModel contactReferralViewModel, String str, String str2, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchCampaign");
        }
        if ((i10 & 8) != 0) {
            z11 = false;
        }
        contactReferralViewModel.rGuJugJ(str, str2, z10, z11, z12);
    }

    public static /* synthetic */ void vZ7b2(ContactReferralViewModel contactReferralViewModel, String str, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addFilters");
        }
        if ((i11 & 2) != 0) {
            i10 = -1;
        }
        contactReferralViewModel.i8UtiT(str, i10);
    }

    public final void aJzbOa5L(String tag, net.one97.paytm.referral.model.W7Cnq5 contactData) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(contactData, "contactData");
        ArrayList<net.one97.paytm.referral.model.N1vNRFSd> arrayListZqwV0 = zqwV0();
        if (arrayListZqwV0 != null) {
            for (net.one97.paytm.referral.model.N1vNRFSd n1vNRFSd : arrayListZqwV0) {
                if (Intrinsics.areEqual(n1vNRFSd.getTag(), tag)) {
                    String coms_string = n1vNRFSd.getComs_string();
                    if (coms_string == null) {
                        coms_string = "";
                    }
                    contactData.nyeBEo(coms_string);
                    contactData.f4bPf(CommonMethods.eszJ2B0a.sVizei(n1vNRFSd.getColour()));
                }
            }
        }
    }

    public final HashMap aVvcBYIN() {
        AXWzg4r data;
        JmXmcSi jmXmcSi = (JmXmcSi) this.referralData.getValue();
        if (jmXmcSi == null || (data = jmXmcSi.getData()) == null) {
            return null;
        }
        return data.getReferral_links();
    }

    public final void ahGz5t(p720xm.MY3jR result, boolean isFromDirectShare, boolean isRfDashboardGoldVisible) {
        JmXmcSi jmXmcSi = (JmXmcSi) result.eszJ2B0a();
        AXWzg4r data = jmXmcSi != null ? jmXmcSi.getData() : null;
        if (jmXmcSi == null || data == null) {
            sisiEl(result);
            return;
        }
        ArrayList<net.one97.paytm.referral.model.LNd998w> campaigns = data.getCampaigns();
        if (campaigns == null || campaigns.isEmpty()) {
            this.noCampaignReason = "campaign list empty";
            this.campaignStatus.postValue(201);
        } else if (isFromDirectShare) {
            bbHLTg0(jmXmcSi);
        } else {
            kHUok5hr(jmXmcSi, isRfDashboardGoldVisible);
        }
    }

    /* JADX INFO: renamed from: ahxwvx7, reason: from getter */
    public final AfGFIA getComsJsonErrorType() {
        return this.comsJsonErrorType;
    }

    /* JADX INFO: renamed from: b1ka9, reason: from getter */
    public final AfGFIA getReferralCodeMutableLiveData() {
        return this.referralCodeMutableLiveData;
    }

    public final boolean bJqVw(String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        if (!mHsPVeZ1(number)) {
            return false;
        }
        if (StringsKt.startsWith$default(number, "+91", false, 2, (Object) null)) {
            return number.length() == 13;
        }
        if (StringsKt.startsWith$default(number, "0", false, 2, (Object) null)) {
            return number.length() == 11;
        }
        return number.length() == 10;
    }

    public final void bbHLTg0(JmXmcSi referralMain) {
        this.referralData.setValue(referralMain);
        AXWzg4r aXWzg4rMVdmkF = mVdmkF();
        if (aXWzg4rMVdmkF != null) {
            ArrayList<net.one97.paytm.referral.model.LNd998w> campaigns = aXWzg4rMVdmkF.getCampaigns();
            if (campaigns == null || campaigns.isEmpty()) {
                this.noCampaignReason = "campaign list empty";
                this.campaignStatus.postValue(201);
            } else {
                this.campaignPosition = 0;
                this.campaignStatus.postValue(200);
            }
        }
    }

    public final void bx8pGa(AAnYcst buckets) {
        ArrayList arrayListC8t6q = c8t6q(this.listOfAllContacts);
        this.listOfAllContacts = arrayListC8t6q;
        arrayListC8t6q.addAll(0, c8t6q(buckets.eLbhX59K()));
        this.listOfAllContacts.addAll(0, c8t6q(buckets.aXYSYCVY()));
        this.listOfAllContacts.addAll(0, c8t6q(buckets.osx7Pl0E()));
        this.listOfAllContacts.addAll(0, c8t6q(buckets.zDWsfFRp()));
        this.listOfAllContacts.addAll(0, c8t6q(buckets.eszJ2B0a()));
        this.listOfAllContacts.addAll(0, c8t6q(buckets.ivfTYNl()));
    }

    /* JADX INFO: renamed from: bxY7oY, reason: from getter */
    public final int getVALID_CODE() {
        return this.VALID_CODE;
    }

    public final ArrayList c8t6q(ArrayList list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            return list;
        }
        List listShuffled = CollectionsKt.shuffled(list);
        Intrinsics.checkNotNull(listShuffled, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.referral.model.ContactData>");
        return (ArrayList) listShuffled;
    }

    public final void cC1u7(p720xm.MY3jR result, boolean isFromDirectShare, boolean isRfDashboardGoldVisible) {
        int i10 = RFQ3AA8.eszJ2B0a[result.zDWsfFRp().ordinal()];
        if (i10 == 1) {
            ahGz5t(result, isFromDirectShare, isRfDashboardGoldVisible);
        } else {
            if (i10 != 2) {
                return;
            }
            eeLOeo0r(result);
        }
    }

    public final void cD2sVQK(String url) {
        String link;
        net.one97.paytm.referral.model.HicDZW data;
        Intrinsics.checkNotNullParameter(url, "url");
        p691wm.LNd998w lNd998w = this.repository;
        net.one97.paytm.referral.model.JQAVH jqavh = (net.one97.paytm.referral.model.JQAVH) getOtherCampaignLink().getValue();
        if (jqavh == null || (data = jqavh.getData()) == null || (link = data.getLink()) == null) {
            link = "";
        }
        lNd998w.ivfTYNl(link, url, "ContactReferralActivity");
    }

    public final void cS1hSU(String tag, String group, boolean isRfDashboardGoldVisible) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(group, "group");
        if (!Intrinsics.areEqual(this.currentTag, tag)) {
            this.currentTag = tag;
            aaT6EaG(this, tag, group, true, false, isRfDashboardGoldVisible, 8, null);
            return;
        }
        Integer num = (Integer) this.campaignStatus.getValue();
        if (num != null && 202 == num.intValue()) {
            return;
        }
        String strXh7Miikf = xh7Miikf();
        if (strXh7Miikf == null || StringsKt.isBlank(strXh7Miikf)) {
            aaT6EaG(this, tag, group, true, false, isRfDashboardGoldVisible, 8, null);
        } else {
            this.campaignStatus.postValue(200);
        }
    }

    /* JADX INFO: renamed from: cSLNcU, reason: from getter */
    public final String getNoCampaignReason() {
        return this.noCampaignReason;
    }

    public final void dPwO8aR() {
        for (net.one97.paytm.referral.model.W7Cnq5 w7Cnq5 : wbdsoq()) {
            w7Cnq5.mK94T(0);
            w7Cnq5.gA0EO(0);
            w7Cnq5.eImdmIyv(0);
            w7Cnq5.jdF33N(0);
            w7Cnq5.c1pvtY(0);
            w7Cnq5.wtGiK9b(0);
            this.filteredListOfContact.add(w7Cnq5);
        }
        this.isCustomContact = false;
    }

    public final net.one97.paytm.referral.model.W7Cnq5 dQccS3(ContactModel sdkContact, String mapKey) {
        String name = sdkContact.getName();
        if (name == null) {
            name = "";
        }
        String phone = sdkContact.getPhone();
        if (phone == null) {
            phone = "";
        }
        String photoUri = sdkContact.getPhotoUri();
        if (photoUri == null) {
            photoUri = "";
        }
        String initials = sdkContact.getInitials();
        String strCapitalize = StringsKt.capitalize(StringsKt.replace$default(initials == null ? "" : initials, "#", "", false, 4, (Object) null));
        int starred = sdkContact.getStarred();
        Integer keyword = sdkContact.getKeyword();
        net.one97.paytm.referral.model.W7Cnq5 w7Cnq5 = new net.one97.paytm.referral.model.W7Cnq5(name, phone, photoUri, strCapitalize, "", starred, keyword != null ? keyword.intValue() : 0, sdkContact.getHasWhatsapp(), sdkContact.getSanitisedNumber());
        Pair pairZDWsfFRp = Yc.W7Cnq5.zDWsfFRp(sdkContact.getName());
        w7Cnq5.eTQUrp(((Number) pairZDWsfFRp.getFirst()).intValue());
        w7Cnq5.egsKh(((Number) pairZDWsfFRp.getSecond()).intValue());
        if (w7Cnq5.yxejkub() == 1) {
            vZ7b2(this, "Favorite", 0, 2, null);
        }
        if (w7Cnq5.zPJpxWz().size() == 0 && !Intrinsics.areEqual("", roOlr(mapKey))) {
            w7Cnq5.zPJpxWz().add(roOlr(mapKey));
            vZ7b2(this, roOlr(mapKey), 0, 2, null);
        }
        if (this.isMultiReferralScreen) {
            mO2eijT(sdkContact, w7Cnq5);
        }
        aJzbOa5L(mapKey, w7Cnq5);
        return w7Cnq5;
    }

    public final void dalcauvV(List contactModels, ArrayList referees) {
        Iterator it2 = contactModels.iterator();
        while (it2.hasNext()) {
            ContactModel contactModel = (ContactModel) it2.next();
            Iterator it3 = referees.iterator();
            while (it3.hasNext()) {
                U080F u080f = (U080F) it3.next();
                String referee_mobile_number = u080f.getReferee_mobile_number();
                if (referee_mobile_number != null && referee_mobile_number.length() != 0) {
                    String phone = contactModel.getPhone();
                    String referee_mobile_number2 = u080f.getReferee_mobile_number();
                    Intrinsics.checkNotNull(referee_mobile_number2);
                    if (StringsKt.contains((CharSequence) phone, (CharSequence) referee_mobile_number2, true)) {
                        t6NhO2(contactModel, u080f);
                    }
                }
            }
        }
    }

    public final void e6rmnLZn() {
        net.one97.paytm.referral.model.MY3jR mY3jR;
        String strKwniG = kwniG();
        if (this.campaignPosition != 0) {
            this.repository.eLbhX59K(strKwniG).observeForever(new XbU7b());
            return;
        }
        HashMap mapAVvcBYIN = aVvcBYIN();
        if (mapAVvcBYIN == null || (mY3jR = (net.one97.paytm.referral.model.MY3jR) mapAVvcBYIN.get(kwniG())) == null) {
            return;
        }
        net.one97.paytm.referral.model.JQAVH jqavh = new net.one97.paytm.referral.model.JQAVH();
        net.one97.paytm.referral.model.HicDZW hicDZW = new net.one97.paytm.referral.model.HicDZW();
        hicDZW.setShortUrl(mY3jR.getShortUrl());
        hicDZW.setLink(mY3jR.getLink());
        jqavh.setData(hicDZW);
        this.otherCampaignLink.postValue(jqavh);
    }

    public final int eGN7m5() {
        AXWzg4r data;
        ArrayList<net.one97.paytm.referral.model.LNd998w> campaigns;
        net.one97.paytm.referral.model.LNd998w lNd998w;
        JmXmcSi jmXmcSi = (JmXmcSi) this.referralData.getValue();
        if (jmXmcSi == null || (data = jmXmcSi.getData()) == null || (campaigns = data.getCampaigns()) == null || (lNd998w = campaigns.get(this.campaignPosition)) == null) {
            return 0;
        }
        return lNd998w.getId();
    }

    /* JADX INFO: renamed from: eeGvX4e, reason: from getter */
    public final int getCampaignPosition() {
        return this.campaignPosition;
    }

    public final void eeLOeo0r(p720xm.MY3jR result) {
        NetworkCustomError networkCustomErrorAXYSYCVY = result.aXYSYCVY();
        if (networkCustomErrorAXYSYCVY != null) {
            this.noCampaignReason = "network error";
            this.networkCustomErrorCode.postValue(networkCustomErrorAXYSYCVY);
        } else {
            this.noCampaignReason = "unexceptional error";
            this.campaignStatus.postValue(201);
        }
    }

    public final AAnYcst eexffCIX() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        Iterator it2 = this.listOfAllContacts.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            net.one97.paytm.referral.model.W7Cnq5 w7Cnq5 = (net.one97.paytm.referral.model.W7Cnq5) next;
            if (!this.isWhatsAppInstalled) {
                w7Cnq5.z3luKc(0);
            }
            if (w7Cnq5.q1ORKN() == 1 && w7Cnq5.yxejkub() == 1 && w7Cnq5.mTWLV() == 1) {
                arrayList6.add(w7Cnq5);
                it2.remove();
            } else if (w7Cnq5.q1ORKN() == 1 && w7Cnq5.yxejkub() == 1) {
                arrayList5.add(w7Cnq5);
                it2.remove();
            } else if (w7Cnq5.q1ORKN() == 1 && w7Cnq5.mTWLV() == 1) {
                arrayList3.add(w7Cnq5);
                it2.remove();
            } else if (w7Cnq5.q1ORKN() == 1) {
                arrayList.add(w7Cnq5);
                it2.remove();
            } else if (w7Cnq5.yxejkub() == 1 && w7Cnq5.q1ORKN() == 0) {
                arrayList4.add(w7Cnq5);
                it2.remove();
            } else if (w7Cnq5.q1ORKN() == 0 && w7Cnq5.mTWLV() == 1) {
                arrayList2.add(w7Cnq5);
                it2.remove();
            }
        }
        return new AAnYcst(arrayList, arrayList3, arrayList6, arrayList4, arrayList5, arrayList2);
    }

    public final RkdvoZ ewis9() {
        ArrayList<XR9Xco> referral_status_types;
        RkdvoZ rkdvoZ = this.referralsInfo;
        if (rkdvoZ != null) {
            return rkdvoZ;
        }
        AXWzg4r aXWzg4rMVdmkF = mVdmkF();
        RkdvoZ referrals_info = aXWzg4rMVdmkF != null ? aXWzg4rMVdmkF.getReferrals_info() : null;
        if (referrals_info == null) {
            return null;
        }
        RkdvoZ rkdvoZ2 = new RkdvoZ();
        this.referralsInfo = rkdvoZ2;
        rkdvoZ2.setActive_referrals_status(referrals_info.getActive_referrals_status());
        RkdvoZ rkdvoZ3 = this.referralsInfo;
        if (rkdvoZ3 != null) {
            rkdvoZ3.setReferral_status_types(new ArrayList<>());
        }
        ArrayList<XR9Xco> referral_status_types2 = referrals_info.getReferral_status_types();
        if (referral_status_types2 != null) {
            for (XR9Xco xR9Xco : referral_status_types2) {
                RkdvoZ rkdvoZ4 = this.referralsInfo;
                if (rkdvoZ4 != null && (referral_status_types = rkdvoZ4.getReferral_status_types()) != null) {
                    referral_status_types.add(xR9Xco);
                }
            }
        }
        return this.referralsInfo;
    }

    public final String f65E22u(String phone) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        String numberToE164 = PhoneNumberUtils.formatNumberToE164(phone, "IN");
        if (numberToE164 != null) {
            phone = numberToE164;
        }
        if (phone.length() == 10) {
            return "+91" + phone;
        }
        if (!StringsKt.startsWith(phone, "0", true)) {
            return phone;
        }
        return "+91" + StringsKt.drop(phone, 0);
    }

    public final ArrayList fxjjp3L(ProfileWithMultipleQueryData contactProfile) {
        HashMap<String, List<ContactModel>> contactHashMap;
        ArrayList arrayList = new ArrayList();
        if (contactProfile != null && (contactHashMap = contactProfile.getContactHashMap()) != null) {
            for (Map.Entry<String, List<ContactModel>> entry : contactHashMap.entrySet()) {
                List<ContactModel> value = entry.getValue();
                if (value != null) {
                    for (ContactModel contactModel : value) {
                        if (!this.contactIndexList.contains(contactModel.getPhone())) {
                            this.contactIndexList.add(contactModel.getPhone());
                            arrayList.add(dQccS3(contactModel, entry.getKey()));
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: gQqCm, reason: from getter */
    public final boolean getIsWhatsAppInstalled() {
        return this.isWhatsAppInstalled;
    }

    public final boolean gSaZIdj() {
        LksRT6 referral_code_info;
        AXWzg4r aXWzg4rMVdmkF = mVdmkF();
        if (aXWzg4rMVdmkF == null || (referral_code_info = aXWzg4rMVdmkF.getReferral_code_info()) == null) {
            return false;
        }
        return referral_code_info.isCodeEditable();
    }

    public final String gUh8W(net.one97.paytm.referral.model.AAnYcst bonusDetail, String cashbackText, String pointsText) {
        Intrinsics.checkNotNullParameter(bonusDetail, "bonusDetail");
        Intrinsics.checkNotNullParameter(cashbackText, "cashbackText");
        Intrinsics.checkNotNullParameter(pointsText, "pointsText");
        if (bonusDetail.getTotal_bonus() == 0) {
            return "";
        }
        if (!Intrinsics.areEqual(bonusDetail.getRedemption_type(), "cashback")) {
            return p682wc.LNd998w.eszJ2B0a(bonusDetail.getTotal_bonus()) + " " + pointsText;
        }
        return "₹" + p682wc.LNd998w.eszJ2B0a(bonusDetail.getTotal_bonus()) + " " + cashbackText;
    }

    /* JADX INFO: renamed from: hLnhOuCL, reason: from getter */
    public final int getONLY_NUMBERS_ERROR() {
        return this.ONLY_NUMBERS_ERROR;
    }

    public final void hOufK(List comsKeywordsList) {
        Intrinsics.checkNotNullParameter(comsKeywordsList, "comsKeywordsList");
        ContactsProvider.fetchContactsWithMultipleQueries$default(ContactsProvider.INSTANCE, (ContactWithMultipleQueryCallback) this, jcL6PiUV(), CJRCommonNetworkCall.VerticalId.CASHBACK, false, comsKeywordsList, 0, 0, 96, (Object) null);
    }

    public final void hk3cm(net.one97.paytm.referral.model.W7Cnq5 contactData) {
        Intrinsics.checkNotNullParameter(contactData, "contactData");
        ArrayList arrayListOyaOvpOs = contactData.oyaOvpOs();
        if (arrayListOyaOvpOs == null || arrayListOyaOvpOs.isEmpty()) {
            ArrayList<String> arrayListIvfTYNl = contactData.ivfTYNl();
            Intrinsics.checkNotNullExpressionValue(arrayListIvfTYNl, "getCategoryIds(...)");
            for (String str : arrayListIvfTYNl) {
                for (Jg4Z0Io9 jg4Z0Io9 : this.listOfOfferTags) {
                    if (Intrinsics.areEqual(str, jg4Z0Io9.osx7Pl0E())) {
                        Jg4Z0Io9 jg4Z0Io10 = new Jg4Z0Io9();
                        jg4Z0Io10.q1ORKN(jg4Z0Io9.zDWsfFRp());
                        jg4Z0Io10.qLLw0g(jg4Z0Io9.eLbhX59K());
                        jg4Z0Io10.rjljd6i(jg4Z0Io9.eszJ2B0a());
                        jg4Z0Io10.uYRSwDm(jg4Z0Io9.dUI84());
                        jg4Z0Io10.zPJpxWz(jg4Z0Io9.aXYSYCVY());
                        jg4Z0Io10.uTIfLNK0(jg4Z0Io9.ivfTYNl());
                        jg4Z0Io10.yxejkub(jg4Z0Io9.oZ7qYn());
                        contactData.oyaOvpOs().add(jg4Z0Io10);
                    }
                }
            }
            ArrayList arrayListOyaOvpOs2 = contactData.oyaOvpOs();
            contactData.fk0tr(!(arrayListOyaOvpOs2 == null || arrayListOyaOvpOs2.isEmpty()));
        }
    }

    public final void hvhb3() {
        AXWzg4r aXWzg4rMVdmkF;
        ArrayList<net.one97.paytm.referral.model.AAnYcst> bonus_detail;
        net.one97.paytm.referral.model.AAnYcst aAnYcst;
        ArrayList<U080F> referee_info;
        AXWzg4r aXWzg4rMVdmkF2 = mVdmkF();
        ArrayList<net.one97.paytm.referral.model.AAnYcst> bonus_detail2 = aXWzg4rMVdmkF2 != null ? aXWzg4rMVdmkF2.getBonus_detail() : null;
        if (bonus_detail2 == null || bonus_detail2.isEmpty() || (aXWzg4rMVdmkF = mVdmkF()) == null || (bonus_detail = aXWzg4rMVdmkF.getBonus_detail()) == null || (aAnYcst = bonus_detail.get(0)) == null || (referee_info = aAnYcst.getReferee_info()) == null) {
            return;
        }
        qIyFhFZs(referee_info);
    }

    public final void i79wcYC(boolean z10) {
        this.isWhatsAppInstalled = z10;
    }

    public final void i8UtiT(String filterName, int position) {
        Intrinsics.checkNotNullParameter(filterName, "filterName");
        if (this.filterList.contains(filterName)) {
            return;
        }
        if (position == -1) {
            this.filterList.add(filterName);
        } else {
            this.filterList.add(position, filterName);
        }
    }

    /* JADX INFO: renamed from: iu8f9oI, reason: from getter */
    public final boolean getIsMultiReferralScreen() {
        return this.isMultiReferralScreen;
    }

    /* JADX INFO: renamed from: j7Fl83, reason: from getter */
    public final AfGFIA getEventObservable() {
        return this.eventObservable;
    }

    public final String jG8vLKI() {
        ArrayList<net.one97.paytm.referral.model.LNd998w> campaigns;
        net.one97.paytm.referral.model.LNd998w lNd998w;
        net.one97.paytm.referral.model.RFQ3AA8 campaignInnerReferralData;
        String referralImageUrl;
        AXWzg4r aXWzg4rMVdmkF = mVdmkF();
        return (aXWzg4rMVdmkF == null || (campaigns = aXWzg4rMVdmkF.getCampaigns()) == null || (lNd998w = campaigns.get(this.campaignPosition)) == null || (campaignInnerReferralData = lNd998w.getCampaignInnerReferralData()) == null || (referralImageUrl = campaignInnerReferralData.getReferralImageUrl()) == null) ? "" : referralImageUrl;
    }

    public final void jHZuq(String inputQuery, boolean isCustomContactRequired) {
        puVo4fuE(this.filteredListOfContact, wbdsoq());
        if (this.filteredListOfContact.isEmpty() && this.progressContactData.aXYSYCVY() == 100 && !Intrinsics.areEqual(this.searchQuery, "")) {
            vOPeUOp(isCustomContactRequired);
        } else {
            this.isCustomContact = false;
        }
    }

    public final void jU0WYe(String filterName, int indexToMove) {
        Intrinsics.checkNotNullParameter(filterName, "filterName");
        int i10 = 0;
        int i11 = -1;
        for (Object obj : this.filterList) {
            int i12 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual((String) obj, filterName)) {
                i11 = i10;
            }
            i10 = i12;
        }
        if (i11 != -1 && indexToMove < this.filterList.size()) {
            Object objRemove = this.filterList.remove(i11);
            Intrinsics.checkNotNullExpressionValue(objRemove, "removeAt(...)");
            this.filterList.add(indexToMove, (String) objRemove);
        }
        Iterator it2 = this.filterList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str = (String) next;
            if (Intrinsics.areEqual(str, SFMiYa.YOUR_ORDERS_ALL_LIST)) {
            } else if (Intrinsics.areEqual(str, "Favorite")) {
                ArrayList arrayList = new ArrayList();
                for (net.one97.paytm.referral.model.W7Cnq5 w7Cnq5 : this.listOfAllContacts) {
                    if (w7Cnq5.yxejkub() == 1) {
                        arrayList.add(w7Cnq5);
                    }
                }
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (net.one97.paytm.referral.model.W7Cnq5 w7Cnq6 : this.listOfAllContacts) {
                    if (w7Cnq6.zPJpxWz().contains(str)) {
                        arrayList2.add(w7Cnq6);
                    }
                }
            }
        }
    }

    public final void jbLylZb7() {
        AAnYcst aAnYcstEexffCIX = eexffCIX();
        this.favoriteListSize = aAnYcstEexffCIX.aXYSYCVY().size();
        bx8pGa(aAnYcstEexffCIX);
        if (this.isMultiReferralScreen) {
            jeZdGEk();
        }
    }

    public final String jcL6PiUV() {
        String json;
        ArrayList arrayListZqwV0 = zqwV0();
        return (arrayListZqwV0 == null || (json = new Gson().toJson(arrayListZqwV0)) == null) ? "" : json;
    }

    public final void jeZdGEk() {
        Iterator it2 = this.listOfAllContacts.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            net.one97.paytm.referral.model.W7Cnq5 w7Cnq5 = (net.one97.paytm.referral.model.W7Cnq5) next;
            if (i10 < Tp.N1vNRFSd.eszJ2B0a.r1Qlf() && w7Cnq5.qLLw0g()) {
                w7Cnq5.d3penA(true);
                arrayList.add(w7Cnq5);
                it2.remove();
                i10++;
            }
        }
        this.listOfAllContacts.addAll(0, arrayList);
    }

    /* JADX INFO: renamed from: kD6QDVn, reason: from getter */
    public final AfGFIA getOtherCampaignLink() {
        return this.otherCampaignLink;
    }

    public final void kHUok5hr(JmXmcSi referralMain, boolean isRfDashboardGoldVisible) {
        this.referralData.setValue(referralMain);
        m8rcW6(isRfDashboardGoldVisible);
        AXWzg4r aXWzg4rMVdmkF = mVdmkF();
        if (aXWzg4rMVdmkF == null) {
            this.noCampaignReason = "referral data null";
            this.campaignStatus.postValue(201);
            return;
        }
        ArrayList<net.one97.paytm.referral.model.LNd998w> campaigns = aXWzg4rMVdmkF.getCampaigns();
        if (campaigns == null || campaigns.isEmpty()) {
            this.noCampaignReason = "campaign list empty";
            this.campaignStatus.postValue(201);
            return;
        }
        this.campaignPosition = 0;
        ArrayList arrayListZqwV0 = zqwV0();
        if (arrayListZqwV0 == null || arrayListZqwV0.isEmpty()) {
            this.noCampaignReason = "campaign exist but coms expression is null or empty";
            this.campaignStatus.postValue(201);
        } else {
            hvhb3();
            this.campaignStatus.postValue(200);
        }
    }

    public final net.one97.paytm.referral.model.LNd998w kYt7w() {
        ArrayList<net.one97.paytm.referral.model.LNd998w> campaigns;
        AXWzg4r aXWzg4rMVdmkF = mVdmkF();
        if (aXWzg4rMVdmkF == null || (campaigns = aXWzg4rMVdmkF.getCampaigns()) == null) {
            return null;
        }
        return campaigns.get(this.campaignPosition);
    }

    public final String kwniG() {
        AXWzg4r data;
        ArrayList<net.one97.paytm.referral.model.LNd998w> campaigns;
        net.one97.paytm.referral.model.LNd998w lNd998w;
        String campaign;
        JmXmcSi jmXmcSi = (JmXmcSi) this.referralData.getValue();
        return (jmXmcSi == null || (data = jmXmcSi.getData()) == null || (campaigns = data.getCampaigns()) == null || (lNd998w = campaigns.get(this.campaignPosition)) == null || (campaign = lNd998w.getCampaign()) == null) ? "" : campaign;
    }

    public final String l7N8t(boolean isMc, String defaultMessage) {
        String deepLinkText;
        String strReplace;
        AXWzg4r data;
        ArrayList<net.one97.paytm.referral.model.LNd998w> campaigns;
        net.one97.paytm.referral.model.LNd998w lNd998w;
        net.one97.paytm.referral.model.RFQ3AA8 campaignInnerReferralData;
        Intrinsics.checkNotNullParameter(defaultMessage, "defaultMessage");
        JmXmcSi jmXmcSi = (JmXmcSi) this.referralData.getValue();
        if (jmXmcSi == null || (data = jmXmcSi.getData()) == null || (campaigns = data.getCampaigns()) == null || (lNd998w = campaigns.get(this.campaignPosition)) == null || (campaignInnerReferralData = lNd998w.getCampaignInnerReferralData()) == null || (deepLinkText = campaignInnerReferralData.getDeepLinkText()) == null) {
            deepLinkText = defaultMessage;
        }
        if (deepLinkText.length() == 0) {
            deepLinkText = defaultMessage;
        }
        CommonUtility commonUtility = CommonUtility.eszJ2B0a;
        if (commonUtility.wZvYQ()) {
            if (StringsKt.contains$default((CharSequence) deepLinkText, (CharSequence) CJRConstants.INVITE_LINK, false, 2, (Object) null)) {
                String strReplace2 = StringsKt.replace(deepLinkText, CJRConstants.INVITE_LINK, commonUtility.osx7Pl0E(xh7Miikf(), isMc), false);
                String strRJf1uA1G = rJf1uA1G();
                if (strRJf1uA1G == null) {
                    strRJf1uA1G = "";
                }
                strReplace = StringsKt.replace(strReplace2, "INVITE_CODE", strRJf1uA1G, false);
            } else {
                strReplace = deepLinkText + " " + commonUtility.osx7Pl0E(xh7Miikf(), isMc);
            }
        } else if (deepLinkText.length() != 0 && StringsKt.contains$default((CharSequence) deepLinkText, (CharSequence) CJRConstants.INVITE_LINK, false, 2, (Object) null)) {
            strReplace = StringsKt.replace(deepLinkText, CJRConstants.INVITE_LINK, xh7Miikf(), false);
        } else {
            strReplace = deepLinkText + " " + xh7Miikf();
        }
        String strReplace$default = strReplace;
        if (StringsKt.contains$default((CharSequence) strReplace$default, (CharSequence) "%referralCode", false, 2, (Object) null)) {
            strReplace$default = StringsKt.replace$default(strReplace$default, "%referralCode", rJf1uA1G(), false, 4, (Object) null);
        }
        return strReplace$default == null ? "" : strReplace$default;
    }

    public final boolean lAA5v0F(char c10) {
        if ('a' > c10 || c10 >= '{') {
            return 'A' <= c10 && c10 < '[';
        }
        return true;
    }

    public final void lJEvO(ArrayList referees) {
        Iterator it2 = referees.iterator();
        while (it2.hasNext()) {
            U080F u080f = (U080F) it2.next();
            String display_name_initial = u080f.getDisplay_name_initial();
            if (display_name_initial == null || StringsKt.isBlank(display_name_initial)) {
                u080f.setDisplay_name_initial(m9CVKvQy(u080f.getDisplay_name()));
            }
        }
    }

    public final int lLajV96G(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        if (StringsKt.trim((CharSequence) code).toString().length() == 0) {
            return this.BLANK_CODE;
        }
        if (code.length() == 10 && new Regex("[0-9]+").matches(code)) {
            return this.ONLY_NUMBERS_ERROR;
        }
        return (code.length() < 5 || code.length() > 20) ? this.LENGTH_ERROR : this.VALID_CODE;
    }

    public final void lOS5q(String newReferralCode) {
        Intrinsics.checkNotNullParameter(newReferralCode, "newReferralCode");
        yTRok27e(newReferralCode);
        this.referralCodeMutableLiveData.postValue(newReferralCode);
    }

    public final void lRish(net.one97.paytm.referral.model.W7Cnq5 contact) {
        contact.mK94T(0);
        contact.gA0EO(0);
        contact.eImdmIyv(0);
        contact.jdF33N(0);
        contact.c1pvtY(0);
        contact.wtGiK9b(0);
    }

    /* JADX INFO: renamed from: lfkSI, reason: from getter */
    public final ArrayList getFilteredListOfContact() {
        return this.filteredListOfContact;
    }

    public final void m8rcW6(boolean isRfDashboardGoldVisible) {
        ArrayList<net.one97.paytm.referral.model.AAnYcst> arrayList;
        String redemption_type;
        AXWzg4r aXWzg4rMVdmkF = mVdmkF();
        ArrayList<net.one97.paytm.referral.model.AAnYcst> bonus_detail = aXWzg4rMVdmkF != null ? aXWzg4rMVdmkF.getBonus_detail() : null;
        if (bonus_detail == null || bonus_detail.isEmpty()) {
            return;
        }
        this.displayBonusDataList.clear();
        AXWzg4r aXWzg4rMVdmkF2 = mVdmkF();
        if (aXWzg4rMVdmkF2 == null || (arrayList = aXWzg4rMVdmkF2.getBonus_detail()) == null) {
            arrayList = new ArrayList<>();
        }
        Iterator<net.one97.paytm.referral.model.AAnYcst> it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        net.one97.paytm.referral.model.AAnYcst aAnYcst = null;
        net.one97.paytm.referral.model.AAnYcst aAnYcst2 = null;
        net.one97.paytm.referral.model.AAnYcst aAnYcst3 = null;
        while (it2.hasNext()) {
            net.one97.paytm.referral.model.AAnYcst next = it2.next();
            if (next.getTotal_bonus() > 0 && (redemption_type = next.getRedemption_type()) != null) {
                int iHashCode = redemption_type.hashCode();
                if (iHashCode != -1281892446) {
                    if (iHashCode != 24489626) {
                        if (iHashCode == 94839810 && redemption_type.equals("coins")) {
                            aAnYcst2 = next;
                        }
                    } else if (redemption_type.equals("cashback")) {
                        aAnYcst3 = next;
                    }
                } else if (redemption_type.equals("goldcoins")) {
                    aAnYcst = next;
                }
            }
        }
        net.one97.paytm.referral.model.AAnYcst aAnYcst4 = isRfDashboardGoldVisible ? aAnYcst : null;
        if (aAnYcst4 != null) {
            this.displayBonusDataList.add(aAnYcst4);
        } else if (aAnYcst2 != null) {
            this.displayBonusDataList.add(aAnYcst2);
        }
        if (aAnYcst3 != null) {
            this.displayBonusDataList.add(aAnYcst3);
        }
    }

    public final String m9CVKvQy(String name) {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            if (name != null) {
                int i10 = 1;
                for (String str : StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) name).toString(), new String[]{" "}, false, 0, 6, (Object) null)) {
                    if (!StringsKt.isBlank(str)) {
                        if (i10 == 3) {
                            String string = stringBuffer.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            String upperCase = string.toUpperCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                            return upperCase;
                        }
                        char[] charArray = StringsKt.trim((CharSequence) str).toString().toCharArray();
                        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
                        if (!(charArray.length == 0) && lAA5v0F(charArray[0])) {
                            stringBuffer.append(String.valueOf(charArray[0]));
                        }
                        i10++;
                    }
                }
                String string2 = stringBuffer.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                String upperCase2 = string2.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                return upperCase2;
            }
        } catch (Exception unused) {
        }
        return "";
    }

    public final boolean mHsPVeZ1(String inputNumber) {
        Intrinsics.checkNotNullParameter(inputNumber, "inputNumber");
        if (StringsKt.startsWith$default(inputNumber, "+91", false, 2, (Object) null)) {
            return new Regex("(^(\\+91)([6-9]{1}[0-9]{0,9}){0,1}$)").containsMatchIn(inputNumber);
        }
        if (StringsKt.startsWith$default(inputNumber, "+9", false, 2, (Object) null)) {
            return new Regex("^(\\+9)[1]{0,10}$").containsMatchIn(inputNumber);
        }
        if (StringsKt.startsWith$default(inputNumber, ku.XbU7b.ANY_NON_NULL_MARKER, false, 2, (Object) null)) {
            return new Regex("^(\\+)[9]{0,10}$").containsMatchIn(inputNumber);
        }
        return StringsKt.startsWith$default(inputNumber, "0", false, 2, (Object) null) ? new Regex("(^(0)([6-9]{1}[0-9]{0,9}){0,1}$)").containsMatchIn(inputNumber) : new Regex("^(?=6|7|8|9)[0-9]{0,10}$").containsMatchIn(inputNumber);
    }

    public final void mO2eijT(ContactModel sdkContact, net.one97.paytm.referral.model.W7Cnq5 contactData) {
        List listMTWLV = Tp.N1vNRFSd.eszJ2B0a.mTWLV();
        String[] categoriesId = sdkContact != null ? sdkContact.getCategoriesId() : null;
        if (categoriesId == null || categoriesId.length == 0) {
            contactData.ivfTYNl().addAll(listMTWLV);
        } else {
            ArrayList arrayListIvfTYNl = contactData.ivfTYNl();
            Intrinsics.checkNotNullExpressionValue(arrayListIvfTYNl, "getCategoryIds(...)");
            String[] categoriesId2 = sdkContact.getCategoriesId();
            Intrinsics.checkNotNull(categoriesId2);
            CollectionsKt.addAll(arrayListIvfTYNl, categoriesId2);
        }
        hk3cm(contactData);
        pYrsb(contactData);
        contactData.rJCQt16();
        ArrayList arrayListIvfTYNl2 = contactData.ivfTYNl();
        if (arrayListIvfTYNl2 != null) {
            CollectionsKt.joinToString$default(arrayListIvfTYNl2, ",", null, null, 0, null, null, 62, null);
        }
    }

    public final AXWzg4r mVdmkF() {
        JmXmcSi jmXmcSi = (JmXmcSi) this.referralData.getValue();
        if (jmXmcSi != null) {
            return jmXmcSi.getData();
        }
        return null;
    }

    public final void mVyDwN(String termsUrl) {
        Intrinsics.checkNotNullParameter(termsUrl, "termsUrl");
        this.repository.aXYSYCVY(termsUrl).observeForever(new W7Cnq5());
    }

    public final ArrayList mam7B() {
        if (this.listOfAllContacts.size() == 0) {
            return new ArrayList();
        }
        if (this.listOfAllContacts.size() >= 12) {
            List listSubList = this.listOfAllContacts.subList(0, 12);
            Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
            return new ArrayList(listSubList);
        }
        ArrayList arrayList = this.listOfAllContacts;
        List listSubList2 = arrayList.subList(0, arrayList.size());
        Intrinsics.checkNotNullExpressionValue(listSubList2, "subList(...)");
        return new ArrayList(listSubList2);
    }

    public final Object mbqfW(Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.eLbhX59K(), new N1vNRFSd(null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: mnnFu, reason: from getter */
    public final AfGFIA getComsKeywords() {
        return this.comsKeywords;
    }

    /* JADX INFO: renamed from: mpAwBV, reason: from getter */
    public final String getCurrentTag() {
        return this.currentTag;
    }

    public final String mtvoSHYx() {
        String string;
        HashMap<String, String> customKv;
        net.one97.paytm.referral.model.LNd998w lNd998wKYt7w = kYt7w();
        String str = (lNd998wKYt7w == null || (customKv = lNd998wKYt7w.getCustomKv()) == null) ? null : customKv.get("offer_value");
        if (str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null || string.length() <= 0) {
            return null;
        }
        return string;
    }

    /* JADX INFO: renamed from: nMgzJAb, reason: from getter */
    public final ArrayList getListOfAllContacts() {
        return this.listOfAllContacts;
    }

    public final void nTsRtF9(ArrayList currentBatchOfContacts, int progress) {
        if (progress != 100) {
            if (this.searchQuery.length() == 0) {
                this.filteredListOfContact.addAll(currentBatchOfContacts);
            } else {
                puVo4fuE(this.filteredListOfContact, currentBatchOfContacts);
            }
            this.progressContactData.eLbhX59K(this.filteredListOfContact);
            this.contactRefreshed.postValue(10);
            return;
        }
        jbLylZb7();
        rjEcYLh();
        Integer num = (Integer) this.contactRefreshed.getValue();
        if (num != null && 10 == num.intValue()) {
            if (this.searchQuery.length() == 0) {
                this.filteredListOfContact.clear();
                this.filteredListOfContact.addAll(this.listOfAllContacts);
            } else {
                puVo4fuE(this.filteredListOfContact, currentBatchOfContacts);
            }
        } else if (this.searchQuery.length() == 0) {
            this.filteredListOfContact.addAll(this.listOfAllContacts);
        } else {
            puVo4fuE(this.filteredListOfContact, this.listOfAllContacts);
        }
        this.progressContactData.eLbhX59K(this.filteredListOfContact);
        this.contactRefreshed.postValue(11);
        this.eventObservable.postValue(403);
    }

    public final ArrayList nuVNgEgU() {
        if (this.suffledSugesstionList.isEmpty()) {
            this.suffledSugesstionList.addAll(um2Aw());
        }
        ArrayList arrayList = this.suffledSugesstionList;
        if (arrayList == null || arrayList.isEmpty()) {
            return new ArrayList();
        }
        Object objRemove = this.suffledSugesstionList.remove(0);
        Intrinsics.checkNotNullExpressionValue(objRemove, "removeAt(...)");
        List listTakeLast = CollectionsKt.takeLast(um2Aw(), 9);
        Intrinsics.checkNotNull(listTakeLast, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.referral.model.ContactData>");
        ArrayList arrayList2 = (ArrayList) listTakeLast;
        arrayList2.add(9, (net.one97.paytm.referral.model.W7Cnq5) objRemove);
        return arrayList2;
    }

    /* JADX INFO: renamed from: o8XBpFs, reason: from getter */
    public final String getComJsonErrorString() {
        return this.comJsonErrorString;
    }

    @Override // com.paytm.contactsSdk.api.callback.ContactWithMultipleQueryCallback
    public void onContactBatchAvailable(ProfileWithMultipleQueryData contactProfile) {
        Object errorType;
        if (contactProfile != null) {
            contactProfile.getProgress();
        }
        if (contactProfile == null || (errorType = contactProfile.getErrorType()) == null) {
            errorType = "";
        }
        errorType.toString();
        if ((contactProfile != null ? contactProfile.getErrorType() : null) != null) {
            if ((contactProfile != null ? contactProfile.getErrorType() : null) != ContactsErrorType.NO_ERROR) {
                ziEMq(contactProfile);
                return;
            }
        }
        this.progressContactData.zDWsfFRp(contactProfile != null ? contactProfile.getProgress() : 0);
        ArrayList arrayListFxjjp3L = fxjjp3L(contactProfile);
        this.listOfAllContacts.addAll(arrayListFxjjp3L);
        nTsRtF9(arrayListFxjjp3L, contactProfile != null ? contactProfile.getProgress() : 0);
    }

    public final void ovlLw(String inputQuery, boolean isCustomContactRequired) {
        Integer num;
        Intrinsics.checkNotNullParameter(inputQuery, "inputQuery");
        this.searchQuery = inputQuery;
        this.filteredListOfContact.clear();
        if (Intrinsics.areEqual(inputQuery, "")) {
            dPwO8aR();
        } else {
            jHZuq(inputQuery, isCustomContactRequired);
        }
        this.progressContactData.eLbhX59K(this.filteredListOfContact);
        AfGFIA afGFIA = this.contactRefreshed;
        if (afGFIA == null || (num = (Integer) afGFIA.getValue()) == null) {
            return;
        }
        this.contactRefreshed.postValue(Integer.valueOf(num.intValue()));
    }

    public final void p5ixf7A() {
        if (this.listOfAllWhatsappContacts.size() < 10 || this.searchQuery.length() != 0) {
            return;
        }
        net.one97.paytm.referral.model.W7Cnq5 w7Cnq5 = new net.one97.paytm.referral.model.W7Cnq5("", "", "", "", "", 0, 0, 0, "");
        w7Cnq5.ceTXybVl(125);
        ArrayList arrayListEszJ2B0a = this.progressContactData.eszJ2B0a();
        Intrinsics.checkNotNullExpressionValue(arrayListEszJ2B0a, "getContactDataList(...)");
        net.one97.paytm.referral.model.W7Cnq5 w7Cnq6 = (net.one97.paytm.referral.model.W7Cnq5) CollectionsKt.getOrNull(arrayListEszJ2B0a, 6);
        if (w7Cnq6 == null || w7Cnq6.n84TFkA9() != 125) {
            this.progressContactData.eszJ2B0a().add(6, w7Cnq5);
        }
    }

    public final void p7HVIC(String url) {
        ArrayList<net.one97.paytm.referral.model.LNd998w> campaigns;
        net.one97.paytm.referral.model.LNd998w lNd998w;
        Intrinsics.checkNotNullParameter(url, "url");
        AXWzg4r aXWzg4rMVdmkF = mVdmkF();
        if (aXWzg4rMVdmkF == null || (campaigns = aXWzg4rMVdmkF.getCampaigns()) == null || (lNd998w = campaigns.get(this.campaignPosition)) == null) {
            return;
        }
        lNd998w.setGeneratedUrl(url);
    }

    /* JADX INFO: renamed from: p9kPGd, reason: from getter */
    public final AfGFIA getTAndCData() {
        return this.tAndCData;
    }

    /* JADX INFO: renamed from: pOWyalWZ, reason: from getter */
    public final AfGFIA getNetworkCustomErrorCode() {
        return this.networkCustomErrorCode;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void pYrsb(net.one97.paytm.referral.model.W7Cnq5 contactData) {
        String str;
        Intrinsics.checkNotNullParameter(contactData, "contactData");
        HashMap map = new HashMap();
        ArrayList arrayListOyaOvpOs = contactData.oyaOvpOs();
        Intrinsics.checkNotNullExpressionValue(arrayListOyaOvpOs, "getReferralOfferTags(...)");
        Iterator it2 = arrayListOyaOvpOs.iterator();
        while (true) {
            String strSubstring = "";
            if (!it2.hasNext()) {
                if (map.containsKey("cb")) {
                    String str2 = StringsKt.contains$default((CharSequence) "Win ", (CharSequence) "upto", false, 2, (Object) null) ? "" : "upto ";
                    str = "Win " + str2 + "₹" + map.get("cb") + " + ";
                } else {
                    str = "Win ";
                }
                if (map.containsKey("points")) {
                    String str3 = StringsKt.contains$default((CharSequence) str, (CharSequence) "upto", false, 2, (Object) null) ? "" : "upto ";
                    str = str + str3 + map.get("points") + " points + ";
                }
                if (map.containsKey("deals")) {
                    str = str + (Intrinsics.areEqual(str, "Win ") ? "exciting deals+ " : "deals + ");
                }
                if (!Intrinsics.areEqual(str, "Win ")) {
                    strSubstring = str.substring(0, str.length() - 2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
                contactData.myMyVU(strSubstring);
                return;
            }
            Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) it2.next();
            String strOZ7qYn = jg4Z0Io9.oZ7qYn();
            String lowerCase = (strOZ7qYn != null ? strOZ7qYn : "").toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            switch (lowerCase.hashCode()) {
                case -1152909989:
                    if (lowerCase.equals("cb+deals")) {
                        int iIntValue = ((Number) map.getOrDefault("cb", 0)).intValue();
                        String strIvfTYNl = jg4Z0Io9.ivfTYNl();
                        Intrinsics.checkNotNullExpressionValue(strIvfTYNl, "getName(...)");
                        map.put("cb", Integer.valueOf(iIntValue + vvJ24K(strIvfTYNl)));
                        map.put("deals", 0);
                    }
                    break;
                case -982754077:
                    if (lowerCase.equals("points")) {
                        int iIntValue2 = ((Number) map.getOrDefault("points", 0)).intValue();
                        String strIvfTYNl2 = jg4Z0Io9.ivfTYNl();
                        Intrinsics.checkNotNullExpressionValue(strIvfTYNl2, "getName(...)");
                        map.put("points", Integer.valueOf(iIntValue2 + vvJ24K(strIvfTYNl2)));
                    }
                    break;
                case -118564129:
                    if (lowerCase.equals("points+deals")) {
                        int iIntValue3 = ((Number) map.getOrDefault("points", 0)).intValue();
                        String strIvfTYNl3 = jg4Z0Io9.ivfTYNl();
                        Intrinsics.checkNotNullExpressionValue(strIvfTYNl3, "getName(...)");
                        map.put("points", Integer.valueOf(iIntValue3 + vvJ24K(strIvfTYNl3)));
                        map.put("deals", 0);
                    }
                    break;
                case 3167:
                    if (lowerCase.equals("cb")) {
                        int iIntValue4 = ((Number) map.getOrDefault("cb", 0)).intValue();
                        String strIvfTYNl4 = jg4Z0Io9.ivfTYNl();
                        Intrinsics.checkNotNullExpressionValue(strIvfTYNl4, "getName(...)");
                        map.put("cb", Integer.valueOf(iIntValue4 + vvJ24K(strIvfTYNl4)));
                    }
                    break;
                case 95457671:
                    if (lowerCase.equals("deals")) {
                        map.put("deals", 0);
                    }
                    break;
            }
        }
    }

    public final void puVo4fuE(ArrayList searchFilteredList, ArrayList searchListOfAllContacts) {
        Intrinsics.checkNotNullParameter(searchFilteredList, "searchFilteredList");
        Intrinsics.checkNotNullParameter(searchListOfAllContacts, "searchListOfAllContacts");
        Iterator it2 = searchListOfAllContacts.iterator();
        while (it2.hasNext()) {
            net.one97.paytm.referral.model.W7Cnq5 w7Cnq5 = (net.one97.paytm.referral.model.W7Cnq5) it2.next();
            if ((w7Cnq5 != null ? w7Cnq5.jAM6dcNA() : null) == null) {
                return;
            }
            if (vX83xAS8(w7Cnq5)) {
                zY0gbzI(w7Cnq5);
                searchFilteredList.add(w7Cnq5);
            } else {
                lRish(w7Cnq5);
            }
        }
    }

    public final void qIyFhFZs(ArrayList referees) {
        Intrinsics.checkNotNullParameter(referees, "referees");
        this.repository.eszJ2B0a(rOicYIrx(referees)).observeForever(new GU39Hcg(referees));
    }

    /* JADX INFO: renamed from: rFPiQv6, reason: from getter */
    public final ArrayList getFilterList() {
        return this.filterList;
    }

    public final void rGuJugJ(String tag, String group, boolean isFromDirectShare, boolean isMC, boolean isRfDashboardGoldVisible) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(group, "group");
        this.campaignStatus.postValue(202);
        this.repository.osx7Pl0E(tag, "ReferralLandingActivity", group, isMC).observeForever(new LNd998w(isFromDirectShare, isRfDashboardGoldVisible));
    }

    /* JADX INFO: renamed from: rJZoEBN, reason: from getter */
    public final int getBLANK_CODE() {
        return this.BLANK_CODE;
    }

    public final String rJf1uA1G() {
        LksRT6 referral_code_info;
        String code;
        AXWzg4r aXWzg4rMVdmkF = mVdmkF();
        return (aXWzg4rMVdmkF == null || (referral_code_info = aXWzg4rMVdmkF.getReferral_code_info()) == null || (code = referral_code_info.getCode()) == null) ? this.userMobileNo : code;
    }

    public final ArrayList rOicYIrx(ArrayList referees) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = referees.iterator();
        while (it2.hasNext()) {
            String referee_mobile_number = ((U080F) it2.next()).getReferee_mobile_number();
            if (referee_mobile_number == null) {
                referee_mobile_number = "";
            }
            arrayList.add(referee_mobile_number);
        }
        return arrayList;
    }

    public final void rjEcYLh() {
        this.listOfAllWhatsappContacts.clear();
        this.suffledSugesstionList.clear();
        for (net.one97.paytm.referral.model.W7Cnq5 w7Cnq5 : wbdsoq()) {
            if (w7Cnq5.q1ORKN() == 1) {
                this.listOfAllWhatsappContacts.add(w7Cnq5);
            }
        }
    }

    public final String roOlr(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ArrayList<net.one97.paytm.referral.model.N1vNRFSd> arrayListZqwV0 = zqwV0();
        if (arrayListZqwV0 != null) {
            for (net.one97.paytm.referral.model.N1vNRFSd n1vNRFSd : arrayListZqwV0) {
                if (Intrinsics.areEqual(n1vNRFSd.getTag(), tag)) {
                    String filterLabel = n1vNRFSd.getFilterLabel();
                    return filterLabel == null ? "" : filterLabel;
                }
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: sgsBv, reason: from getter */
    public final String getSearchQuery() {
        return this.searchQuery;
    }

    public final void sisiEl(p720xm.MY3jR result) {
        ArrayList<net.one97.paytm.referral.model.GU39Hcg> errors;
        String strValueOf = String.valueOf(result.eLbhX59K());
        JmXmcSi jmXmcSi = (JmXmcSi) result.eszJ2B0a();
        if (jmXmcSi != null && (errors = jmXmcSi.getErrors()) != null) {
            strValueOf = errors.toString();
        }
        this.noCampaignReason = "result data null " + ((Object) strValueOf);
        this.campaignStatus.postValue(201);
    }

    /* JADX INFO: renamed from: sjlceay, reason: from getter */
    public final Lx1jI getProgressContactData() {
        return this.progressContactData;
    }

    /* JADX INFO: renamed from: smw6jwGK, reason: from getter */
    public final AfGFIA getReferralCodeStatus() {
        return this.referralCodeStatus;
    }

    public final void t6NhO2(ContactModel contactModel, U080F referee) {
        String strM9CVKvQy;
        String name = contactModel.getName();
        if (name != null && !StringsKt.isBlank(name)) {
            referee.setDisplay_name(contactModel.getName());
            String initials = contactModel.getInitials();
            if (initials == null || initials.length() == 0) {
                strM9CVKvQy = m9CVKvQy(referee.getDisplay_name());
            } else {
                String initials2 = contactModel.getInitials();
                if (initials2 == null) {
                    initials2 = "";
                }
                strM9CVKvQy = StringsKt.capitalize(StringsKt.replace$default(initials2, "#", "", false, 4, (Object) null));
            }
            referee.setDisplay_name_initial(strM9CVKvQy);
        }
        String photoUri = contactModel.getPhotoUri();
        if (photoUri == null || StringsKt.isBlank(photoUri)) {
            return;
        }
        referee.setImage_url(contactModel.getPhotoUri());
    }

    public final void tsmgBj0M(String referralCode) {
        Intrinsics.checkNotNullParameter(referralCode, "referralCode");
        this.repository.oZ7qYn(referralCode).observeForever(new JQAVH());
    }

    /* JADX INFO: renamed from: uGNMI, reason: from getter */
    public final AfGFIA getCampaignStatus() {
        return this.campaignStatus;
    }

    /* JADX INFO: renamed from: uahdTd, reason: from getter */
    public final boolean getIsCustomContact() {
        return this.isCustomContact;
    }

    public final ArrayList um2Aw() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(CollectionsKt.shuffled(this.listOfAllWhatsappContacts));
        if (arrayList.isEmpty()) {
            arrayList.addAll(this.listOfAllWhatsappContacts);
        }
        return arrayList;
    }

    public final void vOPeUOp(boolean isCustomContactRequired) {
        if (!isCustomContactRequired) {
            this.isCustomContact = false;
            return;
        }
        if (!this.isCustomContact) {
            this.eventObservable.postValue(401);
        }
        if (bJqVw(this.searchQuery)) {
            this.eventObservable.postValue(402);
        }
        ArrayList arrayList = this.filteredListOfContact;
        String str = this.searchQuery;
        arrayList.add(new net.one97.paytm.referral.model.W7Cnq5(str, str, null, "", "", 0, 0, this.isWhatsAppInstalled ? 1 : 0, ""));
        this.isCustomContact = true;
    }

    public final boolean vX83xAS8(net.one97.paytm.referral.model.W7Cnq5 contact) {
        String strRJCQt16 = contact.rJCQt16();
        if (strRJCQt16 == null) {
            strRJCQt16 = "";
        }
        if (!StringsKt.contains((CharSequence) strRJCQt16, (CharSequence) this.searchQuery, true)) {
            String strBsO5Vo = contact.bsO5Vo();
            if (!StringsKt.contains$default((CharSequence) (strBsO5Vo != null ? strBsO5Vo : ""), (CharSequence) this.searchQuery, false, 2, (Object) null)) {
                String strOsx7Pl0E = contact.osx7Pl0E();
                Intrinsics.checkNotNullExpressionValue(strOsx7Pl0E, "getComsTag(...)");
                Locale locale = Locale.ROOT;
                String lowerCase = strOsx7Pl0E.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String lowerCase2 = this.searchQuery.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (!StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) lowerCase2, false, 2, (Object) null)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void vY04b(SanitizedResponseModel sfSanitizedResponse) {
        ArrayList<net.one97.paytm.referral.model.AAnYcst> arrayList;
        Intrinsics.checkNotNullParameter(sfSanitizedResponse, "sfSanitizedResponse");
        try {
            List<View> rvWidgets = sfSanitizedResponse.getRvWidgets();
            JSONObject jSONObject = null;
            if (rvWidgets != null) {
                for (View view : rvWidgets) {
                    if (StringsKt.equals("custom", view.getType(), true)) {
                        String string = view.getPropertiesMap().getString("deeplinkArray");
                        if (string == null) {
                            string = "";
                        }
                        jSONObject = new JSONObject(string);
                    }
                }
            }
            if (jSONObject == null || (arrayList = this.displayBonusDataList) == null) {
                return;
            }
            for (net.one97.paytm.referral.model.AAnYcst aAnYcst : arrayList) {
                String redemption_type = aAnYcst.getRedemption_type();
                if (redemption_type == null) {
                    redemption_type = "";
                }
                int iHashCode = redemption_type.hashCode();
                if (iHashCode != -1281892446) {
                    if (iHashCode != 24489626) {
                        if (iHashCode == 94839810 && redemption_type.equals("coins")) {
                            String string2 = jSONObject.getString("PAYTM_FIRST_COINS");
                            if (string2 == null) {
                                string2 = "";
                            }
                            aAnYcst.setDeeplink(string2);
                        } else {
                            aAnYcst.setDeeplink("");
                        }
                    } else if (redemption_type.equals("cashback")) {
                        String string3 = jSONObject.getString("CASHBACK");
                        if (string3 == null) {
                            string3 = "";
                        }
                        aAnYcst.setDeeplink(string3);
                    } else {
                        aAnYcst.setDeeplink("");
                    }
                } else if (redemption_type.equals("goldcoins")) {
                    String string4 = jSONObject.getString("PAYTM_GOLD_COINS");
                    if (string4 == null) {
                        string4 = "";
                    }
                    aAnYcst.setDeeplink(string4);
                } else {
                    aAnYcst.setDeeplink("");
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void vZVj6pRS(RkdvoZ referralsInfo) {
        Intrinsics.checkNotNullParameter(referralsInfo, "referralsInfo");
        this.referralsInfo = referralsInfo;
    }

    public final void vtWRdB6() {
        this.referralData = new AfGFIA();
        this.campaignStatus = new AfGFIA();
        this.networkCustomErrorCode = new AfGFIA();
        this.campaignPosition = 0;
        this.otherCampaignLink = new AfGFIA();
        this.searchQuery = "";
    }

    public final int vvJ24K(String stringVal) {
        try {
            return Integer.parseInt(stringVal);
        } catch (Exception unused) {
            return 0;
        }
    }

    public final ArrayList wbdsoq() {
        String str;
        HashMap map = this.filterMapContactList;
        if (map != null) {
            ArrayList arrayList = this.filterList;
            if (arrayList == null || (str = (String) CollectionsKt.getOrNull(arrayList, this.selectedFilter)) == null) {
                str = "";
            }
            ArrayList arrayList2 = (ArrayList) map.getOrDefault(str, this.listOfAllContacts);
            if (arrayList2 != null) {
                return arrayList2;
            }
        }
        return this.listOfAllContacts;
    }

    public final void x2wCHV(String mobile) {
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        this.userMobileNo = mobile;
    }

    public final boolean xaBTL6e() {
        return !Intrinsics.areEqual(xh7Miikf(), "");
    }

    public final String xh7Miikf() {
        String generatedUrl;
        ArrayList<net.one97.paytm.referral.model.LNd998w> campaigns;
        net.one97.paytm.referral.model.LNd998w lNd998w;
        CommonUtility commonUtility = CommonUtility.eszJ2B0a;
        AXWzg4r aXWzg4rMVdmkF = mVdmkF();
        if (aXWzg4rMVdmkF == null || (campaigns = aXWzg4rMVdmkF.getCampaigns()) == null || (lNd998w = campaigns.get(this.campaignPosition)) == null || (generatedUrl = lNd998w.getGeneratedUrl()) == null) {
            generatedUrl = "";
        }
        return commonUtility.dUI84(generatedUrl, Tp.N1vNRFSd.eszJ2B0a.tLvuDX9());
    }

    /* JADX INFO: renamed from: xtQACAHT, reason: from getter */
    public final ArrayList getDisplayBonusDataList() {
        return this.displayBonusDataList;
    }

    /* JADX INFO: renamed from: yFlnvGrD, reason: from getter */
    public final int getLENGTH_ERROR() {
        return this.LENGTH_ERROR;
    }

    public final void yTRok27e(String newReferralCode) {
        LksRT6 referral_code_info;
        Intrinsics.checkNotNullParameter(newReferralCode, "newReferralCode");
        AXWzg4r aXWzg4rMVdmkF = mVdmkF();
        if (aXWzg4rMVdmkF == null || (referral_code_info = aXWzg4rMVdmkF.getReferral_code_info()) == null) {
            return;
        }
        referral_code_info.setCode(newReferralCode);
    }

    /* JADX INFO: renamed from: ygu2r, reason: from getter */
    public final AfGFIA getContactRefreshed() {
        return this.contactRefreshed;
    }

    public final String ytuWpJ() {
        String string;
        HashMap<String, String> customKv;
        net.one97.paytm.referral.model.LNd998w lNd998wKYt7w = kYt7w();
        String str = (lNd998wKYt7w == null || (customKv = lNd998wKYt7w.getCustomKv()) == null) ? null : customKv.get("mov_value");
        if (str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null || string.length() <= 0) {
            return null;
        }
        return string;
    }

    /* JADX INFO: renamed from: ywA25jds, reason: from getter */
    public final int getFavoriteListSize() {
        return this.favoriteListSize;
    }

    public final void zY0gbzI(net.one97.paytm.referral.model.W7Cnq5 contact) {
        String strRJCQt16 = contact.rJCQt16();
        Intrinsics.checkNotNullExpressionValue(strRJCQt16, "getName(...)");
        if (StringsKt.contains((CharSequence) strRJCQt16, (CharSequence) this.searchQuery, true)) {
            String strRJCQt17 = contact.rJCQt16();
            Intrinsics.checkNotNullExpressionValue(strRJCQt17, "getName(...)");
            contact.mK94T(StringsKt.indexOf$default((CharSequence) strRJCQt17, this.searchQuery, 0, true, 2, (Object) null));
            contact.gA0EO(contact.eLbhX59K() + this.searchQuery.length());
        } else {
            contact.mK94T(0);
            contact.gA0EO(0);
        }
        String strBsO5Vo = contact.bsO5Vo();
        Intrinsics.checkNotNullExpressionValue(strBsO5Vo, "getSanitizedNumber(...)");
        if (StringsKt.contains((CharSequence) strBsO5Vo, (CharSequence) this.searchQuery, true)) {
            String strBsO5Vo2 = contact.bsO5Vo();
            Intrinsics.checkNotNullExpressionValue(strBsO5Vo2, "getSanitizedNumber(...)");
            contact.eImdmIyv(StringsKt.indexOf$default((CharSequence) strBsO5Vo2, this.searchQuery, 0, true, 2, (Object) null));
            contact.jdF33N(contact.aXYSYCVY() + this.searchQuery.length());
        } else {
            contact.eImdmIyv(0);
            contact.jdF33N(0);
        }
        String strOsx7Pl0E = contact.osx7Pl0E();
        Intrinsics.checkNotNullExpressionValue(strOsx7Pl0E, "getComsTag(...)");
        Locale locale = Locale.ROOT;
        String lowerCase = strOsx7Pl0E.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String lowerCase2 = this.searchQuery.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        if (!StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) lowerCase2, false, 2, (Object) null)) {
            contact.c1pvtY(0);
            contact.wtGiK9b(0);
        } else {
            String strOsx7Pl0E2 = contact.osx7Pl0E();
            Intrinsics.checkNotNullExpressionValue(strOsx7Pl0E2, "getComsTag(...)");
            contact.c1pvtY(StringsKt.indexOf$default((CharSequence) strOsx7Pl0E2, this.searchQuery, 0, true, 2, (Object) null));
            contact.wtGiK9b(contact.eszJ2B0a() + this.searchQuery.length());
        }
    }

    public final void ziEMq(ProfileWithMultipleQueryData contactProfile) {
        String string;
        ContactsErrorType errorType;
        this.progressContactData.zDWsfFRp(100);
        if (contactProfile == null || (errorType = contactProfile.getErrorType()) == null || (string = errorType.toString()) == null) {
            string = "";
        }
        this.comJsonErrorString = string;
        this.comsJsonErrorType.postValue(String.valueOf(contactProfile != null ? contactProfile.getErrorType() : null));
        this.contactRefreshed.postValue(11);
    }

    public final void znIff(int selectedIndex) {
        Integer num;
        if (selectedIndex >= this.filterList.size()) {
            this.filteredListOfContact.addAll(this.listOfAllContacts);
            return;
        }
        this.selectedFilter = selectedIndex;
        Object obj = this.filterList.get(selectedIndex);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        String str = (String) obj;
        this.filteredListOfContact.clear();
        if (Intrinsics.areEqual(str, SFMiYa.YOUR_ORDERS_ALL_LIST)) {
            this.filteredListOfContact.addAll(this.listOfAllContacts);
        }
        if (Intrinsics.areEqual(str, "Favorite")) {
            for (net.one97.paytm.referral.model.W7Cnq5 w7Cnq5 : this.listOfAllContacts) {
                if (w7Cnq5.yxejkub() == 1) {
                    this.filteredListOfContact.add(w7Cnq5);
                }
            }
        } else {
            for (net.one97.paytm.referral.model.W7Cnq5 w7Cnq6 : this.listOfAllContacts) {
                if (w7Cnq6.zPJpxWz().contains(str)) {
                    this.filteredListOfContact.add(w7Cnq6);
                }
            }
        }
        rjEcYLh();
        this.progressContactData.eLbhX59K(this.filteredListOfContact);
        AfGFIA afGFIA = this.contactRefreshed;
        if (afGFIA == null || (num = (Integer) afGFIA.getValue()) == null) {
            return;
        }
        this.contactRefreshed.postValue(Integer.valueOf(num.intValue()));
    }

    public final ArrayList zqwV0() {
        net.one97.paytm.referral.model.RFQ3AA8 campaignInnerReferralData;
        net.one97.paytm.referral.model.LNd998w lNd998wKYt7w = kYt7w();
        if (lNd998wKYt7w == null || (campaignInnerReferralData = lNd998wKYt7w.getCampaignInnerReferralData()) == null) {
            return null;
        }
        return campaignInnerReferralData.getComsInfo();
    }
}

package net.one97.paytm.nativesdk.orflow.promo;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.android.volley.VolleyError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeOrController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.Utils.Server;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.app.UpiPushCallbackListener;
import net.one97.paytm.nativesdk.app.UpiWalletCallbackListener;
import net.one97.paytm.nativesdk.app.VerifyPromoCallbackListener;
import net.one97.paytm.nativesdk.app.VerifyPromoResultListener;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.GroupedMerchantPayOption;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.TenuresForOrOffers;
import net.one97.paytm.nativesdk.common.model.VerticalFeeDisplayModel;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.Tenure;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;
import net.one97.paytm.nativesdk.interfaces.PromoSearchListener;
import net.one97.paytm.nativesdk.orflow.Utility;
import net.one97.paytm.nativesdk.orflow.interfaces.GAEventListener;
import net.one97.paytm.nativesdk.orflow.interfaces.OnPromoActivityDestroyListener;
import net.one97.paytm.nativesdk.orflow.promo.datasource.PromoSearchRepository;
import net.one97.paytm.nativesdk.orflow.promo.interfaces.UpiOnboardingResultListener;
import net.one97.paytm.nativesdk.orflow.promo.model.CJRPromoData;
import net.one97.paytm.nativesdk.orflow.promo.model.PromoPayOptionAdapterParam;
import net.one97.paytm.nativesdk.orflow.promo.model.Request;
import net.one97.paytm.nativesdk.orflow.promo.utils.PromoUtils;
import net.one97.paytm.nativesdk.orflow.promo.view.PromoOfferDetailSheet;
import net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionsBottomSheet;
import net.one97.paytm.nativesdk.orflow.promo.view.PromoSearchActivity;
import net.one97.paytm.nativesdk.orflow.promo.view.nb.PromoNetBankingSheet;
import net.one97.paytm.nativesdk.orflow.transaction.TransactionDialogListener;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u009e\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 Ú\u00012\u00020\u00012\u00020\u0002:\u0004Ú\u0001Û\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010|J\u0010\u0010\u0084\u0001\u001a\u00030\u0085\u00012\u0006\u0010{\u001a\u00020|J\u0011\u0010\u0086\u0001\u001a\u00030\u0085\u00012\u0007\u0010\u0087\u0001\u001a\u00020zJ\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010zJ/\u0010\u0089\u0001\u001a\u00030\u0085\u00012%\u0010\u008a\u0001\u001a \u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020g0\u008b\u0001j\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020g`\u008c\u0001J\b\u0010\u008d\u0001\u001a\u00030\u0085\u0001J\u0012\u0010\u008e\u0001\u001a\u00030\u0085\u00012\b\u0010\u0087\u0001\u001a\u00030\u008f\u0001JD\u0010\u0090\u0001\u001a\u00030\u0085\u00012\b\u0010\u0091\u0001\u001a\u00030\u0092\u00012\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0093\u0001\u001a\u00030\u0094\u00012\u0006\u0010\u0005\u001a\u00020\u0006JE\u0010\u0095\u0001\u001a\u00030\u0085\u00012\b\u0010\u0091\u0001\u001a\u00030\u0092\u00012\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000f2\u0007\u0010\u0096\u0001\u001a\u00020\r2\b\u0010\u0093\u0001\u001a\u00030\u0094\u00012\u0006\u0010\u0005\u001a\u00020\u0006J\u0015\u0010\u0097\u0001\u001a\u00030\u0085\u00012\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u000fH\u0016J\u0016\u0010\u0099\u0001\u001a\u00030\u0085\u00012\n\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u009b\u0001H\u0016J\u0012\u0010\u009c\u0001\u001a\u00030\u0085\u00012\b\u0010\u0091\u0001\u001a\u00030\u009d\u0001J2\u0010\u009e\u0001\u001a\u00030\u0085\u00012\t\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u000f2\b\u0010 \u0001\u001a\u00030¡\u00012\t\u0010¢\u0001\u001a\u0004\u0018\u00010gJ*\u0010£\u0001\u001a\u00030\u0085\u00012\u0017\u0010¤\u0001\u001a\u0012\u0012\u0004\u0012\u00020:0\nj\b\u0012\u0004\u0012\u00020:`\u000b2\u0007\u0010¥\u0001\u001a\u000201JP\u0010¦\u0001\u001a\u00030\u0085\u00012\b\u0010§\u0001\u001a\u00030¨\u00012\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020+2\n\u0010©\u0001\u001a\u0005\u0018\u00010ª\u00012\b\u0010\u0093\u0001\u001a\u00030\u0094\u00012\u0006\u0010\u0005\u001a\u00020\u0006J)\u0010«\u0001\u001a\u00030\u0085\u00012\b\u0010*\u001a\u0004\u0018\u00010+2\u0007\u0010¬\u0001\u001a\u00020L2\n\u0010©\u0001\u001a\u0005\u0018\u00010ª\u0001H\u0016J#\u0010\u00ad\u0001\u001a\u00030\u0085\u00012\b\u0010§\u0001\u001a\u00030¨\u00012\u0007\u0010®\u0001\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u000fJ\u0015\u0010¯\u0001\u001a\u00030\u0085\u00012\t\u0010°\u0001\u001a\u0004\u0018\u00010\u000fH\u0016J\u0015\u0010±\u0001\u001a\u00030\u0085\u00012\t\u0010°\u0001\u001a\u0004\u0018\u00010\u000fH\u0016J\u0016\u0010²\u0001\u001a\u00030\u0085\u00012\n\u0010\u009a\u0001\u001a\u0005\u0018\u00010³\u0001H\u0016J\u0010\u0010´\u0001\u001a\u00030\u0085\u00012\u0006\u0010o\u001a\u00020LJ*\u0010µ\u0001\u001a\u00030\u0085\u00012\n\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0092\u00012\u0014\u0010¶\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020g0·\u0001J#\u0010¸\u0001\u001a\u00030\u0085\u00012\b\u0010\u0091\u0001\u001a\u00030\u0092\u00012\u0007\u0010¹\u0001\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\u000fJ\u0012\u0010º\u0001\u001a\u0004\u0018\u00010:2\u0007\u0010»\u0001\u001a\u00020\u0016J\u0014\u0010¼\u0001\u001a\u00030\u0085\u00012\b\u0010\u0093\u0001\u001a\u00030\u0094\u0001H\u0002J\b\u0010½\u0001\u001a\u00030\u0085\u0001J\u0011\u0010¾\u0001\u001a\u00030\u0085\u00012\u0007\u0010¿\u0001\u001a\u00020\u0002J\u0011\u0010À\u0001\u001a\u00030\u0085\u00012\u0007\u0010\u0087\u0001\u001a\u00020\u0002J\u0011\u0010Á\u0001\u001a\u00030\u0085\u00012\u0007\u0010\u0087\u0001\u001a\u00020\u0001J\u0011\u0010Â\u0001\u001a\u00030\u0085\u00012\u0007\u0010\u0087\u0001\u001a\u00020\u0001J\u000b\u0010Ã\u0001\u001a\u0004\u0018\u00010\u000fH\u0002J\b\u0010Ä\u0001\u001a\u00030\u0085\u0001J\u001a\u0010Å\u0001\u001a\u00030\u0085\u00012\u0007\u0010Æ\u0001\u001a\u00020\u00022\u0007\u0010Ç\u0001\u001a\u00020\u0001J\u0014\u0010È\u0001\u001a\u00020L2\t\u0010¢\u0001\u001a\u0004\u0018\u00010gH\u0002J\u0006\u0010n\u001a\u00020LJ\u0011\u0010É\u0001\u001a\u00030\u0085\u00012\u0007\u0010Ê\u0001\u001a\u00020LJ\u0012\u0010Ë\u0001\u001a\u00030\u0085\u00012\b\u0010l\u001a\u0004\u0018\u00010mJ\n\u0010Ì\u0001\u001a\u0005\u0018\u00010Í\u0001J\u0019\u0010Î\u0001\u001a\u000b\u0012\u0005\u0012\u00030Ï\u0001\u0018\u00010]2\u0007\u0010Ð\u0001\u001a\u00020\u000fJ#\u0010Ñ\u0001\u001a\u000b\u0012\u0005\u0012\u00030Ï\u0001\u0018\u00010]2\u000f\u0010Ò\u0001\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010]H\u0002J\u0007\u0010Ó\u0001\u001a\u00020LJ\u0012\u0010Ô\u0001\u001a\u00030\u0085\u00012\b\u0010q\u001a\u0004\u0018\u00010rJ\t\u0010Õ\u0001\u001a\u0004\u0018\u00010rJ\u0007\u0010Ö\u0001\u001a\u00020LJ\u0018\u0010×\u0001\u001a\u00020L2\t\u0010Ø\u0001\u001a\u0004\u0018\u00010\u0016¢\u0006\u0003\u0010Ù\u0001R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00020\nj\b\u0012\u0004\u0012\u00020\u0002`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0012\"\u0004\b\u001d\u0010\u0014R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014R\u001c\u0010!\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0012\"\u0004\b#\u0010\u0014R\u001a\u0010$\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010\u001aR\u001a\u0010'\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0018\"\u0004\b)\u0010\u001aR\u001c\u0010*\u001a\u0004\u0018\u00010+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u00100\u001a\u0004\u0018\u000101X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u00106\u001a\u0004\u0018\u000101X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00103\"\u0004\b8\u00105R.\u00109\u001a\u0016\u0012\u0004\u0012\u00020:\u0018\u00010\nj\n\u0012\u0004\u0012\u00020:\u0018\u0001`\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R.\u0010?\u001a\u0016\u0012\u0004\u0012\u00020:\u0018\u00010\nj\n\u0012\u0004\u0012\u00020:\u0018\u0001`\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010<\"\u0004\bA\u0010>R\u001a\u0010B\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u0012\"\u0004\bD\u0010\u0014R\u001a\u0010E\u001a\u00020FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001a\u0010K\u001a\u00020LX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010M\"\u0004\bN\u0010OR\u001c\u0010P\u001a\u0004\u0018\u00010QX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u001c\u0010V\u001a\u0004\u0018\u00010WX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010\\\u001a\n\u0012\u0004\u0012\u00020^\u0018\u00010]X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u001c\u0010c\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010\u0012\"\u0004\be\u0010\u0014R\u001c\u0010f\u001a\u0004\u0018\u00010gX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u0010\u0010l\u001a\u0004\u0018\u00010mX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020LX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010o\u001a\u00020LX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010M\"\u0004\bp\u0010OR\u0010\u0010q\u001a\u0004\u0018\u00010rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010s\u001a\u0004\u0018\u00010tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\u0010\u0010y\u001a\u0004\u0018\u00010zX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010{\u001a\u0004\u0018\u00010|X\u0082\u000e¢\u0006\u0002\n\u0000R\u001f\u0010}\u001a\u0004\u0018\u00010~X\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006Ü\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/PromoHelper;", "Lnet/one97/paytm/nativesdk/app/VerifyPromoResultListener;", "Lnet/one97/paytm/nativesdk/interfaces/PromoSearchListener;", "<init>", "()V", "verifyPromoCallbackListener", "Lnet/one97/paytm/nativesdk/app/VerifyPromoCallbackListener;", "verifyPromoObservers", "Ljava/util/concurrent/CopyOnWriteArrayList;", "promoSearchObservers", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "promoSearchRequest", "Lnet/one97/paytm/nativesdk/orflow/promo/model/Request;", "promoSearchResponse", "", "mid", "getMid", "()Ljava/lang/String;", "setMid", "(Ljava/lang/String;)V", "amount", "", "getAmount", "()D", "setAmount", "(D)V", SDKConstants.KEY_SSO_TOKEN, "getSsoToken", "setSsoToken", "selectedPromoCode", "getSelectedPromoCode", "setSelectedPromoCode", "offerText", "getOfferText", "setOfferText", "instantDiscount", "getInstantDiscount", "setInstantDiscount", "paytmCashBack", "getPaytmCashBack", "setPaytmCashBack", "cjPayMethodResponse", "Lnet/one97/paytm/nativesdk/common/model/CJPayMethodResponse;", "getCjPayMethodResponse", "()Lnet/one97/paytm/nativesdk/common/model/CJPayMethodResponse;", "setCjPayMethodResponse", "(Lnet/one97/paytm/nativesdk/common/model/CJPayMethodResponse;)V", "selectedPaymentInstrument", "Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoPayOptionAdapterParam;", "getSelectedPaymentInstrument", "()Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoPayOptionAdapterParam;", "setSelectedPaymentInstrument", "(Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoPayOptionAdapterParam;)V", "paymentInstrumentBeforeApply", "getPaymentInstrumentBeforeApply", "setPaymentInstrumentBeforeApply", EMIConstants.PAYMENT_INTENT, "Lnet/one97/paytm/nativesdk/common/model/PaymentIntent;", "getPaymentIntent", "()Ljava/util/ArrayList;", "setPaymentIntent", "(Ljava/util/ArrayList;)V", "paymentIntentBeforeApply", "getPaymentIntentBeforeApply", "setPaymentIntentBeforeApply", "verticalName", "getVerticalName", "setVerticalName", "mServer", "Lnet/one97/paytm/nativesdk/Utils/Server;", "getMServer", "()Lnet/one97/paytm/nativesdk/Utils/Server;", "setMServer", "(Lnet/one97/paytm/nativesdk/Utils/Server;)V", "is8DigitBin", "", "()Z", "set8DigitBin", "(Z)V", "gaEventListener", "Lnet/one97/paytm/nativesdk/orflow/interfaces/GAEventListener;", "getGaEventListener", "()Lnet/one97/paytm/nativesdk/orflow/interfaces/GAEventListener;", "setGaEventListener", "(Lnet/one97/paytm/nativesdk/orflow/interfaces/GAEventListener;)V", "onPromoActivityDestroyListener", "Lnet/one97/paytm/nativesdk/orflow/interfaces/OnPromoActivityDestroyListener;", "getOnPromoActivityDestroyListener", "()Lnet/one97/paytm/nativesdk/orflow/interfaces/OnPromoActivityDestroyListener;", "setOnPromoActivityDestroyListener", "(Lnet/one97/paytm/nativesdk/orflow/interfaces/OnPromoActivityDestroyListener;)V", "freebieItems", "", "Lnet/one97/paytm/nativesdk/orflow/promo/model/CJRPromoData;", "getFreebieItems", "()Ljava/util/List;", "setFreebieItems", "(Ljava/util/List;)V", "bankOfferPromoCode", "getBankOfferPromoCode", "setBankOfferPromoCode", "paymentFilters", "", "getPaymentFilters", "()Ljava/lang/Object;", "setPaymentFilters", "(Ljava/lang/Object;)V", "transactionDialogListener", "Lnet/one97/paytm/nativesdk/orflow/transaction/TransactionDialogListener;", "isMultiItemEmiFlow", "isPromoApplied", "setPromoApplied", "platformFeeDetails", "Lnet/one97/paytm/nativesdk/common/model/VerticalFeeDisplayModel;", "orFlowUpiCallbackListener", "Lnet/one97/paytm/nativesdk/app/UpiPushCallbackListener;", "getOrFlowUpiCallbackListener", "()Lnet/one97/paytm/nativesdk/app/UpiPushCallbackListener;", "setOrFlowUpiCallbackListener", "(Lnet/one97/paytm/nativesdk/app/UpiPushCallbackListener;)V", "orFlowUpiWalletCallbackListener", "Lnet/one97/paytm/nativesdk/app/UpiWalletCallbackListener;", "orFlowOpenDeeplinkCommunicator", "Lnet/one97/paytm/nativesdk/orflow/promo/DeeplinkCommunicator;", "orFlowUpiOnboardingResultListener", "Lnet/one97/paytm/nativesdk/orflow/promo/interfaces/UpiOnboardingResultListener;", "getOrFlowUpiOnboardingResultListener", "()Lnet/one97/paytm/nativesdk/orflow/promo/interfaces/UpiOnboardingResultListener;", "setOrFlowUpiOnboardingResultListener", "(Lnet/one97/paytm/nativesdk/orflow/promo/interfaces/UpiOnboardingResultListener;)V", "getDeeplinkCommunicator", "setORFlowOpenDeeplinkCommunicator", "", "setOrFlowUpiWalletCallbackListener", "listener", "getOrFlowUpiWalletCallbackListener", "setGTMStringValues", "gtmValues", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "clearPaymentIntent", "clearPromo", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$ApplyAnotherOfferListener;", "startPromoSearchActivity", "context", "Landroid/content/Context;", "configuration", "Lnet/one97/paytm/nativesdk/orflow/promo/PromoHelper$Configuration;", "startPromoSearchActivityWithoutData", "request", "onPromoSearchSuccess", "responseJson", "onPromoSearchError", AddMoneyConstants.THIRD_PARTY_ERROR, "Lcom/android/volley/VolleyError;", "getAllPromo", "Landroid/app/Application;", "onPromoSelected", "promoCode", "manualPromoCode", "", "paymentFilter", "onPaymentModeSelected", "_paymentIntent", "selectedItem", "openPromoPayOptionsBottomSheet", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "responseParam", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$VerifyResponseData;", "onVerifyPromoSuccess", "isOfferApplied", "openPromoOfferDetailSheet", "promoText", "onVerifyPromoError", "errorMessage", "onNonPromoError", "onVerifyPromoNetworkError", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$ApiResponseError;", "onPromoSearchActivityDestroy", "performGAOperation", "eventMap", "", "sendScreenViewEvent", "screenName", "getUpdatedPaymentIntent", "updatedAmount", "setConfiguration", "setServer", "addPromoSearchObserver", "promoSearchListener", "removePromoSearchObserver", "addVerifyPromoObserver", "removeVerifyPromoObserver", "createUpiPspApps", "clearAllListeners", "clearListeners", "iPromoSearchObserver", "verifyPromoResultListener", "getIs8DigitBinRequired", "setMultiItemEmiFlow", "multiItemEmiFlow", "setTransactionDialogListener", "getTransactionSheetView", "Landroid/view/View;", "getValidOrOfferTenures", "Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Tenure;", SDKConstants.PAY_METHOD, "getPromoTenureObject", "tenuresMonths", "isPromoOnlyApplicableOnlyOnEMI", "setPlatformFeeDetails", "getPlatformFeeDetails", "isPlatformFeeApplicable", "isBalanceSufficient", SFConstants.UPI_LITE_BALANCE, "(Ljava/lang/Double;)Z", "Companion", "Configuration", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PromoHelper implements VerifyPromoResultListener, PromoSearchListener {
    private static PromoHelper INSTANCE;
    private double amount;
    private String bankOfferPromoCode;
    private CJPayMethodResponse cjPayMethodResponse;
    private List<? extends CJRPromoData> freebieItems;
    private GAEventListener gaEventListener;
    private double instantDiscount;
    private boolean is8DigitBin;
    private boolean isMultiItemEmiFlow;
    private boolean isPromoApplied;
    private Server mServer;
    private String mid;
    private String offerText;
    private OnPromoActivityDestroyListener onPromoActivityDestroyListener;
    private DeeplinkCommunicator orFlowOpenDeeplinkCommunicator;
    private UpiPushCallbackListener orFlowUpiCallbackListener;
    private UpiOnboardingResultListener orFlowUpiOnboardingResultListener;
    private UpiWalletCallbackListener orFlowUpiWalletCallbackListener;
    private Object paymentFilters;
    private PromoPayOptionAdapterParam paymentInstrumentBeforeApply;
    private ArrayList<PaymentIntent> paymentIntent;
    private ArrayList<PaymentIntent> paymentIntentBeforeApply;
    private double paytmCashBack;
    private VerticalFeeDisplayModel platformFeeDetails;
    private final ArrayList<PromoSearchListener> promoSearchObservers;
    private Request promoSearchRequest;
    private String promoSearchResponse;
    private PromoPayOptionAdapterParam selectedPaymentInstrument;
    private String selectedPromoCode;
    private String ssoToken;
    private TransactionDialogListener transactionDialogListener;
    private VerifyPromoCallbackListener verifyPromoCallbackListener;
    private final CopyOnWriteArrayList<VerifyPromoResultListener> verifyPromoObservers;
    private String verticalName;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0005H\u0007J\b\u0010\u0007\u001a\u00020\bH\u0007R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/PromoHelper$Companion;", "", "<init>", "()V", "INSTANCE", "Lnet/one97/paytm/nativesdk/orflow/promo/PromoHelper;", "getInstance", "clear", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void clear() {
            PromoHelper.INSTANCE = null;
        }

        public final PromoHelper getInstance() {
            if (PromoHelper.INSTANCE == null) {
                PromoHelper.INSTANCE = new PromoHelper(null);
            }
            PromoHelper promoHelper = PromoHelper.INSTANCE;
            Intrinsics.checkNotNull(promoHelper);
            return promoHelper;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0005J\b\u0010\f\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\r\u001a\u00020\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/PromoHelper$Configuration;", "", "<init>", "()V", "mServer", "Lnet/one97/paytm/nativesdk/Utils/Server;", "mVerticalName", "", "setVerticalName", "verticalName", "setServer", "server", "getServer", "getVerticalName", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Configuration {
        public static final int $stable = 8;
        private Server mServer = Server.PRODUCTION;
        private String mVerticalName = "";

        /* JADX INFO: renamed from: getServer, reason: from getter */
        public final Server getMServer() {
            return this.mServer;
        }

        /* JADX INFO: renamed from: getVerticalName, reason: from getter */
        public final String getMVerticalName() {
            return this.mVerticalName;
        }

        public final Configuration setServer(Server server) {
            Intrinsics.checkNotNullParameter(server, "server");
            this.mServer = server;
            return this;
        }

        public final Configuration setVerticalName(String verticalName) {
            Intrinsics.checkNotNullParameter(verticalName, "verticalName");
            this.mVerticalName = verticalName;
            return this;
        }
    }

    public /* synthetic */ PromoHelper(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final String createUpiPspApps() {
        return new JSONArray().toString();
    }

    private final boolean getIs8DigitBinRequired(Object paymentFilter) {
        if (paymentFilter == null) {
            return false;
        }
        try {
            if (paymentFilter instanceof JSONObject) {
                return ((JSONObject) paymentFilter).optBoolean("is8DigitBin");
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    private final List<Tenure> getPromoTenureObject(List<String> tenuresMonths) {
        ArrayList arrayList = new ArrayList();
        if (tenuresMonths != null) {
            Iterator<T> it2 = tenuresMonths.iterator();
            while (it2.hasNext()) {
                arrayList.add(new Tenure(null, SDKConstants.COFT_CONSENT_POP_UP_MONTH, Integer.valueOf(Integer.parseInt((String) it2.next()))));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    private final void setConfiguration(Configuration configuration) {
        Server mServer = configuration.getMServer();
        if (mServer != null) {
            this.mServer = mServer;
        }
        this.verticalName = configuration.getMVerticalName();
    }

    public final void addPromoSearchObserver(PromoSearchListener promoSearchListener) {
        Intrinsics.checkNotNullParameter(promoSearchListener, "promoSearchListener");
        if (this.promoSearchObservers.contains(promoSearchListener)) {
            return;
        }
        this.promoSearchObservers.listIterator().add(promoSearchListener);
    }

    public final void addVerifyPromoObserver(VerifyPromoResultListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.verifyPromoObservers.contains(listener)) {
            return;
        }
        this.verifyPromoObservers.add(listener);
    }

    public final void clearAllListeners() {
        this.gaEventListener = null;
        this.onPromoActivityDestroyListener = null;
        this.verifyPromoCallbackListener = null;
    }

    public final void clearListeners(PromoSearchListener iPromoSearchObserver, VerifyPromoResultListener verifyPromoResultListener) {
        Intrinsics.checkNotNullParameter(iPromoSearchObserver, "iPromoSearchObserver");
        Intrinsics.checkNotNullParameter(verifyPromoResultListener, "verifyPromoResultListener");
        this.mid = null;
        this.amount = 0.0d;
        this.ssoToken = null;
        this.verifyPromoCallbackListener = null;
        this.promoSearchResponse = null;
        removePromoSearchObserver(iPromoSearchObserver);
        removeVerifyPromoObserver(verifyPromoResultListener);
        clearAllListeners();
    }

    public final void clearPaymentIntent() {
        this.selectedPaymentInstrument = null;
        this.bankOfferPromoCode = null;
        this.paymentIntent = null;
    }

    public final void clearPromo(PaytmSDKRequestClient.ApplyAnotherOfferListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        PromoUtils.log("clear promo called");
        VerifyPromoCallbackListener verifyPromoCallbackListener = this.verifyPromoCallbackListener;
        if (verifyPromoCallbackListener != null) {
            verifyPromoCallbackListener.clearPromoCode(this.selectedPromoCode, listener);
        }
    }

    public final void getAllPromo(Application context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = this.promoSearchResponse;
        if (str != null) {
            Intrinsics.checkNotNull(str);
            onPromoSearchSuccess(str);
        } else {
            if (this.promoSearchRequest == null) {
                onPromoSearchSuccess("");
                return;
            }
            PromoSearchRepository.Companion companion = PromoSearchRepository.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            PromoSearchRepository companion2 = companion.getInstance(applicationContext);
            Request request = this.promoSearchRequest;
            Intrinsics.checkNotNull(request);
            companion2.getAllPromos(request, this);
        }
    }

    public final double getAmount() {
        return this.amount;
    }

    public final String getBankOfferPromoCode() {
        return this.bankOfferPromoCode;
    }

    public final CJPayMethodResponse getCjPayMethodResponse() {
        return this.cjPayMethodResponse;
    }

    /* JADX INFO: renamed from: getDeeplinkCommunicator, reason: from getter */
    public final DeeplinkCommunicator getOrFlowOpenDeeplinkCommunicator() {
        return this.orFlowOpenDeeplinkCommunicator;
    }

    public final List<CJRPromoData> getFreebieItems() {
        return this.freebieItems;
    }

    public final GAEventListener getGaEventListener() {
        return this.gaEventListener;
    }

    public final double getInstantDiscount() {
        return this.instantDiscount;
    }

    public final Server getMServer() {
        return this.mServer;
    }

    public final String getMid() {
        return this.mid;
    }

    public final String getOfferText() {
        return this.offerText;
    }

    public final OnPromoActivityDestroyListener getOnPromoActivityDestroyListener() {
        return this.onPromoActivityDestroyListener;
    }

    public final UpiPushCallbackListener getOrFlowUpiCallbackListener() {
        return this.orFlowUpiCallbackListener;
    }

    public final UpiOnboardingResultListener getOrFlowUpiOnboardingResultListener() {
        return this.orFlowUpiOnboardingResultListener;
    }

    public final UpiWalletCallbackListener getOrFlowUpiWalletCallbackListener() {
        return this.orFlowUpiWalletCallbackListener;
    }

    public final Object getPaymentFilters() {
        return this.paymentFilters;
    }

    public final PromoPayOptionAdapterParam getPaymentInstrumentBeforeApply() {
        return this.paymentInstrumentBeforeApply;
    }

    public final ArrayList<PaymentIntent> getPaymentIntent() {
        return this.paymentIntent;
    }

    public final ArrayList<PaymentIntent> getPaymentIntentBeforeApply() {
        return this.paymentIntentBeforeApply;
    }

    public final double getPaytmCashBack() {
        return this.paytmCashBack;
    }

    public final VerticalFeeDisplayModel getPlatformFeeDetails() {
        return this.platformFeeDetails;
    }

    public final PromoPayOptionAdapterParam getSelectedPaymentInstrument() {
        return this.selectedPaymentInstrument;
    }

    public final String getSelectedPromoCode() {
        return this.selectedPromoCode;
    }

    public final String getSsoToken() {
        return this.ssoToken;
    }

    public final View getTransactionSheetView() {
        TransactionDialogListener transactionDialogListener = this.transactionDialogListener;
        if (transactionDialogListener != null) {
            return transactionDialogListener.getTransactionDialogView();
        }
        return null;
    }

    public final PaymentIntent getUpdatedPaymentIntent(double updatedAmount) {
        ArrayList<PaymentIntent> arrayList = this.paymentIntent;
        if (arrayList == null) {
            return null;
        }
        if (arrayList != null && arrayList.size() == 0) {
            return null;
        }
        ArrayList<PaymentIntent> arrayList2 = this.paymentIntent;
        Intrinsics.checkNotNull(arrayList2);
        PaymentIntent paymentIntent = arrayList2.get(0);
        Intrinsics.checkNotNullExpressionValue(paymentIntent, "get(...)");
        PaymentIntent paymentIntent2 = paymentIntent;
        PaymentIntent paymentIntent3 = new PaymentIntent();
        paymentIntent3.setTxnAmount(updatedAmount);
        paymentIntent3.setBanks(paymentIntent2.getBanks());
        paymentIntent3.setMode(paymentIntent2.getMode());
        paymentIntent3.setChannels(paymentIntent2.getChannels());
        paymentIntent3.setCardHash(paymentIntent2.getCardHash());
        paymentIntent3.setVpa(paymentIntent2.getVpa());
        paymentIntent3.setMode_type(paymentIntent2.getMode_type());
        paymentIntent3.setBin6(paymentIntent2.getBin6());
        paymentIntent3.setBin8(paymentIntent2.getBin8());
        paymentIntent3.setConvFee(paymentIntent2.getConvFee());
        return paymentIntent3;
    }

    public final List<Tenure> getValidOrOfferTenures(String payMethod) {
        Body body;
        List<TenuresForOrOffers> tenuresForOrOffers;
        Intrinsics.checkNotNullParameter(payMethod, "payMethod");
        CJPayMethodResponse cJPayMethodResponse = this.cjPayMethodResponse;
        if (cJPayMethodResponse == null || (body = cJPayMethodResponse.getBody()) == null || (tenuresForOrOffers = body.getTenuresForOrOffers()) == null || !(!tenuresForOrOffers.isEmpty())) {
            return null;
        }
        CJPayMethodResponse cJPayMethodResponse2 = this.cjPayMethodResponse;
        Intrinsics.checkNotNull(cJPayMethodResponse2);
        for (TenuresForOrOffers tenuresForOrOffers2 : cJPayMethodResponse2.getBody().getTenuresForOrOffers()) {
            if (Intrinsics.areEqual(payMethod, tenuresForOrOffers2.getMode()) && tenuresForOrOffers2.getTenures() != null) {
                List<String> tenures = tenuresForOrOffers2.getTenures();
                Intrinsics.checkNotNull(tenures);
                if (!tenures.isEmpty()) {
                    return getPromoTenureObject(tenuresForOrOffers2.getTenures());
                }
            }
        }
        return null;
    }

    public final String getVerticalName() {
        return this.verticalName;
    }

    /* JADX INFO: renamed from: is8DigitBin, reason: from getter */
    public final boolean getIs8DigitBin() {
        return this.is8DigitBin;
    }

    public final boolean isBalanceSufficient(Double balance) {
        if (balance == null) {
            return false;
        }
        return balance.doubleValue() >= this.amount - this.instantDiscount;
    }

    /* JADX INFO: renamed from: isMultiItemEmiFlow, reason: from getter */
    public final boolean getIsMultiItemEmiFlow() {
        return this.isMultiItemEmiFlow;
    }

    public final boolean isPlatformFeeApplicable() {
        Double platformFee;
        VerticalFeeDisplayModel platformFeeDetails = getPlatformFeeDetails();
        return ((platformFeeDetails == null || (platformFee = platformFeeDetails.getPlatformFee()) == null) ? 0.0d : platformFee.doubleValue()) > 0.0d;
    }

    /* JADX INFO: renamed from: isPromoApplied, reason: from getter */
    public final boolean getIsPromoApplied() {
        return this.isPromoApplied;
    }

    public final boolean isPromoOnlyApplicableOnlyOnEMI() {
        Body body;
        GroupedMerchantPayOption merchantPayOption;
        ArrayList<PaymentModes> paymentModes;
        CJPayMethodResponse cJPayMethodResponse = this.cjPayMethodResponse;
        if (cJPayMethodResponse != null && (body = cJPayMethodResponse.getBody()) != null && (merchantPayOption = body.getMerchantPayOption()) != null && (paymentModes = merchantPayOption.getPaymentModes()) != null) {
            Iterator<PaymentModes> it2 = paymentModes.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                String paymentMode = it2.next().getPaymentMode();
                if (!StringsKt.equals("EMI", paymentMode, true) && !StringsKt.equals(SDKConstants.EMI_CARDLESS, paymentMode, true)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // net.one97.paytm.nativesdk.app.VerifyPromoResultListener
    public void onNonPromoError(String errorMessage) {
        ListIterator listIterator = Collections.synchronizedList(this.verifyPromoObservers).listIterator();
        while (listIterator.hasNext()) {
            ((VerifyPromoResultListener) listIterator.next()).onNonPromoError(errorMessage);
        }
    }

    public final void onPaymentModeSelected(ArrayList<PaymentIntent> _paymentIntent, PromoPayOptionAdapterParam selectedItem) {
        Double platformFee;
        Intrinsics.checkNotNullParameter(_paymentIntent, "_paymentIntent");
        Intrinsics.checkNotNullParameter(selectedItem, "selectedItem");
        ArrayList<PaymentIntent> arrayList = new ArrayList<>();
        if (isPlatformFeeApplicable()) {
            for (PaymentIntent paymentIntent : _paymentIntent) {
                VerticalFeeDisplayModel verticalFeeDisplayModel = this.platformFeeDetails;
                paymentIntent.setPlatformFee((verticalFeeDisplayModel == null || (platformFee = verticalFeeDisplayModel.getPlatformFee()) == null) ? 0.0d : platformFee.doubleValue());
                arrayList.add(paymentIntent);
            }
            _paymentIntent = arrayList;
        }
        this.paymentIntentBeforeApply = _paymentIntent;
        this.paymentInstrumentBeforeApply = selectedItem;
        PromoUtils.log("payment intent selected " + this.selectedPromoCode);
        VerifyPromoCallbackListener verifyPromoCallbackListener = this.verifyPromoCallbackListener;
        if (verifyPromoCallbackListener != null) {
            verifyPromoCallbackListener.onPaymentIntentSelected(this.selectedPromoCode, _paymentIntent, createUpiPspApps(), this);
        }
    }

    public final void onPromoSearchActivityDestroy(boolean isPromoApplied) {
        this.isPromoApplied = isPromoApplied;
        OnPromoActivityDestroyListener onPromoActivityDestroyListener = this.onPromoActivityDestroyListener;
        if (onPromoActivityDestroyListener != null) {
            onPromoActivityDestroyListener.onPromoSearchActivityDestroy(isPromoApplied);
        }
    }

    @Override // net.one97.paytm.nativesdk.interfaces.PromoSearchListener
    public void onPromoSearchError(VolleyError error) {
        ListIterator<PromoSearchListener> listIterator = this.promoSearchObservers.listIterator();
        Intrinsics.checkNotNullExpressionValue(listIterator, "listIterator(...)");
        while (listIterator.hasNext()) {
            listIterator.next().onPromoSearchError(error);
        }
    }

    @Override // net.one97.paytm.nativesdk.interfaces.PromoSearchListener
    public void onPromoSearchSuccess(String responseJson) {
        ListIterator<PromoSearchListener> listIterator = this.promoSearchObservers.listIterator();
        Intrinsics.checkNotNullExpressionValue(listIterator, "listIterator(...)");
        while (listIterator.hasNext()) {
            listIterator.next().onPromoSearchSuccess(responseJson);
        }
    }

    public final void onPromoSelected(String promoCode, String offerText, int manualPromoCode, Object paymentFilter) {
        String str;
        this.paymentFilters = paymentFilter;
        if (paymentFilter == null) {
            str = null;
        } else {
            String string = paymentFilter.toString();
            this.is8DigitBin = getIs8DigitBinRequired(paymentFilter);
            str = string;
        }
        this.selectedPromoCode = promoCode;
        PromoUtils.log("Promo Selected = " + promoCode);
        this.offerText = offerText;
        VerifyPromoCallbackListener verifyPromoCallbackListener = this.verifyPromoCallbackListener;
        if (verifyPromoCallbackListener != null) {
            verifyPromoCallbackListener.onPromoSelected(promoCode, manualPromoCode, str, this);
        }
    }

    @Override // net.one97.paytm.nativesdk.app.VerifyPromoResultListener
    public void onVerifyPromoError(String errorMessage) {
        this.isPromoApplied = false;
        ListIterator listIterator = Collections.synchronizedList(this.verifyPromoObservers).listIterator();
        while (listIterator.hasNext()) {
            ((VerifyPromoResultListener) listIterator.next()).onVerifyPromoError(errorMessage);
        }
    }

    @Override // net.one97.paytm.nativesdk.app.VerifyPromoResultListener
    public void onVerifyPromoNetworkError(PaytmSDKRequestClient.ApiResponseError error) {
        this.isPromoApplied = false;
        ListIterator listIterator = Collections.synchronizedList(this.verifyPromoObservers).listIterator();
        while (listIterator.hasNext()) {
            ((VerifyPromoResultListener) listIterator.next()).onVerifyPromoNetworkError(error);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0035 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0037  */
    /* JADX WARN: Code duplicated, block: B:26:0x003c  */
    @Override // net.one97.paytm.nativesdk.app.VerifyPromoResultListener
    public void onVerifyPromoSuccess(CJPayMethodResponse cjPayMethodResponse, boolean isOfferApplied, PaytmSDKRequestClient.VerifyResponseData responseParam) {
        String offerText;
        Boolean is8DigitBin;
        String mid;
        this.isPromoApplied = isOfferApplied;
        if (cjPayMethodResponse != null) {
            this.cjPayMethodResponse = cjPayMethodResponse;
            PaytmSDK.setResponse(cjPayMethodResponse, null);
        }
        if (responseParam != null && (mid = responseParam.getMid()) != null) {
            if (mid.length() == 0) {
                mid = null;
            }
            if (mid != null) {
                this.mid = mid;
            }
        }
        if (this.offerText == null) {
            if (responseParam != null) {
                offerText = responseParam.getOfferText();
            } else {
                offerText = null;
            }
            this.offerText = offerText;
        } else {
            if (!TextUtils.isEmpty(responseParam != null ? responseParam.getOfferText() : null)) {
                if (responseParam != null) {
                    offerText = responseParam.getOfferText();
                } else {
                    offerText = null;
                }
                this.offerText = offerText;
            }
        }
        if (responseParam != null) {
            this.instantDiscount = responseParam.getPaytmDiscount();
        }
        if (responseParam != null) {
            this.paytmCashBack = responseParam.getPaytmCashBack();
        }
        if (this.paymentFilters == null && responseParam != null && (is8DigitBin = responseParam.getIs8DigitBin()) != null) {
            this.is8DigitBin = is8DigitBin.booleanValue();
        }
        this.freebieItems = responseParam != null ? responseParam.getFreebieItems() : null;
        ListIterator listIterator = Collections.synchronizedList(this.verifyPromoObservers).listIterator();
        while (listIterator.hasNext()) {
            ((VerifyPromoResultListener) listIterator.next()).onVerifyPromoSuccess(cjPayMethodResponse, isOfferApplied, responseParam);
        }
        if ((responseParam != null ? responseParam.getConvFeeResponse() : null) != null) {
            Companion companion = INSTANCE;
            if (companion.getInstance().paymentIntent != null) {
                ConvenienceFeeOrController companion2 = ConvenienceFeeOrController.INSTANCE.getInstance();
                PaytmSDKRequestClient.ConvFeeResponse convFeeResponse = responseParam.getConvFeeResponse();
                Intrinsics.checkNotNullExpressionValue(convFeeResponse, "getConvFeeResponse(...)");
                ArrayList<PaymentIntent> arrayList = companion.getInstance().paymentIntent;
                Intrinsics.checkNotNull(arrayList);
                companion2.setConvFeeResponse(convFeeResponse, arrayList, responseParam.getVerifyModel());
                return;
            }
        }
        ConvenienceFeeOrController.INSTANCE.getInstance().resetConvenienceFee();
    }

    public final void openPromoOfferDetailSheet(FragmentManager fragmentManager, String promoText, String offerText) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(promoText, "promoText");
        Intrinsics.checkNotNullParameter(offerText, "offerText");
        PromoOfferDetailSheet.INSTANCE.getInstance(promoText, offerText).show(fragmentManager, PromoOfferDetailSheet.class.getSimpleName());
    }

    public final void openPromoPayOptionsBottomSheet(FragmentManager fragmentManager, double amount, String mid, String ssoToken, CJPayMethodResponse cjPayMethodResponse, PaytmSDKRequestClient.VerifyResponseData responseParam, Configuration configuration, VerifyPromoCallbackListener verifyPromoCallbackListener) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(mid, "mid");
        Intrinsics.checkNotNullParameter(ssoToken, "ssoToken");
        Intrinsics.checkNotNullParameter(cjPayMethodResponse, "cjPayMethodResponse");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(verifyPromoCallbackListener, "verifyPromoCallbackListener");
        this.mid = mid;
        this.amount = amount;
        this.ssoToken = ssoToken;
        this.offerText = responseParam != null ? responseParam.getOfferText() : null;
        this.verifyPromoCallbackListener = verifyPromoCallbackListener;
        this.cjPayMethodResponse = cjPayMethodResponse;
        PaytmSDK.setResponse(cjPayMethodResponse, null);
        setConfiguration(configuration);
        if (responseParam != null) {
            this.is8DigitBin = responseParam.getIs8DigitBin().booleanValue();
            this.paytmCashBack = responseParam.getPaytmCashBack();
            this.instantDiscount = responseParam.getPaytmDiscount();
            this.selectedPromoCode = responseParam.getPromoCode();
        } else {
            this.is8DigitBin = false;
            this.paytmCashBack = 0.0d;
            this.instantDiscount = 0.0d;
            this.selectedPromoCode = null;
        }
        (Utility.INSTANCE.shouldShowNBOnlySheet(cjPayMethodResponse) ? PromoNetBankingSheet.INSTANCE.getInstance(cjPayMethodResponse) : PromoPayOptionsBottomSheet.INSTANCE.getInstance(cjPayMethodResponse)).show(fragmentManager, PromoPayOptionsBottomSheet.class.getSimpleName());
    }

    public final void performGAOperation(Context context, Map<String, ? extends Object> eventMap) {
        GAEventListener gAEventListener;
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        if (context == null || (gAEventListener = this.gaEventListener) == null) {
            return;
        }
        gAEventListener.sendGAEvents(context, eventMap);
    }

    public final void removePromoSearchObserver(PromoSearchListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ListIterator<PromoSearchListener> listIterator = this.promoSearchObservers.listIterator();
        Intrinsics.checkNotNullExpressionValue(listIterator, "listIterator(...)");
        while (listIterator.hasNext()) {
            PromoSearchListener next = listIterator.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            if (Intrinsics.areEqual(next, listener)) {
                listIterator.remove();
            }
        }
    }

    public final void removeVerifyPromoObserver(VerifyPromoResultListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullExpressionValue(this.verifyPromoObservers.listIterator(), "listIterator(...)");
        if (this.verifyPromoObservers.contains(listener)) {
            this.verifyPromoObservers.remove(listener);
        }
    }

    public final void sendScreenViewEvent(Context context, String screenName, String verticalName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        GAEventListener gAEventListener = this.gaEventListener;
        if (gAEventListener != null) {
            gAEventListener.sendScreenViewEvent(context, screenName, verticalName);
        }
    }

    public final void set8DigitBin(boolean z10) {
        this.is8DigitBin = z10;
    }

    public final void setAmount(double d10) {
        this.amount = d10;
    }

    public final void setBankOfferPromoCode(String str) {
        this.bankOfferPromoCode = str;
    }

    public final void setCjPayMethodResponse(CJPayMethodResponse cJPayMethodResponse) {
        this.cjPayMethodResponse = cJPayMethodResponse;
    }

    public final void setFreebieItems(List<? extends CJRPromoData> list) {
        this.freebieItems = list;
    }

    public final void setGTMStringValues(HashMap<String, Object> gtmValues) {
        Intrinsics.checkNotNullParameter(gtmValues, "gtmValues");
        DirectPaymentBL.getInstance().setGTMStringValues(gtmValues);
    }

    public final void setGaEventListener(GAEventListener gAEventListener) {
        this.gaEventListener = gAEventListener;
    }

    public final void setInstantDiscount(double d10) {
        this.instantDiscount = d10;
    }

    public final void setMServer(Server server) {
        Intrinsics.checkNotNullParameter(server, "<set-?>");
        this.mServer = server;
    }

    public final void setMid(String str) {
        this.mid = str;
    }

    public final void setMultiItemEmiFlow(boolean multiItemEmiFlow) {
        this.isMultiItemEmiFlow = multiItemEmiFlow;
    }

    public final void setORFlowOpenDeeplinkCommunicator(DeeplinkCommunicator orFlowOpenDeeplinkCommunicator) {
        Intrinsics.checkNotNullParameter(orFlowOpenDeeplinkCommunicator, "orFlowOpenDeeplinkCommunicator");
        this.orFlowOpenDeeplinkCommunicator = orFlowOpenDeeplinkCommunicator;
    }

    public final void setOfferText(String str) {
        this.offerText = str;
    }

    public final void setOnPromoActivityDestroyListener(OnPromoActivityDestroyListener onPromoActivityDestroyListener) {
        this.onPromoActivityDestroyListener = onPromoActivityDestroyListener;
    }

    public final void setOrFlowUpiCallbackListener(UpiPushCallbackListener upiPushCallbackListener) {
        this.orFlowUpiCallbackListener = upiPushCallbackListener;
    }

    public final void setOrFlowUpiOnboardingResultListener(UpiOnboardingResultListener upiOnboardingResultListener) {
        this.orFlowUpiOnboardingResultListener = upiOnboardingResultListener;
    }

    public final void setOrFlowUpiWalletCallbackListener(UpiWalletCallbackListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.orFlowUpiWalletCallbackListener = listener;
        DirectPaymentBL.getInstance().setArqcFetchErrorCount(0);
        DirectPaymentBL.getInstance().setSyncErrorCount(0);
    }

    public final void setPaymentFilters(Object obj) {
        this.paymentFilters = obj;
    }

    public final void setPaymentInstrumentBeforeApply(PromoPayOptionAdapterParam promoPayOptionAdapterParam) {
        this.paymentInstrumentBeforeApply = promoPayOptionAdapterParam;
    }

    public final void setPaymentIntent(ArrayList<PaymentIntent> arrayList) {
        this.paymentIntent = arrayList;
    }

    public final void setPaymentIntentBeforeApply(ArrayList<PaymentIntent> arrayList) {
        this.paymentIntentBeforeApply = arrayList;
    }

    public final void setPaytmCashBack(double d10) {
        this.paytmCashBack = d10;
    }

    public final void setPlatformFeeDetails(VerticalFeeDisplayModel platformFeeDetails) {
        this.platformFeeDetails = platformFeeDetails;
    }

    public final void setPromoApplied(boolean z10) {
        this.isPromoApplied = z10;
    }

    public final void setSelectedPaymentInstrument(PromoPayOptionAdapterParam promoPayOptionAdapterParam) {
        this.selectedPaymentInstrument = promoPayOptionAdapterParam;
    }

    public final void setSelectedPromoCode(String str) {
        this.selectedPromoCode = str;
    }

    public final void setServer() {
        NativeSdkGtmLoader.setServerUrl(this.mServer);
    }

    public final void setSsoToken(String str) {
        this.ssoToken = str;
    }

    public final void setTransactionDialogListener(TransactionDialogListener transactionDialogListener) {
        this.transactionDialogListener = transactionDialogListener;
    }

    public final void setVerticalName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.verticalName = str;
    }

    public final void startPromoSearchActivity(Context context, double amount, String mid, String ssoToken, String promoSearchResponse, Configuration configuration, VerifyPromoCallbackListener verifyPromoCallbackListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mid, "mid");
        Intrinsics.checkNotNullParameter(ssoToken, "ssoToken");
        Intrinsics.checkNotNullParameter(promoSearchResponse, "promoSearchResponse");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(verifyPromoCallbackListener, "verifyPromoCallbackListener");
        this.mid = mid;
        this.amount = amount;
        this.ssoToken = ssoToken;
        this.verifyPromoCallbackListener = verifyPromoCallbackListener;
        this.promoSearchResponse = promoSearchResponse;
        setConfiguration(configuration);
        context.startActivity(new Intent(context, (Class<?>) PromoSearchActivity.class));
    }

    public final void startPromoSearchActivityWithoutData(Context context, double amount, String mid, String ssoToken, Request request, Configuration configuration, VerifyPromoCallbackListener verifyPromoCallbackListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mid, "mid");
        Intrinsics.checkNotNullParameter(ssoToken, "ssoToken");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(verifyPromoCallbackListener, "verifyPromoCallbackListener");
        this.mid = mid;
        this.amount = amount;
        this.ssoToken = ssoToken;
        this.verifyPromoCallbackListener = verifyPromoCallbackListener;
        this.promoSearchRequest = request;
        setConfiguration(configuration);
        context.startActivity(new Intent(context, (Class<?>) PromoSearchActivity.class));
    }

    private PromoHelper() {
        this.verifyPromoObservers = new CopyOnWriteArrayList<>();
        this.promoSearchObservers = new ArrayList<>();
        this.verticalName = "";
        this.mServer = Server.PRODUCTION;
    }
}

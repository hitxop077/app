package net.one97.paytm.auth;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VaiTyLF;
import androidx.recyclerview.widget.RecyclerView;
import com.android.volley.VolleyError;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytm.network.utils.ErrorUtility;
import com.paytmbank.erroranalytics.network.PBHawkeyeErrorHandler;
import com.paytmbank.upgradeKyc.activity.KYCConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.R;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.common.entity.shopping.CJRUrlUtmData;
import net.one97.paytm.deeplink.Gyx10a;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.integrity.Bv3FS;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.fragment.H8UuVVi;
import net.one97.paytm.oauth.sprint.login.handoff.MY3jR;
import net.one97.paytm.oauth.utils.EY5bX;
import net.one97.paytm.oauth.utils.HicDZW;
import net.one97.paytm.oauth.utils.OAuthPreferenceHelper;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.paytm.oauth.utils.VVpVRy;
import net.one97.paytm.oauth.utils.ZnYtB8l;
import net.one97.paytm.oauth.utils.helper.JQAVH;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.pps.NUIvmoc;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.smssdk.onboarding.SmsOnboardingManager;
import net.one97.paytm.ups.listener.UpdateMultiConsentListener;
import net.one97.paytm.ups.network.model.consent.MultiPutConsentResponse;
import net.one97.paytm.ups.repository.UpsConsentRepository;
import net.one97.paytm.utils.CPitRVD;
import net.one97.paytm.utils.LzHtV;
import net.one97.paytm.utils.O0DWnU;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.paytm.utils.UvR31Td;
import net.one97.paytm.utils.YcaGN;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.client.SFContainerModel;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.client.SFLifeCycleDataModel;
import net.one97.storefront.client.SFManager;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.listeners.IGAEnableListener;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.widgets.callback.CustomAction;
import org.json.JSONException;
import org.json.JSONObject;
import p289jd.GU39Hcg;
import p497q7.BgOcqi;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p563se.U080F;
import p563se.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 Æ\u00012\u00020\u0001:\u0002Ç\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\r\u001a\u00020\f2\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00062\u0006\u0010\b\u001a\u00020\u00052\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\n0\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u007f\u0010$\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u001a\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00062\b\u0010 \u001a\u0004\u0018\u00010\u00052\b\u0010!\u001a\u0004\u0018\u00010\u00052\b\u0010\"\u001a\u0004\u0018\u00010\u00052\u001a\u0010#\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006H\u0016¢\u0006\u0004\b$\u0010%J'\u0010'\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b'\u0010(J/\u00100\u001a\u00020\f2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\u0005H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b2\u00103J\u001f\u00108\u001a\u00020\f2\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u0019\u0010;\u001a\u0004\u0018\u00010\u00052\u0006\u0010:\u001a\u00020\u0005H\u0016¢\u0006\u0004\b;\u0010<J\u001f\u0010>\u001a\u00020\u00122\u0006\u0010:\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\u0012H\u0016¢\u0006\u0004\b>\u0010?J!\u0010B\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\fH\u0016¢\u0006\u0004\bD\u0010\u0003J\u000f\u0010E\u001a\u00020\u0012H\u0016¢\u0006\u0004\bE\u0010\u0014J)\u0010I\u001a\u00020\f2\u0006\u00105\u001a\u0002042\u0006\u0010F\u001a\u00020\u00122\b\u0010H\u001a\u0004\u0018\u00010GH\u0016¢\u0006\u0004\bI\u0010JJ\u0017\u0010K\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\bK\u0010LJ9\u0010P\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010M\u001a\u00020\u00122\b\u0010N\u001a\u0004\u0018\u00010\u00052\u0006\u0010O\u001a\u00020\u00122\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\u001bH\u0016¢\u0006\u0004\bR\u0010SJ!\u0010T\u001a\u0002062\b\u0010:\u001a\u0004\u0018\u00010\u00052\u0006\u0010=\u001a\u000206H\u0016¢\u0006\u0004\bT\u0010UJ\u0019\u0010X\u001a\u00020\f2\b\u0010W\u001a\u0004\u0018\u00010VH\u0016¢\u0006\u0004\bX\u0010YJ#\u0010\\\u001a\u00020\f2\b\u0010[\u001a\u0004\u0018\u00010Z2\b\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b\\\u0010]J\u0019\u0010^\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b^\u0010LJ\u0019\u0010_\u001a\u00020\f2\b\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b_\u0010`J+\u0010d\u001a\u00020\f2\b\u00105\u001a\u0004\u0018\u0001042\u0006\u0010a\u001a\u00020\u00122\b\u0010c\u001a\u0004\u0018\u00010bH\u0016¢\u0006\u0004\bd\u0010eJ!\u0010f\u001a\u00020\f2\b\u00105\u001a\u0004\u0018\u0001042\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bf\u0010gJ\u0019\u0010i\u001a\u00020\f2\b\u0010h\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bi\u0010\u001aJ!\u0010j\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bj\u0010CJ7\u0010n\u001a\u00020\f2\u0006\u0010k\u001a\u00020\u00052\u0006\u0010A\u001a\u00020@2\u0006\u0010l\u001a\u00020\u00052\u0006\u0010m\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\bn\u0010oJ\u0011\u0010p\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bp\u0010\u0017J\u0019\u0010q\u001a\u00020\f2\b\u0010[\u001a\u0004\u0018\u00010ZH\u0016¢\u0006\u0004\bq\u0010rJG\u0010x\u001a\u00020\f2\b\u00105\u001a\u0004\u0018\u00010V2\b\u0010t\u001a\u0004\u0018\u00010s2\b\u0010u\u001a\u0004\u0018\u00010\u00052\b\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010v\u001a\u00020\u00122\u0006\u0010w\u001a\u00020\u0012H\u0016¢\u0006\u0004\bx\u0010yJO\u0010}\u001a\u00020\f2\b\u00105\u001a\u0004\u0018\u00010V2\u0006\u0010{\u001a\u00020z2\b\u0010t\u001a\u0004\u0018\u00010s2\b\u0010|\u001a\u0004\u0018\u00010\u00052\b\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010v\u001a\u00020\u00122\u0006\u0010w\u001a\u00020\u0012H\u0016¢\u0006\u0004\b}\u0010~J\u0011\u0010\u007f\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u007f\u0010\u0017J2\u0010\u0084\u0001\u001a\u00020\f2\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00052\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010\u0083\u0001\u001a\u00030\u0082\u0001H\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0013\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b\u0086\u0001\u0010\u0017J\u001e\u0010\u0089\u0001\u001a\u00020\f2\n\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u0001H\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0012\u0010\u008b\u0001\u001a\u000206H\u0016¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J%\u0010\u0090\u0001\u001a\u00020\f2\b\u0010\u008e\u0001\u001a\u00030\u008d\u00012\u0007\u0010\u008f\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u001a\u0010\u0092\u0001\u001a\u00020\f2\u0007\u0010\u008f\u0001\u001a\u00020\u0005H\u0016¢\u0006\u0005\b\u0092\u0001\u0010\u001aJ%\u0010\u0096\u0001\u001a\u00020\f2\u0007\u0010\u0093\u0001\u001a\u00020\u00052\b\u0010\u0095\u0001\u001a\u00030\u0094\u0001H\u0016¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J+\u0010\u0099\u0001\u001a\u00020\f2\u0017\u0010\u0098\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006H\u0016¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001JL\u0010¡\u0001\u001a\u00020\f2%\u0010\u009d\u0001\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u009b\u0001j\u000f\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0012`\u009c\u00012\b\u0010\u009f\u0001\u001a\u00030\u009e\u00012\u0007\u0010 \u0001\u001a\u00020\u0012H\u0016¢\u0006\u0006\b¡\u0001\u0010¢\u0001J+\u0010£\u0001\u001a\u00020\f2\u0017\u0010\u0098\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006H\u0016¢\u0006\u0006\b£\u0001\u0010\u009a\u0001J\u0013\u0010¤\u0001\u001a\u00030\u0082\u0001H\u0016¢\u0006\u0006\b¤\u0001\u0010¥\u0001J%\u0010©\u0001\u001a\u00020\f2\b\u0010§\u0001\u001a\u00030¦\u00012\u0007\u0010¨\u0001\u001a\u00020\u0005H\u0016¢\u0006\u0006\b©\u0001\u0010ª\u0001JL\u0010±\u0001\u001a\u00020\f2\u0007\u0010«\u0001\u001a\u00020\u00052\b\u0010¬\u0001\u001a\u00030\u0082\u00012\b\u0010\u00ad\u0001\u001a\u00030\u0082\u00012\u0007\u0010®\u0001\u001a\u00020\u00122\t\u0010¯\u0001\u001a\u0004\u0018\u00010\u00052\u0007\u0010°\u0001\u001a\u00020\u0005H\u0016¢\u0006\u0006\b±\u0001\u0010²\u0001J\u001e\u0010´\u0001\u001a\u0005\u0018\u00010³\u00012\u0007\u0010«\u0001\u001a\u00020\u0005H\u0016¢\u0006\u0006\b´\u0001\u0010µ\u0001J\u001e\u0010·\u0001\u001a\u00020\f2\n\u0010¶\u0001\u001a\u0005\u0018\u00010³\u0001H\u0016¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u001a\u0010º\u0001\u001a\u00020\f2\u0007\u0010¹\u0001\u001a\u00020\u0005H\u0016¢\u0006\u0005\bº\u0001\u0010\u001aJ\u0011\u0010»\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b»\u0001\u0010\u0014J\u001d\u0010½\u0001\u001a\u0004\u0018\u00010z2\u0007\u0010¼\u0001\u001a\u00020\u0005H\u0016¢\u0006\u0006\b½\u0001\u0010¾\u0001J\u0013\u0010À\u0001\u001a\u00030¿\u0001H\u0016¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J0\u0010Ã\u0001\u001a\u00020\f2\u0007\u0010¼\u0001\u001a\u00020\u00052\b\u0010A\u001a\u0004\u0018\u00010@2\t\u0010Â\u0001\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0006\bÃ\u0001\u0010Ä\u0001J\u001b\u0010Å\u0001\u001a\u0004\u0018\u00010\u00052\u0006\u0010:\u001a\u00020\u0005H\u0016¢\u0006\u0005\bÅ\u0001\u0010<¨\u0006È\u0001"}, d2 = {"Lnet/one97/paytm/auth/OAuthDataProviderImpl;", "Lig/N1vNRFSd;", "<init>", "()V", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "events", "gtmEvent", "", "", Item.CTA_URL_TYPE_MAP, "", "updatePulseData", "(Ljava/util/ArrayList;Ljava/lang/String;Ljava/util/Map;)V", "Lig/HicDZW;", "provideOathModuleConfig", "()Lig/HicDZW;", "", "isPreviewCompleted", "()Z", "markPreviewCompleted", "getSSOToken", "()Ljava/lang/String;", "token", "saveSSOToken", "(Ljava/lang/String;)V", "Landroid/content/Context;", "context", "category", "action", "labels", "value", "screenName", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "highCardinalities", "sendGAMultipleLabelEvent", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", "vertical", "sendOpenScreenWithDeviceInfo", "(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/lifecycle/RkdvoZ;", "lifecycleOwner", "Landroidx/lifecycle/VaiTyLF;", "viewModelStoreOwner", "url", "setHomeBannerOnLoginSignup", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/RkdvoZ;Landroidx/lifecycle/VaiTyLF;Ljava/lang/String;)V", "getLocalisedContext", "(Landroid/content/Context;)Landroid/content/Context;", "Landroid/app/Activity;", "activity", "", "i", "openChooseLaguageScreen", "(Landroid/app/Activity;I)V", "key", "getStringFromGTM", "(Ljava/lang/String;)Ljava/lang/String;", "defaultValue", "getBooleanFromGTM", "(Ljava/lang/String;Z)Z", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "invokeCustomFlow", "(Landroid/content/Context;Landroid/os/Bundle;)V", "invokeSmsSdkMethodToStoreIfscList", "isCallActive", "b", "Lcom/android/volley/VolleyError;", "volleyError", "onLogout", "(Landroid/app/Activity;ZLcom/android/volley/VolleyError;)V", "openProfileActivity", "(Landroid/content/Context;)V", "isForgotPassword", "gaPreviousScreen", "isStartLogin", "openHomePage", "(Landroid/content/Context;ZLjava/lang/String;ZLandroid/os/Bundle;)V", "getApplicationContext", "()Landroid/content/Context;", "getIntFromGTM", "(Ljava/lang/String;I)I", "Landroidx/appcompat/app/AppCompatActivity;", "appCompatActivity", "checkSignUpReminder", "(Landroidx/appcompat/app/AppCompatActivity;)V", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "checkSimCardChanged", "(Landroidx/fragment/app/FragmentManager;Landroid/app/Activity;)V", "clearData", "resetSimChangedPromptAttributes", "(Landroid/app/Activity;)V", "showLoginScreen", "Lnet/one97/paytm/oauth/utils/OAuthUtils$GU39Hcg;", "screenType", "signOutAndLogin", "(Landroid/app/Activity;ZLnet/one97/paytm/oauth/utils/OAuthUtils$GU39Hcg;)V", "h5SignoutAndLogin", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "encryptedToken", "saveEncryptedSSOToken", "launchAJRAuthActivity", "urlOrAssetPath", KYCConstants.EXTRA_DEEPLINK_DATA, "isTransparent", "loadUrl", "(Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;ZLandroid/content/Context;)V", "getPasswordStrength", "invokeAddEmailFlow", "(Landroidx/fragment/app/FragmentManager;)V", "Lcom/paytm/network/model/NetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "targetClassName", "finishCurrent", "startForResult", "handleSessionTimeOut", "(Landroidx/appcompat/app/AppCompatActivity;Lcom/paytm/network/model/NetworkCustomError;Ljava/lang/String;Landroid/os/Bundle;ZZ)V", "Landroidx/fragment/app/Fragment;", "fragment", "targetClass", "handleSessionTimeOutForFragment", "(Landroidx/appcompat/app/AppCompatActivity;Landroidx/fragment/app/Fragment;Lcom/paytm/network/model/NetworkCustomError;Ljava/lang/String;Landroid/os/Bundle;ZZ)V", "getUserId", "scope", "walletToken", "", "walletTokenExpiry", "saveWalletScopeToken", "(Ljava/lang/String;Ljava/lang/String;J)V", "getWalletScopeToken", "Lpg/Gyx10a;", "hawkEyeModel", "logHawEyeEvent", "(Lpg/Gyx10a;)V", "getPaytmSplashDrawable", "()I", "Lnet/one97/paytm/eventflux/EventType;", "eventType", "eventValue", "publishEventFluxEvent", "(Lnet/one97/paytm/eventflux/EventType;Z)V", "publishEventFluxJson", "bridgeName", "Lorg/json/JSONObject;", "dataObject", "sendDataOnSubscribedJSBridgeEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "eventNames", "unsubscribeAllJSBridgeEvent", "(Ljava/util/ArrayList;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "consentKeyMap", "Lnet/one97/paytm/oauth/utils/HicDZW$MY3jR;", "listener", "immediateSync", "updateConsentInUPS", "(Ljava/util/HashMap;Lnet/one97/paytm/oauth/utils/HicDZW$MY3jR;Z)V", "subscribeAllJSBridgeEvent", "getAppSessionTime", "()J", "LD7/AAnYcst;", "hawkeyeTrace", "verticalName", "pushTracesToHawkeye", "(LD7/AAnYcst;Ljava/lang/String;)V", "traceName", "customValueMs", "outcomeCode", "cachedResponse", "failureReason", "flowName", "pushOAuthHealthLog", "(Ljava/lang/String;JJZLjava/lang/String;Ljava/lang/String;)V", "LD7/RFQ3AA8;", "startFirebaseTrace", "(Ljava/lang/String;)LD7/RFQ3AA8;", "firebaseTrace", "stopFirebaseTrace", "(LD7/RFQ3AA8;)V", "json", "saveIntegrityHeadersAndResetIntegrityCheck", "getNativeIntegrityCheckStatus", "deeplink", "createNativeLandingWarmupFragment", "(Ljava/lang/String;)Landroidx/fragment/app/Fragment;", "Lwg/LNd998w;", "getNativeLoginThreatDetectionSnapshot", "()Lwg/LNd998w;", "hostActivity", "invokeDeeplink", "(Ljava/lang/String;Landroid/os/Bundle;Landroid/app/Activity;)V", "getLocalizedString", "Companion", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OAuthDataProviderImpl implements p261ig.N1vNRFSd {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String INTERNAL_SHARING_APP_HASH = "Rs1y+RFGCKP";
    public static final String IS_DARK_MODE = "isDarkMode";
    private static OAuthDataProviderImpl instance;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst implements Qi.RFQ3AA8 {
        public final /* synthetic */ Ref.ObjectRef eszJ2B0a;

        public AAnYcst(Ref.ObjectRef objectRef) {
            this.eszJ2B0a = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // Qi.RFQ3AA8
        public void eszJ2B0a(Ji.AAnYcst webViewPageState) {
            Intrinsics.checkNotNullParameter(webViewPageState, "webViewPageState");
            if (webViewPageState == Ji.AAnYcst.ON_RECEIVED_ERROR) {
                MY3jR.C1706MY3jR c1706MY3jR = MY3jR.zDWsfFRp;
                Fragment fragment = (Fragment) this.eszJ2B0a.element;
                c1706MY3jR.eszJ2B0a(fragment != null ? fragment.getActivity() : null);
            }
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.auth.OAuthDataProviderImpl$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a() {
            if (OAuthDataProviderImpl.instance == null) {
                OAuthDataProviderImpl.instance = new OAuthDataProviderImpl();
            }
            OauthModule.uYRSwDm(OAuthDataProviderImpl.instance);
            new OAuthEventFluxSubscriberImpl().subscribe();
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class N1vNRFSd implements UpdateMultiConsentListener {
        public final /* synthetic */ HicDZW.MY3jR eszJ2B0a;

        public N1vNRFSd(HicDZW.MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // net.one97.paytm.ups.listener.ConsentListener
        public void onConsentUpdateFailure(boolean z10, NetworkResponse networkResponse, NetworkCustomError networkCustomError, Integer num) {
            UpdateMultiConsentListener.DefaultImpls.onConsentUpdateFailure(this, z10, networkResponse, networkCustomError, num);
            this.eszJ2B0a.onConsentUpdateFailure(z10, networkResponse, networkCustomError, num);
        }

        @Override // net.one97.paytm.ups.listener.UpdateMultiConsentListener
        public void onConsentUpdateSuccess(boolean z10, MultiPutConsentResponse multiPutConsentResponse) {
            this.eszJ2B0a.eszJ2B0a(z10);
        }

        @Override // net.one97.paytm.ups.listener.ConsentListener
        public void syncNotRequired() {
            UpdateMultiConsentListener.DefaultImpls.syncNotRequired(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 extends SFDataObserver {
        @Override // net.one97.storefront.client.SFDataObserver
        public void onRenderComplete(RequestType requestType, SanitizedResponseModel data) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
            String.valueOf(data.getSfWidgets());
        }
    }

    @JvmStatic
    public static final void initOAuthModule() {
        INSTANCE.eszJ2B0a();
    }

    private final void updatePulseData(ArrayList<String> events, String gtmEvent, Map<String, Object> map) {
        String string;
        if (events == null || events.size() <= 0) {
            map.put(gtmEvent, "");
            return;
        }
        Iterator<String> it2 = events.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        int i10 = 1;
        while (it2.hasNext()) {
            String next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str = next;
            if (i10 == 1) {
                string = "";
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i10);
                string = sb2.toString();
            }
            map.put(gtmEvent + string, str);
            i10++;
        }
    }

    @Override // p261ig.N1vNRFSd
    public void checkSignUpReminder(AppCompatActivity appCompatActivity) {
        OAuthUtils.uTIfLNK0(appCompatActivity);
    }

    @Override // p261ig.N1vNRFSd
    public void checkSimCardChanged(FragmentManager fragmentManager, Activity activity) {
        JQAVH.eszJ2B0a.ivfTYNl(fragmentManager, activity);
    }

    /* JADX WARN: Type inference failed for: r5v6, types: [T, net.one97.paytm.phoenix.fragmented.Db8eU7XV] */
    @Override // p261ig.N1vNRFSd
    public Fragment createNativeLandingWarmupFragment(String deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        net.one97.paytm.phoenix.containerBuilder.LNd998w lNd998w = new net.one97.paytm.phoenix.containerBuilder.LNd998w(new net.one97.paytm.phoenix.containerBuilder.AAnYcst.C1825AAnYcst(deeplink, "86b957da98ca491aa8ca8a49fcfdfdcf"), null, 2, 0 == true ? 1 : 0);
        lNd998w.eImdmIyv(false);
        lNd998w.c1pvtY(false);
        lNd998w.oyaOvpOs(new AAnYcst(objectRef));
        ?? EszJ2B0a = UjGBKKw.qLLw0g().q1ORKN().eszJ2B0a(lNd998w);
        objectRef.element = EszJ2B0a;
        return (Fragment) EszJ2B0a;
    }

    @Override // p261ig.N1vNRFSd
    public long getAppSessionTime() {
        return CJRJarvisApplication.INSTANCE.aXYSYCVY().getAppSessionTime();
    }

    @Override // p261ig.N1vNRFSd
    public Context getApplicationContext() {
        return CJRJarvisApplication.INSTANCE.aXYSYCVY();
    }

    @Override // p261ig.N1vNRFSd
    public boolean getBooleanFromGTM(String key, boolean defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().mK94T(key, defaultValue);
    }

    @Override // p261ig.N1vNRFSd
    public int getIntFromGTM(String key, int defaultValue) {
        return GTMLoader.pGHyP().pIeOLUO0(key, defaultValue);
    }

    @Override // p261ig.N1vNRFSd
    public Context getLocalisedContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ContextThemeWrapper contextThemeWrapperOsx7Pl0E = W7Cnq5.osx7Pl0E(context);
        Intrinsics.checkNotNullExpressionValue(contextThemeWrapperOsx7Pl0E, "wrapContext(...)");
        return contextThemeWrapperOsx7Pl0E;
    }

    @Override // p261ig.N1vNRFSd
    public String getLocalizedString(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            ContextThemeWrapper contextThemeWrapperOsx7Pl0E = W7Cnq5.osx7Pl0E(OauthModule.uTIfLNK0().getApplicationContext());
            Intrinsics.checkNotNull(contextThemeWrapperOsx7Pl0E, "null cannot be cast to non-null type net.one97.paytm.locale.restring.RestringContextThemeWrapper");
            U080F u080f = (U080F) ((p563se.HicDZW) contextThemeWrapperOsx7Pl0E).getResources();
            if (u080f != null && u080f.zDWsfFRp() != null) {
                return u080f.zDWsfFRp().ivfTYNl(BgOcqi.eLbhX59K(CJRJarvisApplication.INSTANCE.aXYSYCVY()), key, 0);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Override // p261ig.N1vNRFSd
    public boolean getNativeIntegrityCheckStatus() {
        return p585t5.JQAVH.eszJ2B0a.uYRSwDm(OauthModule.uTIfLNK0().getApplicationContext()) || Bv3FS.eszJ2B0a.rJCQt16();
    }

    @Override // p261ig.N1vNRFSd
    public p685wg.LNd998w getNativeLoginThreatDetectionSnapshot() {
        NUIvmoc nUIvmoc = NUIvmoc.eszJ2B0a;
        return new p685wg.LNd998w(true, nUIvmoc.mTWLV(), String.valueOf(nUIvmoc.qLLw0g()), nUIvmoc.q1ORKN(), nUIvmoc.uTIfLNK0());
    }

    public String getPasswordStrength() {
        return OAuthPreferenceHelper.eszJ2B0a.jAM6dcNA();
    }

    @Override // p261ig.N1vNRFSd
    public int getPaytmSplashDrawable() {
        return R.drawable.background_splash;
    }

    @Override // p261ig.N1vNRFSd
    public String getSSOToken() {
        return p497q7.LNd998w.d3penA(CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    @Override // p261ig.N1vNRFSd
    public String getStringFromGTM(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().kHUok5hr(key, "");
    }

    @Override // p261ig.N1vNRFSd
    public String getUserId() {
        return p497q7.LNd998w.gOqrBax(getApplicationContext());
    }

    @Override // p261ig.N1vNRFSd
    public String getWalletScopeToken() {
        return O0DWnU.rjljd6i(getApplicationContext());
    }

    @Override // p261ig.N1vNRFSd
    public void h5SignoutAndLogin(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        p227hc.LNd998w.rJCQt16(activity, false, null, false);
        if (activity != null) {
            Lx1jI.vvJ24K(activity, System.currentTimeMillis());
        }
        openHomePage(getApplicationContext(), false, "", true, bundle);
    }

    @Override // p261ig.N1vNRFSd
    public void handleSessionTimeOut(AppCompatActivity activity, NetworkCustomError error, String targetClassName, Bundle bundle, boolean finishCurrent, boolean startForResult) {
        UvR31Td.wtGiK9b(activity, targetClassName, bundle, error, finishCurrent, startForResult);
    }

    public void handleSessionTimeOutForFragment(AppCompatActivity activity, Fragment fragment, NetworkCustomError error, String targetClass, Bundle bundle, boolean finishCurrent, boolean startForResult) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        UvR31Td.uYRSwDm(activity, fragment, targetClass, bundle, error, finishCurrent, startForResult);
    }

    public void invokeAddEmailFlow(FragmentManager fragmentManager) {
        Context applicationContext = getApplicationContext();
        if (!Lx1jI.rJZoEBN(applicationContext) || fragmentManager == null) {
            invokeCustomFlow(applicationContext, OAuthUtils.mTWLV("UPDATE_EMAIL", "paytmmp://mini-app?aId=cce79c95d1544eca9f20a2ba0f7a27db&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2V9LCJwYXRoIjoiL2g1L2xvZ2luLyMvZW1haWxVcGRhdGUifQ=="));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("diy_flow_type", VVpVRy.UPDATE_EMAIL.toString());
        OauthModule.oyaOvpOs(fragmentManager, bundle);
    }

    @Override // p261ig.N1vNRFSd
    public void invokeCustomFlow(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = bundle != null ? bundle.getString("deep_link_name") : null;
        if (string != null) {
            p745yi.MY3jR.aXYSYCVY(context, string);
        }
    }

    @Override // p261ig.N1vNRFSd
    public void invokeDeeplink(String deeplink, Bundle bundle, Activity hostActivity) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        Context contextAXYSYCVY = hostActivity;
        if (hostActivity == null) {
            contextAXYSYCVY = CJRJarvisApplication.INSTANCE.aXYSYCVY();
        }
        Gyx10a.MY3jR.qLLw0g(Gyx10a.eszJ2B0a, contextAXYSYCVY, deeplink, bundle, null, 8, null);
    }

    public void invokeSmsSdkMethodToStoreIfscList() {
        new SmsOnboardingManager().ivfTYNl(getApplicationContext());
    }

    public boolean isCallActive() {
        return p585t5.JQAVH.eszJ2B0a.mTWLV(getApplicationContext());
    }

    @Override // p261ig.N1vNRFSd
    public boolean isPreviewCompleted() {
        return CPitRVD.eszJ2B0a.eszJ2B0a(CJRJarvisApplication.INSTANCE.aXYSYCVY()).qLLw0g("isPreviewCompleted", false, false);
    }

    @Override // p261ig.N1vNRFSd
    public void launchAJRAuthActivity(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            context = CJRJarvisApplication.INSTANCE.aXYSYCVY();
        }
        Intent intent = new Intent(context, (Class<?>) AJRAuthActivity.class);
        bundle.putBoolean(SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN, true);
        intent.putExtras(bundle);
        if (context instanceof AppCompatActivity) {
            ((AppCompatActivity) context).startActivityForResult(intent, 233);
        } else {
            context.startActivity(intent);
        }
    }

    @Override // p261ig.N1vNRFSd
    public void loadUrl(String urlOrAssetPath, Bundle bundle, String deeplinkData, boolean isTransparent, Context context) {
        Intrinsics.checkNotNullParameter(urlOrAssetPath, "urlOrAssetPath");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(deeplinkData, "deeplinkData");
        Intrinsics.checkNotNullParameter(context, "context");
        Objects.toString(bundle);
        String strOyaOvpOs = p261ig.LNd998w.bsO5Vo().oyaOvpOs();
        Intrinsics.checkNotNullExpressionValue(strOyaOvpOs, "getH5LoginPageUrl(...)");
        if (StringsKt.contains$default((CharSequence) urlOrAssetPath, (CharSequence) strOyaOvpOs, false, 2, (Object) null)) {
            PhoenixManager.INSTANCE.addAlwaysActiveSubscriberBridges(CollectionsKt.arrayListOf("paytmOauthAppBackgroundState", "paytmOauthClientSignatureBackground"));
        }
        bundle.putBoolean(IS_DARK_MODE, true);
        UjGBKKw.qLLw0g().n84TFkA9(ErrorUtility.AUTH, "86b957da98ca491aa8ca8a49fcfdfdcf", urlOrAssetPath, bundle, deeplinkData, isTransparent, context);
    }

    @Override // p261ig.N1vNRFSd
    public void logHawEyeEvent(p475pg.Gyx10a hawkEyeModel) {
        if (hawkEyeModel != null) {
            PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
            n1vNRFSd.vBYu1(hawkEyeModel.rjljd6i());
            n1vNRFSd.iqeJCB(hawkEyeModel.osx7Pl0E());
            n1vNRFSd.qTUhfZ(hawkEyeModel.dUI84());
            n1vNRFSd.tV9jQB5(hawkEyeModel.zDWsfFRp());
            n1vNRFSd.pIeOLUO0(hawkEyeModel.eszJ2B0a());
            n1vNRFSd.cNOKsX(hawkEyeModel.aXYSYCVY());
            n1vNRFSd.pfHToxF(hawkEyeModel.eLbhX59K());
            n1vNRFSd.hykDcAq(hawkEyeModel.oZ7qYn());
            n1vNRFSd.bYzRfh(hawkEyeModel.ivfTYNl());
            hawkEyeModel.zDWsfFRp();
            hawkEyeModel.eszJ2B0a();
            hawkEyeModel.eLbhX59K();
            hawkEyeModel.oZ7qYn();
            hawkEyeModel.dUI84();
            hawkEyeModel.osx7Pl0E();
            hawkEyeModel.aXYSYCVY();
            hawkEyeModel.ivfTYNl();
            PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, getApplicationContext());
        }
    }

    @Override // p261ig.N1vNRFSd
    public void markPreviewCompleted() {
        CPitRVD.eszJ2B0a.eszJ2B0a(CJRJarvisApplication.INSTANCE.aXYSYCVY()).eImdmIyv("isPreviewCompleted", true, false);
    }

    @Override // p261ig.N1vNRFSd
    public void onLogout(Activity activity, boolean b10, VolleyError volleyError) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        p227hc.LNd998w.uYRSwDm(OauthModule.uTIfLNK0().getApplicationContext(), null);
        p227hc.LNd998w.rJCQt16(activity, b10, volleyError, false);
    }

    public void openChooseLaguageScreen(Activity activity, int i10) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        p745yi.MY3jR.eszJ2B0a(activity, "paytmmp://mini-app?aId=940542f833d04ec0a712172bb1ca6ea2&data=eyJwYXJhbXMiOiI/bGFuZGluZz10cnVlIiwicGF0aCI6Ii9oNXNldHRpbmdzL3YxL2luZGV4Lmh0bWwjL3NldHRpbmdzL3ByZWZlcnJlZC1sYW5ndWFnZSJ9");
    }

    @Override // p261ig.N1vNRFSd
    public void openHomePage(Context context, boolean isForgotPassword, String gaPreviousScreen, boolean isStartLogin, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intent intentELbhX59K = YcaGN.eszJ2B0a.eLbhX59K(context);
        String string = bundle.getString(SFMiYa.COUNTLY_KEY_MOBILE_NUMBER);
        if (string == null) {
            string = "";
        }
        String string2 = bundle.getString("deep_link");
        String str = string2 != null ? string2 : "";
        if (string.length() > 0) {
            intentELbhX59K.putExtra("mobileNumber", string);
        }
        if (str.length() > 0) {
            intentELbhX59K.putExtra("urlToCheck", bundle.getString("deep_link"));
            intentELbhX59K.putExtra(SFMiYa.INTENT_EXTRA_START_LOGIN, false);
        } else {
            intentELbhX59K.putExtra(SFMiYa.INTENT_EXTRA_START_LOGIN, isStartLogin);
        }
        intentELbhX59K.addFlags(67108864);
        intentELbhX59K.addFlags(268435456);
        intentELbhX59K.addFlags(536870912);
        intentELbhX59K.putExtra(SFMiYa.OAUTH_EXTRA_PREVIOUS_SCREEN_NAME, gaPreviousScreen);
        intentELbhX59K.putExtra(SFMiYa.OAUTH_EXTRA_FORGOT_PWD, isForgotPassword);
        intentELbhX59K.putExtra("resultant fragment type", SFMiYa.URL_TYPE_FEATURED);
        intentELbhX59K.putExtra(SFMiYa.EXTRA_INTENT_RESULTANT_FRAGMENT_POSITION, 0);
        CJRJarvisApplication.INSTANCE.aXYSYCVY().startActivity(intentELbhX59K);
    }

    @Override // p261ig.N1vNRFSd
    public void openProfileActivity(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        p745yi.MY3jR.aXYSYCVY(context, "paytmmp://mini-app?aId=c16ff022b4bd1378ca02214ec26e41250ed5b542&data=eyJwYXJhbXMiOiIiLCJwYXRoIjoiL2g1LXNldHRpbmdzdnVlL3YyL2luZGV4Lmh0bWwjL2g1LXNldHRpbmdzL3Byb2ZpbGUtcGFnZSIsInNwYXJhbXMiOnsic2hvd1RpdGxlQmFyIjp0cnVlLCJkZWZhdWx0VGl0bGUiOiJQcm9maWxlIn19&url=https://webappsstatic.paytm.com");
    }

    @Override // p261ig.N1vNRFSd
    public p261ig.HicDZW provideOathModuleConfig() {
        p261ig.HicDZW hicDZWBsO5Vo = new ig.HicDZW.MY3jR().eImdmIyv(Lx1jI.m7KrVcu()).eTQUrp(p480pl.MY3jR.mTWLV()).mK94T(p480pl.MY3jR.mTWLV()).nyeBEo("asasK/GTt2i").sMxPLer(!p480pl.MY3jR.uYRSwDm()).c1pvtY().bsO5Vo();
        Intrinsics.checkNotNullExpressionValue(hicDZWBsO5Vo, "build(...)");
        return hicDZWBsO5Vo;
    }

    @Override // p261ig.N1vNRFSd
    public void publishEventFluxEvent(EventType eventType, boolean eventValue) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        eventType.name();
        p135ec.N1vNRFSd.njNibPNp.eszJ2B0a(eventType, new GU39Hcg(eventValue));
    }

    @Override // p261ig.N1vNRFSd
    public void publishEventFluxJson(String eventValue) throws JSONException {
        Intrinsics.checkNotNullParameter(eventValue, "eventValue");
        JSONObject jSONObject = new JSONObject();
        EventType eventType = EventType.EVENT_PHOENIX;
        jSONObject.put("brKey", eventType.getValue());
        jSONObject.put("brData", eventValue);
        Mi.AAnYcst aAnYcst = Mi.AAnYcst.njNibPNp;
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        aAnYcst.eszJ2B0a(eventType, string);
    }

    @Override // p261ig.N1vNRFSd
    public void pushOAuthHealthLog(String traceName, long customValueMs, long outcomeCode, boolean cachedResponse, String failureReason, String flowName) {
        Intrinsics.checkNotNullParameter(traceName, "traceName");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        HashMap map = new HashMap();
        map.put("flowName", flowName);
        map.put("tn", traceName);
        map.put("customValue", Integer.valueOf((int) customValueMs));
        map.put("customValue1", Integer.valueOf((int) outcomeCode));
        map.put("cr", Boolean.valueOf(cachedResponse));
        if (failureReason != null && !StringsKt.isBlank(failureReason)) {
            map.put("customMessage", failureReason);
        }
        Ad.MY3jR mY3jREszJ2B0a = new Ad.MY3jR().eszJ2B0a(map);
        Context applicationContext = getApplicationContext();
        PI2oT3rO.RFQ3AA8 rfq3aa8 = PI2oT3rO.RFQ3AA8.HealthLog;
        String stringValue = rfq3aa8.stringValue;
        Intrinsics.checkNotNullExpressionValue(stringValue, "stringValue");
        String strELbhX59K = mY3jREszJ2B0a.eLbhX59K(applicationContext, stringValue);
        Ad.AAnYcst aAnYcst = Ad.AAnYcst.eszJ2B0a;
        CJRJarvisApplication cJRJarvisApplicationAXYSYCVY = CJRJarvisApplication.INSTANCE.aXYSYCVY();
        String stringValue2 = rfq3aa8.stringValue;
        Intrinsics.checkNotNullExpressionValue(stringValue2, "stringValue");
        aAnYcst.osx7Pl0E(strELbhX59K, cJRJarvisApplicationAXYSYCVY, stringValue2);
    }

    @Override // p261ig.N1vNRFSd
    public void pushTracesToHawkeye(D7.AAnYcst hawkeyeTrace, String verticalName) {
        Intrinsics.checkNotNullParameter(hawkeyeTrace, "hawkeyeTrace");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        hawkeyeTrace.getTraceSessionId();
        hawkeyeTrace.getFlowName();
        hawkeyeTrace.getTraceName();
        hawkeyeTrace.getTraceTime();
        hawkeyeTrace.getTraceGroupName();
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.vBYu1(verticalName);
        n1vNRFSd.kuaYnerb(hawkeyeTrace);
        PI2oT3rO.qLLw0g(n1vNRFSd, PBHawkeyeErrorHandler.PERF_LOG, CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    @Override // p261ig.N1vNRFSd
    public void resetSimChangedPromptAttributes(Activity activity) {
        JQAVH.eszJ2B0a.uYRSwDm(activity);
    }

    @Override // p261ig.N1vNRFSd
    public void saveEncryptedSSOToken(String encryptedToken) {
        O0DWnU.rJCQt16(encryptedToken);
    }

    @Override // p261ig.N1vNRFSd
    public void saveIntegrityHeadersAndResetIntegrityCheck(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        p585t5.JQAVH.eszJ2B0a.rtsRj(OauthModule.uTIfLNK0().getApplicationContext(), json);
        Q5.AAnYcst.eszJ2B0a.rjljd6i(OauthModule.uTIfLNK0().getApplicationContext());
    }

    @Override // p261ig.N1vNRFSd
    public void saveSSOToken(String token) {
        CPitRVD.MY3jR mY3jR = CPitRVD.eszJ2B0a;
        CJRJarvisApplication.Companion companion = CJRJarvisApplication.INSTANCE;
        mY3jR.eszJ2B0a(companion.aXYSYCVY()).wtGiK9b("sso_token=", token, false);
        C6.AAnYcst aAnYcstAXYSYCVY = mY3jR.aXYSYCVY(companion.aXYSYCVY());
        String TOKEN_ID_SMS = SFMiYa.TOKEN_ID_SMS;
        Intrinsics.checkNotNullExpressionValue(TOKEN_ID_SMS, "TOKEN_ID_SMS");
        aAnYcstAXYSYCVY.wtGiK9b(TOKEN_ID_SMS, token, true);
    }

    @Override // p261ig.N1vNRFSd
    public void saveWalletScopeToken(String scope, String walletToken, long walletTokenExpiry) {
        O0DWnU.n84TFkA9(walletToken);
        O0DWnU.bsO5Vo(walletTokenExpiry);
    }

    @Override // p261ig.N1vNRFSd
    public void sendDataOnSubscribedJSBridgeEvent(String bridgeName, JSONObject dataObject) throws JSONException {
        Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
        Intrinsics.checkNotNullParameter(dataObject, "dataObject");
        Objects.toString(dataObject);
        PhoenixManager.sendDataOnSubscribeEvent(bridgeName, dataObject, OauthModule.uTIfLNK0().getApplicationContext());
    }

    @Override // p261ig.N1vNRFSd
    public void sendGAMultipleLabelEvent(Context context, String category, String action, ArrayList<String> labels, String value, String screenName, String verticalId, ArrayList<String> highCardinalities) {
        CJRUrlUtmData utmData;
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        Objects.toString(labels);
        String strAXYSYCVY = ZnYtB8l.eszJ2B0a.aXYSYCVY();
        ArrayList<String> arrayList = labels == null ? new ArrayList<>() : labels;
        if (highCardinalities == null) {
            new ArrayList();
        }
        if (!p497q7.LNd998w.iQPti(getApplicationContext()) && (Intrinsics.areEqual(category, "login_signup") || Intrinsics.areEqual(category, "login") || Intrinsics.areEqual(category, "signup"))) {
            arrayList.add(0, H8UuVVi.eszJ2B0a.eszJ2B0a(getApplicationContext(), OAuthPreferenceHelper.eszJ2B0a.oZ7qYn()) ? "location_flow_enabled" : "location_flow_disabled");
            while (arrayList.size() < 5) {
                arrayList.add("");
            }
            String str = "permission_guard_visible:" + p261ig.LNd998w.bsO5Vo().kuaYnerb() + "/oauth_hide_proceed_anyway_cta:" + p261ig.LNd998w.bsO5Vo().sxIF4R1();
            String str2 = arrayList.get(4);
            Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
            if (str2.length() != 0) {
                str = ((Object) arrayList.get(4)) + "/" + str;
            }
            arrayList.set(4, str);
        }
        if (!Intrinsics.areEqual(action, "login_screen_invoked")) {
            EY5bX.eszJ2B0a(arrayList);
        }
        ArrayList<String> arrayListD3penA = OAuthUtils.d3penA(arrayList, category, strAXYSYCVY, StringsKt.equals("OAUTH_H5", verticalId, true));
        HashMap map = new HashMap();
        map.put("event_category", category);
        map.put("event_action", action);
        map.put("event_value", value);
        map.put("screenName", screenName);
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = "VERTICAL_NAME".toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (verticalId == null) {
            verticalId = "oauth";
        }
        map.put(lowerCase, verticalId);
        if ((Intrinsics.areEqual(screenName, "/deb_deeplink") || Intrinsics.areEqual(action, "device_binding_check_done")) && ((Intrinsics.areEqual(category, "deb_deeplink") || Intrinsics.areEqual(category, "deb_service")) && (utmData = CJRJarvisApplication.INSTANCE.aXYSYCVY().getUtmData()) != null)) {
            map.put("utm_source", utmData.getUtmSource());
            map.put("utm_campaign", utmData.getUtmCampaign());
            map.put("utm_medium", utmData.getUtmMedium());
        }
        updatePulseData(arrayListD3penA, "event_label", map);
        updatePulseData(highCardinalities, "pulse_hc", map);
        net.one97.paytm.gtm.LNd998w.jwHWK("custom_event", map, getApplicationContext());
        if (StringsKt.contains$default((CharSequence) action, (CharSequence) "device_integrity_", false, 2, (Object) null)) {
            p066c2.MY3jR.zDWsfFRp();
        }
        Objects.toString(labels);
    }

    @Override // p261ig.N1vNRFSd
    public void sendOpenScreenWithDeviceInfo(String screenName, String vertical, Context context) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        Intrinsics.checkNotNullParameter(context, "context");
        net.one97.paytm.gtm.LNd998w.wsnPLH(screenName, vertical, context);
    }

    public void setHomeBannerOnLoginSignup(RecyclerView recyclerView, RkdvoZ lifecycleOwner, VaiTyLF viewModelStoreOwner, String url) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
        Intrinsics.checkNotNullParameter(url, "url");
        String strAXYSYCVY = Lx1jI.aXYSYCVY(getApplicationContext(), url);
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        SFManager.Companion companion = SFManager.INSTANCE;
        Intrinsics.checkNotNull(strAXYSYCVY);
        SFContainer companion2 = companion.getInstance(viewModelStoreOwner, new SFContainerModel(strAXYSYCVY, SFMiYa.AUTH, CJRCommonNetworkCall.VerticalId.AUTH, (SFUtils.BannerOrientation) null, 0, 24, (DefaultConstructorMarker) null));
        if (companion2.getPreviousHomeResponse() == null) {
            SFContainer.DefaultImpls.getStoreFrontReponse$default(companion2.setLifecycleComponents(new SFLifeCycleDataModel(lifecycleOwner, recyclerView, (SFRVHybridAdapter) null, (StoreFrontGAHandler) null, (CustomAction) null, (IGAEnableListener) null, 60, (DefaultConstructorMarker) null)).attachObserver(rfq3aa8, true), null, null, 3, null);
            return;
        }
        companion2.setLifecycleComponents(new SFLifeCycleDataModel(lifecycleOwner, recyclerView, (SFRVHybridAdapter) null, (StoreFrontGAHandler) null, (CustomAction) null, (IGAEnableListener) null, 60, (DefaultConstructorMarker) null)).attachObserver(rfq3aa8, true);
    }

    @Override // p261ig.N1vNRFSd
    public /* bridge */ /* synthetic */ boolean shouldBlockNativeLoginProceedForThreat() {
        return super.shouldBlockNativeLoginProceedForThreat();
    }

    @Override // p261ig.N1vNRFSd
    public void signOutAndLogin(Activity activity, boolean showLoginScreen, OAuthUtils.GU39Hcg screenType) {
        if (screenType == OAuthUtils.GU39Hcg.SESSION_TIME_OUT) {
            if (activity != null) {
                activity.finish();
            }
            LzHtV.eLbhX59K().eszJ2B0a();
        } else {
            OauthModule.osx7Pl0E(null, new LNd998w(), Boolean.TRUE);
            p227hc.LNd998w.rJCQt16(activity, false, null, false);
            Lx1jI.vvJ24K(activity, System.currentTimeMillis());
        }
        if (showLoginScreen) {
            openHomePage(getApplicationContext(), false, "", true, new Bundle());
        }
    }

    @Override // p261ig.N1vNRFSd
    public D7.RFQ3AA8 startFirebaseTrace(String traceName) {
        Intrinsics.checkNotNullParameter(traceName, "traceName");
        D7.RFQ3AA8.MY3jR mY3jR = D7.RFQ3AA8.rjljd6i;
        List listListOf = CollectionsKt.listOf(D7.MY3jR.FIREBASE);
        String GTM_SCREEN_NAME_OATH = Ac.RFQ3AA8.GTM_SCREEN_NAME_OATH;
        Intrinsics.checkNotNullExpressionValue(GTM_SCREEN_NAME_OATH, "GTM_SCREEN_NAME_OATH");
        D7.RFQ3AA8 rfq3aa8AXYSYCVY = mY3jR.aXYSYCVY(new D7.GU39Hcg("login", "login", listListOf, GTM_SCREEN_NAME_OATH));
        rfq3aa8AXYSYCVY.uTIfLNK0(traceName);
        return rfq3aa8AXYSYCVY;
    }

    @Override // p261ig.N1vNRFSd
    public void stopFirebaseTrace(D7.RFQ3AA8 firebaseTrace) {
        Objects.toString(firebaseTrace != null ? firebaseTrace.dUI84() : null);
        if (firebaseTrace != null) {
            D7.W7Cnq5.MY3jR.eszJ2B0a(firebaseTrace, false, 1, null);
        }
    }

    @Override // p261ig.N1vNRFSd
    public void subscribeAllJSBridgeEvent(ArrayList<String> eventNames) {
        Intrinsics.checkNotNullParameter(eventNames, "eventNames");
        PhoenixManager.addSubscribeBridges(eventNames);
    }

    @Override // p261ig.N1vNRFSd
    public void unsubscribeAllJSBridgeEvent(ArrayList<String> eventNames) {
        Intrinsics.checkNotNullParameter(eventNames, "eventNames");
        Iterator<String> it2 = eventNames.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            String next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            PhoenixManager.removeSubScribeBridges(next);
        }
    }

    @Override // p261ig.N1vNRFSd
    public void updateConsentInUPS(HashMap<String, Boolean> consentKeyMap, HicDZW.MY3jR listener, boolean immediateSync) {
        Intrinsics.checkNotNullParameter(consentKeyMap, "consentKeyMap");
        Intrinsics.checkNotNullParameter(listener, "listener");
        UpsConsentRepository.INSTANCE.updateConsent(consentKeyMap, immediateSync, new N1vNRFSd(listener));
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class LNd998w implements PaytmCommonApiListener {
        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        }
    }

    @Override // p261ig.N1vNRFSd
    public void clearData(Context context) {
    }
}

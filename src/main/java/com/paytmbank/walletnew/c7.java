package com.paytmbank.walletnew;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.walletnew.passbook.beans.CJRSubWallet;
import com.paytmbank.walletnew.passbook.genericPassbook.activity.PassbookL2Activity;
import com.paytmbank.walletnew.passbook.main.entity.MultiSubWallet;
import com.paytmbank.walletnew.passbook.subWallet.PassbookSubwalletActivity;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.CJRFetchUserDetailsManager;
import com.paytmbank.walletnew.utilitycommon.CJRWalletUtility;
import com.paytmbank.walletnew.utilitycommon.CustomAmountTextInputEditText;
import com.paytmbank.walletnew.utilitycommon.GAConstants;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import com.paytmbank.walletnew.utilitycommon.IAddMoneyListener;
import com.paytmbank.walletnew.utilitycommon.P2bListenerProvider;
import com.paytmbank.walletnew.utilitycommon.PassbookType;
import com.paytmbank.walletnew.utilitycommon.ShimmerFrameLayout;
import com.paytmbank.walletnew.utilitycommon.UtilsConstants;
import com.paytmbank.walletnew.utilitycommon.WalletPasscodeSetStatus;
import com.paytmbank.walletnew.utilitycommon.c;
import com.paytmbank.walletnew.utilitycommon.d;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import com.paytmbank.walletnew.walletlanding.model.AMSubWallet;
import com.paytmbank.walletnew.walletlanding.model.CJRUserDetailsResponse;
import com.paytmbank.walletnew.walletlanding.model.FetchUserDetailsIntent;
import com.paytmbank.walletnew.walletlanding.model.HawkEyeFlowName;
import com.paytmbank.walletnew.walletlanding.model.WalletCommonErrorRes;
import com.paytmbank.walletnew.walletlanding.view.AddMoneyNewActivity;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.wallet.UserWalletFreezeDetails;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5BroadcastPlugin;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.fragment.SFBaseFragment;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p184g0.JD.AKXHYEfN;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u008c\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bC\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001e\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\r\u001a\u00020\f2\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u00020\u000f2\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u0005J#\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0012H\u0002¢\u0006\u0004\b$\u0010\u0005J\u001d\u0010(\u001a\u00020\u00122\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0012H\u0002¢\u0006\u0004\b*\u0010\u0005J\u000f\u0010+\u001a\u00020\u0012H\u0002¢\u0006\u0004\b+\u0010\u0005J\u0017\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0016H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0012H\u0002¢\u0006\u0004\b3\u0010\u0005J\u0017\u00106\u001a\u00020\u00122\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0012H\u0002¢\u0006\u0004\b8\u0010\u0005J\u000f\u00109\u001a\u00020\u0012H\u0002¢\u0006\u0004\b9\u0010\u0005J\u000f\u0010:\u001a\u00020\u0012H\u0002¢\u0006\u0004\b:\u0010\u0005J\u000f\u0010;\u001a\u00020\u0012H\u0002¢\u0006\u0004\b;\u0010\u0005J\u0017\u0010=\u001a\u00020\u00122\u0006\u0010<\u001a\u00020\u001dH\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\u00122\u0006\u0010<\u001a\u00020\u001dH\u0002¢\u0006\u0004\b?\u0010>J\u0017\u0010@\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b@\u0010AJ)\u0010E\u001a\u00020\u00122\u0006\u0010B\u001a\u00020\u001d2\u0006\u0010C\u001a\u00020\u001d2\b\u0010D\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\bE\u0010FJ!\u0010K\u001a\u00020\u00122\u0006\u0010H\u001a\u00020G2\b\b\u0002\u0010J\u001a\u00020IH\u0002¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u0012H\u0002¢\u0006\u0004\bM\u0010\u0005J\u000f\u0010N\u001a\u00020\u0012H\u0002¢\u0006\u0004\bN\u0010\u0005J\u000f\u0010O\u001a\u00020\u0016H\u0002¢\u0006\u0004\bO\u00102J\u000f\u0010P\u001a\u00020\u0012H\u0002¢\u0006\u0004\bP\u0010\u0005J\u000f\u0010Q\u001a\u00020\u0012H\u0002¢\u0006\u0004\bQ\u0010\u0005J\u000f\u0010R\u001a\u00020\u0012H\u0002¢\u0006\u0004\bR\u0010\u0005J\u000f\u0010S\u001a\u00020\u0012H\u0002¢\u0006\u0004\bS\u0010\u0005J\u000f\u0010T\u001a\u00020\u0012H\u0002¢\u0006\u0004\bT\u0010\u0005J\u000f\u0010U\u001a\u00020\u0012H\u0002¢\u0006\u0004\bU\u0010\u0005J\u000f\u0010V\u001a\u00020\u0012H\u0002¢\u0006\u0004\bV\u0010\u0005J\u000f\u0010W\u001a\u00020\u0012H\u0002¢\u0006\u0004\bW\u0010\u0005J\u000f\u0010X\u001a\u00020\u0016H\u0002¢\u0006\u0004\bX\u00102J\u0017\u0010Z\u001a\u00020\u00122\u0006\u0010Y\u001a\u00020\u0016H\u0002¢\u0006\u0004\bZ\u0010\u0019J\u0017\u0010[\u001a\u00020\u00122\u0006\u0010Y\u001a\u00020\u0016H\u0002¢\u0006\u0004\b[\u0010\u0019J\u0017\u0010\\\u001a\u00020\u00122\u0006\u0010H\u001a\u00020GH\u0002¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\u0012H\u0002¢\u0006\u0004\b^\u0010\u0005J\u000f\u0010_\u001a\u00020\u0012H\u0002¢\u0006\u0004\b_\u0010\u0005J\u000f\u0010`\u001a\u00020\u0012H\u0002¢\u0006\u0004\b`\u0010\u0005J\u0019\u0010b\u001a\u00020\u00122\b\u0010a\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\bb\u0010cJ\u0017\u0010e\u001a\u00020\u00122\u0006\u0010d\u001a\u00020\u0016H\u0002¢\u0006\u0004\be\u0010\u0019J\u0019\u0010f\u001a\u00020\u00122\b\u0010a\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\bf\u0010cJ\u0017\u0010h\u001a\u00020\u00122\u0006\u0010g\u001a\u00020&H\u0002¢\u0006\u0004\bh\u0010cJ\u0017\u0010i\u001a\u00020\u00122\u0006\u0010g\u001a\u00020&H\u0002¢\u0006\u0004\bi\u0010cJ\u0019\u0010j\u001a\u00020\u00122\b\u0010a\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\bj\u0010cJ\u000f\u0010k\u001a\u00020\u0012H\u0002¢\u0006\u0004\bk\u0010\u0005J\u0019\u0010n\u001a\u00020\u00122\b\u0010m\u001a\u0004\u0018\u00010lH\u0002¢\u0006\u0004\bn\u0010oJ\u000f\u0010p\u001a\u00020\u0012H\u0002¢\u0006\u0004\bp\u0010\u0005J\u0017\u0010r\u001a\u00020\u00122\u0006\u0010q\u001a\u00020lH\u0002¢\u0006\u0004\br\u0010oJ\u001f\u0010v\u001a\u00020\u00122\u000e\u0010u\u001a\n\u0018\u00010sj\u0004\u0018\u0001`tH\u0002¢\u0006\u0004\bv\u0010wJ\u000f\u0010x\u001a\u00020\u0012H\u0002¢\u0006\u0004\bx\u0010\u0005J\u000f\u0010y\u001a\u00020\u0012H\u0002¢\u0006\u0004\by\u0010\u0005J\u000f\u0010z\u001a\u00020\u0012H\u0002¢\u0006\u0004\bz\u0010\u0005J\u000f\u0010{\u001a\u00020\u0012H\u0002¢\u0006\u0004\b{\u0010\u0005J \u0010\u007f\u001a\u00020\u00122\u000e\u0010~\u001a\n\u0018\u00010|j\u0004\u0018\u0001`}H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0011\u0010\u0081\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0081\u0001\u0010\u0005J\u0011\u0010\u0082\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0082\u0001\u0010\u0005J\u0011\u0010\u0083\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0083\u0001\u0010\u0005J\u0011\u0010\u0084\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0084\u0001\u0010\u0005J\u0011\u0010\u0085\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0085\u0001\u0010\u0005J\u0011\u0010\u0086\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0086\u0001\u0010\u0005J\u0011\u0010\u0087\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0087\u0001\u0010\u0005J\u0011\u0010\u0088\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0088\u0001\u0010\u0005J\u0011\u0010\u0089\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0089\u0001\u0010\u0005J\u0011\u0010\u008a\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u008a\u0001\u0010\u0005J\u0011\u0010\u008b\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u008b\u0001\u0010\u0005J\u001a\u0010\u008d\u0001\u001a\u00020\u00122\u0007\u0010\u008c\u0001\u001a\u00020&H\u0002¢\u0006\u0005\b\u008d\u0001\u0010cJ\u0011\u0010\u008e\u0001\u001a\u00020\u0016H\u0002¢\u0006\u0005\b\u008e\u0001\u00102J6\u0010\u0095\u0001\u001a\u0004\u0018\u00010.2\b\u0010\u0090\u0001\u001a\u00030\u008f\u00012\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0091\u00012\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0093\u0001H\u0016¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u000f\u0010\u0097\u0001\u001a\u00020\u0012¢\u0006\u0005\b\u0097\u0001\u0010\u0005J\u000f\u0010\u0098\u0001\u001a\u00020\u0012¢\u0006\u0005\b\u0098\u0001\u0010\u0005J\u0011\u0010\u0099\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u0099\u0001\u0010\u0005J\u0011\u0010\u009a\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u009a\u0001\u0010\u0005J\u0018\u0010\u009d\u0001\u001a\b0\u009b\u0001j\u0003`\u009c\u0001H\u0014¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u0013\u0010 \u0001\u001a\u00030\u009f\u0001H\u0014¢\u0006\u0006\b \u0001\u0010¡\u0001J\u0013\u0010£\u0001\u001a\u00030¢\u0001H\u0014¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u001f\u0010¨\u0001\u001a\u000f\u0012\u0005\u0012\u00030¦\u00010¥\u0001j\u0003`§\u0001H\u0014¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0011\u0010ª\u0001\u001a\u00020\u0012H\u0014¢\u0006\u0005\bª\u0001\u0010\u0005J\u0011\u0010«\u0001\u001a\u00020\u0012H\u0014¢\u0006\u0005\b«\u0001\u0010\u0005J\u0011\u0010¬\u0001\u001a\u00020\u0012H\u0014¢\u0006\u0005\b¬\u0001\u0010\u0005J\u0011\u0010\u00ad\u0001\u001a\u00020\u0012H\u0014¢\u0006\u0005\b\u00ad\u0001\u0010\u0005J\u0011\u0010®\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\b®\u0001\u00102J\u0011\u0010¯\u0001\u001a\u00020\u0016H\u0014¢\u0006\u0005\b¯\u0001\u00102J\u0011\u0010°\u0001\u001a\u00020\u0012H\u0014¢\u0006\u0005\b°\u0001\u0010\u0005J\u0011\u0010±\u0001\u001a\u00020\u0016H\u0014¢\u0006\u0005\b±\u0001\u00102J\u0011\u0010²\u0001\u001a\u00020\u0016H\u0014¢\u0006\u0005\b²\u0001\u00102J\u001e\u0010³\u0001\u001a\u00020\u00122\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0093\u0001H\u0016¢\u0006\u0006\b³\u0001\u0010´\u0001J\u0013\u0010?\u001a\u0005\u0018\u00010µ\u0001H\u0016¢\u0006\u0005\b?\u0010¶\u0001J\u0011\u0010·\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\b·\u0001\u00102J\u001a\u0010¸\u0001\u001a\u00020\u00122\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0006\b¸\u0001\u0010¹\u0001J\u0011\u0010º\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\bº\u0001\u00102J\u0018\u0010?\u001a\u00020\u00122\u0007\u0010»\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0004\b?\u0010\u0019J\u001a\u0010¼\u0001\u001a\u00020\u00122\u0007\u0010»\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\b¼\u0001\u0010\u0019J\u0011\u0010½\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\b½\u0001\u00102J\u001a\u0010¾\u0001\u001a\u00020\u00122\u0007\u0010»\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\b¾\u0001\u0010\u0019J\u0011\u0010¿\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\b¿\u0001\u00102J\u0019\u0010Á\u0001\u001a\t\u0012\u0004\u0012\u00020\u001d0À\u0001H\u0016¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J9\u0010Æ\u0001\u001a\u00020\u00122\b\u0010Ä\u0001\u001a\u00030Ã\u00012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\t\u0010Å\u0001\u001a\u0004\u0018\u00010\u001d2\b\u0010D\u001a\u0004\u0018\u00010&¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J-\u0010É\u0001\u001a\u00020\u00122\b\u0010Ä\u0001\u001a\u00030Ã\u00012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0007\u0010È\u0001\u001a\u00020\u001f¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001J*\u0010Ì\u0001\u001a\u00020\u00122\u000e\u0010Ë\u0001\u001a\t\u0012\u0004\u0012\u00020\u001d0À\u00012\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0006\bÌ\u0001\u0010Í\u0001J\u0015\u0010Ï\u0001\u001a\u0005\u0018\u00010Î\u0001H\u0016¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J\u001a\u0010Ò\u0001\u001a\n\u0012\u0005\u0012\u00030Ñ\u00010À\u0001H\u0016¢\u0006\u0006\bÒ\u0001\u0010Â\u0001J\u0011\u0010Ó\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\bÓ\u0001\u00102J\u0014\u0010Ô\u0001\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0006\bÔ\u0001\u0010Õ\u0001J\u0011\u0010Ö\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\bÖ\u0001\u00102J\u0015\u0010Ø\u0001\u001a\u0005\u0018\u00010×\u0001H\u0016¢\u0006\u0006\bØ\u0001\u0010Ù\u0001J\u0011\u0010Ú\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\bÚ\u0001\u00102J\u001a\u0010Ö\u0001\u001a\u00020\u00122\u0007\u0010Û\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\bÖ\u0001\u0010\u0019J\u0011\u0010Ü\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\bÜ\u0001\u00102J\u001a\u0010Ø\u0001\u001a\u00020\u00122\u0007\u0010Ý\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\bØ\u0001\u0010\u0019J\u0014\u0010Þ\u0001\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0006\bÞ\u0001\u0010Õ\u0001J\u001a\u0010Ø\u0001\u001a\u00020\u00122\u0007\u0010\u008c\u0001\u001a\u00020&H\u0016¢\u0006\u0005\bØ\u0001\u0010cJ\u0012\u0010ß\u0001\u001a\u00020&H\u0016¢\u0006\u0006\bß\u0001\u0010Õ\u0001J\u0014\u0010à\u0001\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0006\bà\u0001\u0010Õ\u0001J\u0014\u0010á\u0001\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0006\bá\u0001\u0010Õ\u0001J\u001c\u0010Ö\u0001\u001a\u00020\u00122\t\u0010â\u0001\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0005\bÖ\u0001\u0010cJ\u001c\u0010ä\u0001\u001a\u00020\u00122\b\u0010ã\u0001\u001a\u00030µ\u0001H\u0016¢\u0006\u0006\bä\u0001\u0010å\u0001J\u001a\u0010ç\u0001\u001a\u00020\u00122\u0007\u0010æ\u0001\u001a\u00020&H\u0016¢\u0006\u0005\bç\u0001\u0010cJ6\u0010ì\u0001\u001a\u00020\u00122\u0007\u0010è\u0001\u001a\u00020&2\u0007\u0010é\u0001\u001a\u00020&2\u0007\u0010ê\u0001\u001a\u00020&2\u0007\u0010ë\u0001\u001a\u00020&H\u0016¢\u0006\u0006\bì\u0001\u0010í\u0001J\u001a\u0010î\u0001\u001a\u00020\u00122\u0007\u0010æ\u0001\u001a\u00020&H\u0016¢\u0006\u0005\bî\u0001\u0010cJ\u0011\u0010ï\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\bï\u0001\u0010\u0005J\u0011\u0010ð\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\bð\u0001\u0010\u0005J\u0010\u0010ñ\u0001\u001a\u00020&¢\u0006\u0006\bñ\u0001\u0010Õ\u0001J-\u0010ö\u0001\u001a\u00030õ\u00012\u0007\u0010ò\u0001\u001a\u00020&2\u000f\u0010ô\u0001\u001a\n\u0012\u0005\u0012\u00030ó\u00010À\u0001H\u0016¢\u0006\u0006\bö\u0001\u0010÷\u0001J\u001c\u0010Ò\u0001\u001a\u00020\u00122\t\u0010ø\u0001\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0005\bÒ\u0001\u0010cJL\u0010ý\u0001\u001a\u00020\u00122\u0007\u0010ù\u0001\u001a\u00020&2\t\u0010ú\u0001\u001a\u0004\u0018\u00010&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\u0016\u0010ü\u0001\u001a\u0011\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&\u0018\u00010û\u0001H\u0016¢\u0006\u0006\bý\u0001\u0010þ\u0001J4\u0010\u0080\u0002\u001a\u00020\u00122\t\u0010ú\u0001\u001a\u0004\u0018\u00010&2\u0007\u0010ÿ\u0001\u001a\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%H\u0016¢\u0006\u0006\b\u0080\u0002\u0010\u0081\u0002J\u001c\u0010·\u0001\u001a\u00020\u00122\t\u0010ú\u0001\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0005\b·\u0001\u0010cJ\u001a\u0010\u0082\u0002\u001a\u00020\u00122\u0007\u0010æ\u0001\u001a\u00020&H\u0016¢\u0006\u0005\b\u0082\u0002\u0010cJ\u001a\u0010?\u001a\u00020\u00122\t\u0010\u0083\u0002\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b?\u0010cJ\u0019\u0010\u0084\u0002\u001a\u00020\u00122\u0006\u0010q\u001a\u00020\u0016H\u0016¢\u0006\u0005\b\u0084\u0002\u0010\u0019J\u0019\u0010\u0085\u0002\u001a\u00020\u00122\u0006\u0010q\u001a\u00020\u0016H\u0016¢\u0006\u0005\b\u0085\u0002\u0010\u0019J!\u0010\u0089\u0002\u001a\u00020\u00122\r\u0010\u0088\u0002\u001a\b0\u0086\u0002j\u0003`\u0087\u0002H\u0016¢\u0006\u0006\b\u0089\u0002\u0010\u008a\u0002J\u0011\u0010ç\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\bç\u0001\u00102J\u0013\u0010\u008c\u0002\u001a\u00030\u008b\u0002H\u0016¢\u0006\u0006\b\u008c\u0002\u0010\u008d\u0002J\u0011\u0010\u008e\u0002\u001a\u00020\u0016H\u0016¢\u0006\u0005\b\u008e\u0002\u00102J\u0011\u0010\u008f\u0002\u001a\u00020\u0016H\u0016¢\u0006\u0005\b\u008f\u0002\u00102J\u0011\u0010\u0090\u0002\u001a\u00020\u0016H\u0016¢\u0006\u0005\b\u0090\u0002\u00102J\u000f\u0010\u0091\u0002\u001a\u00020\u0012¢\u0006\u0005\b\u0091\u0002\u0010\u0005J\u0011\u0010\u0092\u0002\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u0092\u0002\u0010\u0005J\u0011\u0010\u0093\u0002\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u0093\u0002\u0010\u0005J\u000f\u0010\u0094\u0002\u001a\u00020\u0012¢\u0006\u0005\b\u0094\u0002\u0010\u0005J\u000f\u0010\u0095\u0002\u001a\u00020\u0012¢\u0006\u0005\b\u0095\u0002\u0010\u0005J\u000f\u0010\u0096\u0002\u001a\u00020\u0012¢\u0006\u0005\b\u0096\u0002\u0010\u0005J\u001a\u0010\u0098\u0002\u001a\u00020\u00122\t\u0010\u0097\u0002\u001a\u0004\u0018\u00010&¢\u0006\u0005\b\u0098\u0002\u0010cJ\u000f\u0010\u0099\u0002\u001a\u00020\u0012¢\u0006\u0005\b\u0099\u0002\u0010\u0005J\u000f\u0010\u009a\u0002\u001a\u00020\u0012¢\u0006\u0005\b\u009a\u0002\u0010\u0005R \u0010\u009e\u0002\u001a\u000b \u009b\u0002*\u0004\u0018\u00010&0&8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0002\u0010\u009d\u0002R\u0019\u0010¡\u0002\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0002\u0010 \u0002R\u0019\u0010£\u0002\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0002\u0010\u009d\u0002R\u0019\u0010¥\u0002\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0002\u0010\u009d\u0002R\u0019\u0010¦\u0002\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0002\u0010\u009d\u0002R\u0019\u0010¨\u0002\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0002\u0010\u009d\u0002R\"\u0010¬\u0002\u001a\u000b\u0012\u0005\u0012\u00030©\u0002\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0002\u0010«\u0002R*\u0010°\u0002\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u00ad\u0002\u0010\u009d\u0002\u001a\u0006\b®\u0002\u0010Õ\u0001\"\u0005\b¯\u0002\u0010cR\u001a\u0010´\u0002\u001a\u00030±\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b²\u0002\u0010³\u0002R\u001c\u0010¸\u0002\u001a\u0005\u0018\u00010µ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0002\u0010·\u0002R\u001a\u0010¼\u0002\u001a\u00030¹\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bº\u0002\u0010»\u0002R\u001f\u0010¿\u0002\u001a\b0\u009b\u0001j\u0003`\u009c\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b½\u0002\u0010¾\u0002R\u001b\u0010Á\u0002\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0002\u0010\u009d\u0002R\u0019\u0010Ã\u0002\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0002\u0010 \u0002R\u0019\u0010Å\u0002\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0002\u0010 \u0002R\u001c\u0010É\u0002\u001a\u0005\u0018\u00010Æ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0002\u0010È\u0002R\u001c\u0010Ì\u0002\u001a\u0005\u0018\u00010Ê\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0001\u0010Ë\u0002R\u0019\u0010Î\u0002\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0002\u0010 \u0002R\u001c\u0010Ñ\u0002\u001a\u0005\u0018\u00010×\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0002\u0010Ð\u0002R\u0019\u0010Ó\u0002\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0002\u0010 \u0002R\u0019\u0010Õ\u0002\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÔ\u0002\u0010 \u0002R\u0019\u0010×\u0002\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0002\u0010 \u0002R\u0019\u0010Ú\u0002\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0002\u0010Ù\u0002R\u0019\u0010Ü\u0002\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0002\u0010Ù\u0002R\u0019\u0010Þ\u0002\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0002\u0010Ù\u0002R\u0019\u0010à\u0002\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0002\u0010Ù\u0002R\u0019\u0010â\u0002\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0002\u0010 \u0002R\u0019\u0010ä\u0002\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0002\u0010 \u0002R\u0019\u0010æ\u0002\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0002\u0010 \u0002R\u0019\u0010è\u0002\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0002\u0010 \u0002R\u001a\u0010a\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bé\u0002\u0010\u009d\u0002R \u0010ë\u0002\u001a\t\u0012\u0005\u0012\u00030©\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bê\u0002\u0010«\u0002R\u001b\u0010í\u0002\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0002\u0010\u009d\u0002R*\u0010ñ\u0002\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bî\u0002\u0010\u009d\u0002\u001a\u0006\bï\u0002\u0010Õ\u0001\"\u0005\bð\u0002\u0010cR'\u0010ó\u0002\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bò\u0002\u0010 \u0002\u001a\u0005\bó\u0002\u00102\"\u0005\bô\u0002\u0010\u0019R'\u0010ö\u0002\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bõ\u0002\u0010 \u0002\u001a\u0005\bö\u0002\u00102\"\u0005\b÷\u0002\u0010\u0019R'\u0010ù\u0002\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bø\u0002\u0010 \u0002\u001a\u0005\bù\u0002\u00102\"\u0005\bú\u0002\u0010\u0019R'\u0010ü\u0002\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bû\u0002\u0010 \u0002\u001a\u0005\bü\u0002\u00102\"\u0005\bý\u0002\u0010\u0019R\u0019\u0010ÿ\u0002\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bþ\u0002\u0010\u009d\u0002R\u0019\u0010\u0081\u0003\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0003\u0010\u009d\u0002R\u0019\u0010\u0083\u0003\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0003\u0010Ù\u0002R\u0019\u0010\u0085\u0003\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0003\u0010\u009d\u0002R\u0019\u0010\u0087\u0003\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0003\u0010 \u0002R\u0019\u0010\u0089\u0003\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0003\u0010 \u0002R\u0019\u0010\u008b\u0003\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0003\u0010 \u0002R\u0019\u0010\u008d\u0003\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0003\u0010 \u0002R*\u0010\u0095\u0003\u001a\u00030\u008e\u00038\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u008f\u0003\u0010\u0090\u0003\u001a\u0006\b\u0091\u0003\u0010\u0092\u0003\"\u0006\b\u0093\u0003\u0010\u0094\u0003R\u001c\u0010\u0099\u0003\u001a\u0005\u0018\u00010\u0096\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0003\u0010\u0098\u0003R\u0019\u0010\u009b\u0003\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0003\u0010 \u0002R\u001a\u0010\u009e\u0003\u001a\u00030\u008b\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0003\u0010\u009d\u0003R\u0019\u0010 \u0003\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0003\u0010 \u0002R\u0019\u0010¢\u0003\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0003\u0010 \u0002R\u001a\u0010¦\u0003\u001a\u00030£\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0003\u0010¥\u0003R\u0019\u0010¨\u0003\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0003\u0010Ù\u0002R\u0019\u0010ª\u0003\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0003\u0010 \u0002R\u0019\u0010¬\u0003\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0003\u0010 \u0002R\u0019\u0010®\u0003\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0003\u0010 \u0002R\u0019\u0010°\u0003\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0003\u0010 \u0002R\u0019\u0010²\u0003\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0003\u0010 \u0002R\u001b\u0010´\u0003\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0003\u0010\u009d\u0002R+\u0010»\u0003\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bµ\u0003\u0010¶\u0003\u001a\u0006\b·\u0003\u0010¸\u0003\"\u0006\b¹\u0003\u0010º\u0003R\u001b\u0010½\u0003\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0003\u0010\u009d\u0002R'\u0010¿\u0003\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¾\u0003\u0010 \u0002\u001a\u0005\b¿\u0003\u00102\"\u0005\bÀ\u0003\u0010\u0019¨\u0006Á\u0003"}, d2 = {"Lcom/paytmbank/walletnew/c7;", "Lnet/one97/storefront/view/fragment/SFBaseFragment;", "Lcom/paytmbank/walletnew/walletlibalias/WalletSFBaseFragment;", "Lcom/paytmbank/walletnew/UHllT;", "<init>", "()V", "Lnet/one97/storefront/modal/sfcommon/View;", "Lcom/paytmbank/walletnew/walletlibalias/WalletStoreFrontView;", SFConstants.VIEW, "Lcom/paytmbank/walletnew/M9pTPo;", "uwVTjyq", "(Lnet/one97/storefront/modal/sfcommon/View;)Lcom/paytmbank/walletnew/M9pTPo;", "Lcom/paytmbank/walletnew/RwTuuqnz;", "ot8ywK", "(Lnet/one97/storefront/modal/sfcommon/View;)Lcom/paytmbank/walletnew/RwTuuqnz;", "Lcom/paytmbank/walletnew/Uax1Qkb;", "l67YuttP", "(Lnet/one97/storefront/modal/sfcommon/View;)Lcom/paytmbank/walletnew/Uax1Qkb;", "", "mEx3H", "ofGNXQ6U", "cHqesYC", "", "isShow", "mfomz4e", "(Z)V", "y2LsG", "odvXYK9", "f4bPf", "", "passbookType", "Lcom/paytmbank/walletnew/walletlanding/model/AMSubWallet;", "amSubWallet", "Lcom/paytmbank/walletnew/passbook/main/entity/MultiSubWallet;", "dtqdTx", "(Ljava/lang/Integer;Lcom/paytmbank/walletnew/walletlanding/model/AMSubWallet;)Lcom/paytmbank/walletnew/passbook/main/entity/MultiSubWallet;", "kizXFy", "Ljava/util/ArrayList;", "", "labels", "s6YWl", "(Ljava/util/ArrayList;)V", "vxViW", "s8FtmDOZ", "Lcom/paytmbank/walletnew/ZIAa4n;", "amCta", "Landroid/view/View;", "oUtADv", "(Lcom/paytmbank/walletnew/ZIAa4n;)Landroid/view/View;", "uzOFe9", "()Z", "B", "Lcom/paytmbank/walletnew/utilitycommon/WalletPasscodeSetStatus;", "status", "ydWkWRd", "(Lcom/paytmbank/walletnew/utilitycommon/WalletPasscodeSetStatus;)V", "zECWbFJ", "oOerG9Fl", "ddYrw", "o4gzeD", "visibility", "uYRSwDm", "(I)V", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "ag50RLn1", "(Lcom/paytmbank/walletnew/walletlanding/model/AMSubWallet;)V", "subWalletType", AddMoneyDeepLinkConstant.QUERY_PARAMETER_WALLET_ID, AddMoneyDeepLinkConstant.QUERY_PARAMETER_ISSUER_ID, "zqnm7T", "(IILjava/lang/String;)V", "Lcom/paytmbank/walletnew/GrTvJ4t;", "loaderWrapper", "", "delayMillis", "vpxfL5", "(Lcom/paytmbank/walletnew/GrTvJ4t;J)V", "dxmdhl6", "v8p4FNN", "oXxpXY", "qOG2riO", "qD9SsQx", "xpah1X", "wPmIc", "bPMWP", "nZA6mbkU", "eYV4OT", "sxFvHXY", "mWpOmnr5", "isGvRecomended", "rDW7xvU", "loOdI", "hYBrF", "(Lcom/paytmbank/walletnew/GrTvJ4t;)V", "akPTh9t", "mEK9Xv", "gwhB7FAW", "subscriptionAmount", "eTQUrp", "(Ljava/lang/String;)V", "isBottomSheet", "xDJjduz", "sMxPLer", "limitMessage", "izL1tQ93", "gN3IwJ", "ixFdeR", "hRM5qm3", "Lcom/paytmbank/walletnew/AQgXmd6m;", "cardState", "hTBFqFPh", "(Lcom/paytmbank/walletnew/AQgXmd6m;)V", "iONTfh", "state", "yhHcx", "Lcom/paytmbank/networkmodule/PBCommonNetworkCall;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRCommonNetworkCall;", "request", "hKDYFgjB", "(Lcom/paytmbank/networkmodule/PBCommonNetworkCall;)V", "oTNo2", "k5jtefQd", "awwDYus", "waq9tYt", "Lnet/one97/paytm/common/entity/wallet/UserWalletFreezeDetails;", "Lcom/paytmbank/walletnew/walletlibalias/BaseUserWalletFreezeDetails;", "it", "pI1P8L2", "(Lnet/one97/paytm/common/entity/wallet/UserWalletFreezeDetails;)V", "cSdI7", "zDOLcbc", "xdu68", "eKMa02P", "fqMRXWn", "rVUZ0kT", "aDOYv", "k3ZBqHt3", "k1LND7E1", "zYX19F2d", "eHqOrL0f", "amount", "eHSR2Y6h", "ydGOtm8", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "oBgel", "m8HD8Uh", "onDestroy", "onDetach", "Lnet/one97/storefront/client/SFDataObserver;", "Lcom/paytmbank/walletnew/walletlibalias/WalletSFDataObserver;", "getDataObserver", "()Lnet/one97/storefront/client/SFDataObserver;", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "getVerticalId", "()Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "Lnet/one97/storefront/client/SFRVHybridAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Lcom/paytmbank/walletnew/walletlibalias/WalletSFRVHybridAdapter;", "getVerticalAdapter", "()Lnet/one97/storefront/client/SFRVHybridAdapter;", "hideLoader", "showLoader", "hideNoNetwork", "showNoNetwork", "isHeaderSFSupported", "isLoaderVisible", "showErrorLayout", "isCacheEnabled", "isSmartLoaderEnabled", "onActivityCreated", "(Landroid/os/Bundle;)V", "Landroid/app/Activity;", "()Landroid/app/Activity;", "f", "n40GqHTQ", "(Lcom/paytmbank/walletnew/ZIAa4n;)V", "k", "isVisible", "pXVfQS", "o", "qCP0O", p497q7.SFMiYa.CHANNELS_MERCHANT_TYPE, "", "v", "()Ljava/util/List;", "Landroid/content/Context;", "context", "wId", "yuVF0a", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "wallet", "aIDER", "(Landroid/content/Context;Ljava/lang/Integer;Lcom/paytmbank/walletnew/walletlanding/model/AMSubWallet;)V", "subWalletTypeList", "ksKCnVS", "(Ljava/util/List;Lcom/paytmbank/walletnew/walletlanding/model/AMSubWallet;)V", "Lcom/paytmbank/walletnew/IstGFG;", "w", "()Lcom/paytmbank/walletnew/IstGFG;", "Lcom/paytmbank/walletnew/Hz9FyX6;", "e", "i", "g", "()Ljava/lang/String;", "c", "Lcom/paytmbank/walletnew/PURLX;", "b", "()Lcom/paytmbank/walletnew/PURLX;", "eLbhX59K", "firstTime", "h", "isDefault", "getAmount", "s", "u", "t", "coupon", "activity", "nCkWf", "(Landroid/app/Activity;)V", "addedAmount", "d", "offerName", "offerCtCampaignId", "offerBannerId", SDKConstants.OFFER_ID, "ytgMq", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "u4hrVG5i", "p", "q", "tGEOvI2", "cardImageURL", "Lcom/paytmbank/walletnew/f;", "amWalletCards", "Lcom/paytmbank/walletnew/XnqFbJkM;", "yTRok27e", "(Ljava/lang/String;Ljava/util/List;)Lcom/paytmbank/walletnew/XnqFbJkM;", "deeplink", GAUtil.EVENT, "action", "", "custom", "eS7gMnr", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/Map;)V", "eventName", "xINpNt2d", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", "handlePromoClick", "promoCode", "pIeOLUO0", "h8vFiYqL", "Lcom/paytm/eventflux/sdk/GU39Hcg;", "Lcom/paytmbank/walletnew/walletlibalias/WalletEventModelBase;", H5BroadcastPlugin.KEY_EVENT_DATA, "aJzbOa5L", "(Lcom/paytm/eventflux/sdk/GU39Hcg;)V", "Lcom/paytmbank/walletnew/J7jXoCx;", "j", "()Lcom/paytmbank/walletnew/J7jXoCx;", "n", "l", "onBackPressSFSupported", "egsKh", "onResume", "onPause", "uyFebS", "lF33E", "ncaY0ovd", "errorMessage", "jwHWK", "eQJA4mG", "uGqEAGg", "kotlin.jvm.PlatformType", "njNibPNp", "Ljava/lang/String;", RkpDetection.RKP_TAG, "vo5p9AUA", "Z", "walletInactiveBannerVisible", "gmzPK", "mAmount", "zYD7SXW6", "enteredEditTextAmount", "initialAmount", "fdmP9GD", "amountFromAppManger", "", "vskcqLTQ", "Ljava/util/ArrayList;", "mCouponList", "pz7TsV", "getMSelectedCoupon", "wt5kWWR", "mSelectedCoupon", "Lcom/paytmbank/walletnew/n3;", "dNE3s", "Lcom/paytmbank/walletnew/n3;", "binder", "Lcom/paytmbank/walletnew/x0;", "i2VlO", "Lcom/paytmbank/walletnew/x0;", "viewModel", "Lcom/paytmbank/walletnew/V7Gka;", "zigsCJW", "Lcom/paytmbank/walletnew/V7Gka;", "sfWalletLandingAdapter", "ca3iT", "Lnet/one97/storefront/client/SFDataObserver;", "sfDataObserver", "bBHqyf", p497q7.SFMiYa.KEY_KYC_STATE, "xnFvJEz", "isFirstTime", "cOkM2", "isKPOpen", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "sRtu3PUY", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "amGlobalLayoutListener", "Lcom/paytmbank/walletnew/Pcdg2;", "Lcom/paytmbank/walletnew/Pcdg2;", "reactivateCardAlert", "lw3QOa", "isDefaultAmountChanged", "qLTwSRg", "Lcom/paytmbank/walletnew/PURLX;", "internationUserConfig", "kEFka3", "shouldCallWalletCardApi", "nhkrxQ", "isInternationalNumber", "gzG2nSGx", "subWalletVisibilityStatus", "aunfN", "I", "paytmBalanceWidgetPosition", "lxTJQA", "addMoneyWidgetPosition", "c7YX1WU9", "transitCardWidgetPosition", "unpHX", "walletInteropWidgetPosition", "jac3rpKK", "isSFResponseContainsTransitCard", "egwiL", "callDestinationForPayment", "hPPIn", "isAddMoneyWidgetExpandedMode", "tEbMphw", "isSelectDestinationBottomSheet", "vzUOf", "tsE7SX", "sfWalletItemList", "rNBr2J6", "maxDigitPaytmCash", "gWHlGdCk", "getMPromoCode", "v0f69u99", "mPromoCode", "mmRtg", "isOrOfferEnabled", "setOrOfferEnabled", "iAc5tE", "isFromThirdPartyApp", "setFromThirdPartyApp", "jjhZYMmG", "isManualPromoAppMAnagerEnabled", "setManualPromoAppMAnagerEnabled", "xDFeab8G", "isVpaFeatureEnabled", "setVpaFeatureEnabled", "kTQyJgB", "cachedFreezeCode", "qfNLGfG", "cachedUserState", "iKLSkMU1", "cachedFreezeStatus", "pl7gz", "cachedKycStatus", "dUMDR3", "isDynamicBannerVisible", "utI2b6", "isLowBalIndicatorTagVisible", "qIFPdAS", "isWalletAdded", "rIHX3", "isWalletRemoved", "Lkotlinx/coroutines/IDClkQ0;", "rVVCuD", "Lkotlinx/coroutines/IDClkQ0;", "zQo6G", "()Lkotlinx/coroutines/IDClkQ0;", "gqSXcI", "(Lkotlinx/coroutines/IDClkQ0;)V", "job", "Landroidx/recyclerview/widget/RecyclerView$AXWzg4r;", "jG3Kcwxd", "Landroidx/recyclerview/widget/RecyclerView$AXWzg4r;", "sfRecyclerViewOnScrollListener", "pLwVUFgf", "isSFPulseImpressionEnabledVersion", "x7Pg0Y", "Lcom/paytmbank/walletnew/J7jXoCx;", "sfPulseImpressionLogItem", "lMYBjm1Z", "needToTracePaytmBalance", "fhDfH", "isAddMoneyWidgetAdded", "Lcom/paytmbank/walletnew/B56B0;", "xKNXp", "Lcom/paytmbank/walletnew/B56B0;", "takeToPgPageItem", "w8CBmK", "deeplinkMinAmountThreshold", "yTL1Gt", "isLowBalanceTagEnabled", "cYUiV", "isNumberCheckEnabled", "v89owQ", "isAutoAddMoneyCTAEnabled", "pJRO5", "isCasaAccountExist", "t6vEnjR", "isOnPausedCalled", "gCEutX", "casaAccountType", "fuOP47Cb", "Lcom/paytmbank/walletnew/M9pTPo;", "yhZm6", "()Lcom/paytmbank/walletnew/M9pTPo;", "l9JoL", "(Lcom/paytmbank/walletnew/M9pTPo;)V", "walletInteropItem", "rpQQ1bZ", SDKConstants.UPI_LITE_VPA_DETAIL, "j22Ow9vN", "isPromoApplied", "setPromoApplied", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c7 extends SFBaseFragment implements UHllT {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public int paytmBalanceWidgetPosition;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public String kycState;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public int transitCardWidgetPosition;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public boolean isKPOpen;

    /* JADX INFO: renamed from: cYUiV, reason: from kotlin metadata */
    public boolean isNumberCheckEnabled;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public SFDataObserver sfDataObserver;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public n3 binder;

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public boolean isDynamicBannerVisible;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public boolean callDestinationForPayment;

    /* JADX INFO: renamed from: fhDfH, reason: from kotlin metadata */
    public boolean isAddMoneyWidgetAdded;

    /* JADX INFO: renamed from: fuOP47Cb, reason: from kotlin metadata */
    public WalletInteropItem walletInteropItem;

    /* JADX INFO: renamed from: gCEutX, reason: from kotlin metadata */
    public String casaAccountType;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public String mPromoCode;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public boolean subWalletVisibilityStatus;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public boolean isAddMoneyWidgetExpandedMode;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public x0 viewModel;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public boolean isFromThirdPartyApp;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public int cachedFreezeStatus;

    /* JADX INFO: renamed from: j22Ow9vN, reason: from kotlin metadata */
    public boolean isPromoApplied;

    /* JADX INFO: renamed from: jG3Kcwxd, reason: from kotlin metadata */
    public RecyclerView.AXWzg4r sfRecyclerViewOnScrollListener;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public boolean isSFResponseContainsTransitCard;

    /* JADX INFO: renamed from: lMYBjm1Z, reason: from kotlin metadata */
    public boolean needToTracePaytmBalance;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public boolean isDefaultAmountChanged;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public int addMoneyWidgetPosition;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public boolean isInternationalNumber;

    /* JADX INFO: renamed from: pJRO5, reason: from kotlin metadata */
    public boolean isCasaAccountExist;

    /* JADX INFO: renamed from: pLwVUFgf, reason: from kotlin metadata */
    public boolean isSFPulseImpressionEnabledVersion;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String mSelectedCoupon;

    /* JADX INFO: renamed from: qIFPdAS, reason: from kotlin metadata */
    public boolean isWalletAdded;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public InternationalUserConfig internationUserConfig;

    /* JADX INFO: renamed from: rIHX3, reason: from kotlin metadata */
    public boolean isWalletRemoved;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public String maxDigitPaytmCash;

    /* JADX INFO: renamed from: rVVCuD, reason: from kotlin metadata */
    public kotlinx.coroutines.IDClkQ0 job;

    /* JADX INFO: renamed from: rpQQ1bZ, reason: from kotlin metadata */
    public String vpaDetail;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public ViewTreeObserver.OnGlobalLayoutListener amGlobalLayoutListener;

    /* JADX INFO: renamed from: t6vEnjR, reason: from kotlin metadata */
    public boolean isOnPausedCalled;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public boolean isSelectDestinationBottomSheet;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public int walletInteropWidgetPosition;

    /* JADX INFO: renamed from: utI2b6, reason: from kotlin metadata */
    public boolean isLowBalIndicatorTagVisible;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean walletInactiveBannerVisible;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public String subscriptionAmount;

    /* JADX INFO: renamed from: yTL1Gt, reason: from kotlin metadata */
    public boolean isLowBalanceTagEnabled;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public Pcdg2 reactivateCardAlert;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public V7Gka sfWalletLandingAdapter;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final String TAG = c7.class.getSimpleName();

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String mAmount = "";

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String enteredEditTextAmount = "";

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String initialAmount = "";

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String amountFromAppManger = "";

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public ArrayList mCouponList = new ArrayList();

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public boolean isFirstTime = true;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public boolean shouldCallWalletCardApi = true;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public ArrayList sfWalletItemList = new ArrayList();

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public boolean isOrOfferEnabled = true;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public boolean isManualPromoAppMAnagerEnabled = true;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public boolean isVpaFeatureEnabled = true;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public String cachedFreezeCode = new String();

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public String cachedUserState = new String();

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public String cachedKycStatus = new String();

    /* JADX INFO: renamed from: x7Pg0Y, reason: from kotlin metadata */
    public J7jXoCx sfPulseImpressionLogItem = new J7jXoCx(false, false, false, 7, null);

    /* JADX INFO: renamed from: xKNXp, reason: from kotlin metadata */
    public B56B0 takeToPgPageItem = new B56B0(false, false, false, false, 15, null);

    /* JADX INFO: renamed from: w8CBmK, reason: from kotlin metadata */
    public int deeplinkMinAmountThreshold = 1;

    /* JADX INFO: renamed from: v89owQ, reason: from kotlin metadata */
    public boolean isAutoAddMoneyCTAEnabled = true;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AfGFIA implements CJRFetchUserDetailsManager.FetchUserDetailsListener {
        public final /* synthetic */ UserWalletFreezeDetails aXYSYCVY;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst {
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
        }

        public AfGFIA(UserWalletFreezeDetails userWalletFreezeDetails) {
            this.aXYSYCVY = userWalletFreezeDetails;
        }

        @Override // com.paytmbank.walletnew.utilitycommon.CJRFetchUserDetailsManager.FetchUserDetailsListener
        public void onError(WalletCommonErrorRes walletCommonErrorRes) {
            androidx.lifecycle.AfGFIA afGFIAQ621agW;
            String name;
            androidx.lifecycle.AfGFIA afGFIAQ621agW2;
            String freezeCode;
            if (!this.aXYSYCVY.getActive() || ((freezeCode = this.aXYSYCVY.getFreezeCode()) != null && freezeCode.length() > 0)) {
                n3 n3Var = c7.this.binder;
                if (n3Var == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binder");
                    n3Var = null;
                }
                RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForLayoutPosition = n3Var.f3584g.findViewHolderForLayoutPosition(c7.this.paytmBalanceWidgetPosition);
                if (gMtmhHQFindViewHolderForLayoutPosition instanceof Xuk0Xw) {
                    ((Xuk0Xw) gMtmhHQFindViewHolderForLayoutPosition).yiLiUsMh(true);
                }
                x0 x0Var = c7.this.viewModel;
                if (x0Var != null) {
                    x0Var.ziEMq();
                }
            } else {
                c7.this.cSdI7();
            }
            if (this.aXYSYCVY.getActive()) {
                x0 x0Var2 = c7.this.viewModel;
                if (x0Var2 != null && (afGFIAQ621agW2 = x0Var2.q621agW()) != null) {
                    afGFIAQ621agW2.setValue(Boolean.TRUE);
                }
                c7.this.akPTh9t();
            } else {
                x0 x0Var3 = c7.this.viewModel;
                if (x0Var3 != null && (afGFIAQ621agW = x0Var3.q621agW()) != null) {
                    afGFIAQ621agW.setValue(Boolean.FALSE);
                }
                c7.this.mEK9Xv();
            }
            String tag = CJRFetchUserDetailsManager.INSTANCE.getTAG();
            new MY3jR();
            Method enclosingMethod = MY3jR.class.getEnclosingMethod();
            if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
                name = "";
            }
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(tag, name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), SDKConstants.API_ERROR, "WALLET_LANDING", String.valueOf(walletCommonErrorRes != null ? walletCommonErrorRes.getNetworkStatusCode() : null)), "callFetchUserDetailsAPI onError() method called in fragment  msg: " + (walletCommonErrorRes != null ? walletCommonErrorRes.getMessage() : null), walletCommonErrorRes != null ? walletCommonErrorRes.getUrl() : null);
        }

        @Override // com.paytmbank.walletnew.utilitycommon.CJRFetchUserDetailsManager.FetchUserDetailsListener
        public void onSuccess(CJRUserDetailsResponse cJRUserDetailsResponse) {
            String freezeCode;
            String userState;
            String kycStatus;
            androidx.lifecycle.AfGFIA afGFIAQ621agW;
            androidx.lifecycle.AfGFIA afGFIAQ621agW2;
            String name;
            Integer freezeStatus;
            if (cJRUserDetailsResponse != null) {
                c7 c7Var = c7.this;
                CJRUserDetailsResponse.Response response = cJRUserDetailsResponse.getResponse();
                if (response == null || (freezeCode = response.getFreezeCode()) == null) {
                    freezeCode = "";
                }
                c7Var.cachedFreezeCode = freezeCode;
                CJRUserDetailsResponse.Response response2 = cJRUserDetailsResponse.getResponse();
                if (response2 == null || (userState = response2.getUserState()) == null) {
                    userState = "";
                }
                c7Var.cachedUserState = userState;
                CJRUserDetailsResponse.Response response3 = cJRUserDetailsResponse.getResponse();
                c7Var.cachedFreezeStatus = (response3 == null || (freezeStatus = response3.getFreezeStatus()) == null) ? 0 : freezeStatus.intValue();
                CJRUserDetailsResponse.Response response4 = cJRUserDetailsResponse.getResponse();
                if (response4 == null || (kycStatus = response4.getKycStatus()) == null) {
                    kycStatus = "";
                }
                c7Var.cachedKycStatus = kycStatus;
                Latkr latkr = Latkr.eszJ2B0a;
                CJRUserDetailsResponse.Response response5 = cJRUserDetailsResponse.getResponse();
                n3 n3Var = null;
                if (latkr.eLbhX59K(response5 != null ? response5.getShowBlocker() : null)) {
                    if (c7Var.getActivity() == null || !(c7Var.requireActivity() instanceof AddMoneyNewActivity)) {
                        String tag = CJRFetchUserDetailsManager.INSTANCE.getTAG();
                        new AAnYcst();
                        Method enclosingMethod = AAnYcst.class.getEnclosingMethod();
                        HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(tag, (enclosingMethod == null || (name = enclosingMethod.getName()) == null) ? "" : name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOG_DATA", "WALLET_LANDING", null, 32, null), "Unable to call openBlockerPage() method because requireActivity() is not type of AddMoneyNewActivity", "");
                    } else {
                        FragmentActivity fragmentActivityRequireActivity = c7Var.requireActivity();
                        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.paytmbank.walletnew.walletlanding.view.AddMoneyNewActivity");
                        AddMoneyNewActivity addMoneyNewActivity = (AddMoneyNewActivity) fragmentActivityRequireActivity;
                        if (!addMoneyNewActivity.getIsDeepLinkContainsNoBlocker()) {
                            addMoneyNewActivity.openBlockerPage();
                            return;
                        }
                    }
                }
                if (StringsKt.equals(c7Var.cachedUserState, "INACTIVE", true) || c7Var.cachedFreezeCode.length() > 0) {
                    n3 n3Var2 = c7Var.binder;
                    if (n3Var2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binder");
                    } else {
                        n3Var = n3Var2;
                    }
                    RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForLayoutPosition = n3Var.f3584g.findViewHolderForLayoutPosition(c7Var.paytmBalanceWidgetPosition);
                    if (gMtmhHQFindViewHolderForLayoutPosition instanceof Xuk0Xw) {
                        ((Xuk0Xw) gMtmhHQFindViewHolderForLayoutPosition).yiLiUsMh(true);
                    }
                    x0 x0Var = c7Var.viewModel;
                    if (x0Var != null) {
                        x0Var.ziEMq();
                    }
                } else {
                    c7Var.cSdI7();
                }
                if (StringsKt.equals(c7Var.cachedUserState, "INACTIVE", true)) {
                    c7Var.mEK9Xv();
                    x0 x0Var2 = c7Var.viewModel;
                    if (x0Var2 == null || (afGFIAQ621agW2 = x0Var2.q621agW()) == null) {
                        return;
                    }
                    afGFIAQ621agW2.setValue(Boolean.FALSE);
                    return;
                }
                x0 x0Var3 = c7Var.viewModel;
                if (x0Var3 != null && (afGFIAQ621agW = x0Var3.q621agW()) != null) {
                    afGFIAQ621agW.setValue(Boolean.TRUE);
                }
                c7Var.akPTh9t();
                x0 x0Var4 = c7Var.viewModel;
                if (x0Var4 != null) {
                    x0Var4.ziEMq();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AliKj1I {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class EY5bX extends RecyclerView.AXWzg4r {
        public EY5bX() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i10, i11);
            if (c7.this.isSFPulseImpressionEnabledVersion) {
                RecyclerView.VI3TfJlk layoutManager = recyclerView.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                int i12 = c7.this.paytmBalanceWidgetPosition;
                if (iFindFirstVisibleItemPosition <= i12 && i12 <= iFindLastVisibleItemPosition && !c7.this.sfPulseImpressionLogItem.b()) {
                    c7.this.odvXYK9();
                }
                int i13 = c7.this.addMoneyWidgetPosition;
                if (iFindFirstVisibleItemPosition > i13 || i13 > iFindLastVisibleItemPosition || c7.this.sfPulseImpressionLogItem.a()) {
                    return;
                }
                c7.this.f4bPf();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/paytmbank/walletnew/c7$G", "Lcom/google/gson/reflect/TypeToken;", "", "Lcom/paytmbank/walletnew/ZIAa4n;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class G extends TypeToken<List<? extends AmCta>> {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GMtmhHQ {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class H8UuVVi extends SFDataObserver {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst {
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 {
        }

        public H8UuVVi() {
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onRenderComplete(RequestType requestType, SanitizedResponseModel data) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onSanitizationFailure(RequestType requestType, Throwable th2) {
            String name;
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            super.onSanitizationFailure(requestType, th2);
            c7.this.mEx3H();
            String str = c7.this.TAG;
            new MY3jR();
            Method enclosingMethod = MY3jR.class.getEnclosingMethod();
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str, (enclosingMethod == null || (name = enclosingMethod.getName()) == null) ? "" : name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), SDKConstants.API_ERROR, "WALLET_LANDING", null, 32, null), "onSanitizationFailure error: " + (th2 != null ? th2.getMessage() : null), "");
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onSanitizationSuccess(RequestType requestType, SanitizedResponseModel data) {
            String name;
            String name2;
            String lowerCase;
            String customType;
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
            super.onSanitizationSuccess(requestType, data);
            c7.this.isSFResponseContainsTransitCard = false;
            c7.this.sfWalletItemList.clear();
            List<View> rvWidgets = data.getRvWidgets();
            c7 c7Var = c7.this;
            Iterator<T> it2 = rvWidgets.iterator();
            int i10 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                View view = (View) it2.next();
                if (Intrinsics.areEqual(view.getType(), "custom")) {
                    Properties properties = view.getProperties();
                    if (properties == null || (customType = properties.getCustomType()) == null) {
                        lowerCase = null;
                    } else {
                        lowerCase = customType.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    }
                    if (Intrinsics.areEqual(lowerCase, RxOSikXE.PAYTM_BALANCE.b())) {
                        i10++;
                        c7Var.paytmBalanceWidgetPosition = c7Var.sfWalletItemList.size();
                        x0 x0Var = c7Var.viewModel;
                        if (x0Var != null) {
                            x0Var.uGNMI(c7Var.paytmBalanceWidgetPosition);
                        }
                        c7Var.sfWalletItemList.add(c7Var.ot8ywK(view));
                    } else if (Intrinsics.areEqual(lowerCase, RxOSikXE.WALLET_INTEROP.b())) {
                        x0 x0Var2 = c7Var.viewModel;
                        Boolean boolValueOf = x0Var2 != null ? Boolean.valueOf(x0Var2.pVONR3()) : null;
                        Intrinsics.checkNotNull(boolValueOf);
                        if (boolValueOf.booleanValue()) {
                            x0 x0Var3 = c7Var.viewModel;
                            Boolean boolValueOf2 = x0Var3 != null ? Boolean.valueOf(x0Var3.gW1Jxr()) : null;
                            Intrinsics.checkNotNull(boolValueOf2);
                            if (boolValueOf2.booleanValue()) {
                                x0 x0Var4 = c7Var.viewModel;
                                Boolean boolValueOf3 = x0Var4 != null ? Boolean.valueOf(x0Var4.ueK9oLv()) : null;
                                Intrinsics.checkNotNull(boolValueOf3);
                                if (boolValueOf3.booleanValue()) {
                                    x0 x0Var5 = c7Var.viewModel;
                                    if (TextUtils.isEmpty(x0Var5 != null ? x0Var5.wbdsoq() : null)) {
                                        i10++;
                                        c7Var.walletInteropWidgetPosition = c7Var.sfWalletItemList.size();
                                        c7Var.l9JoL(c7Var.uwVTjyq(view));
                                        if (c7Var.getWalletInteropItem() != null) {
                                            ArrayList arrayList = c7Var.sfWalletItemList;
                                            WalletInteropItem walletInteropItem = c7Var.getWalletInteropItem();
                                            Intrinsics.checkNotNull(walletInteropItem);
                                            arrayList.add(walletInteropItem);
                                        }
                                    } else {
                                        c7Var.walletInteropWidgetPosition = c7Var.sfWalletItemList.size();
                                        c7Var.l9JoL(c7Var.uwVTjyq(view));
                                    }
                                } else {
                                    c7Var.walletInteropWidgetPosition = c7Var.sfWalletItemList.size();
                                    c7Var.l9JoL(c7Var.uwVTjyq(view));
                                }
                            }
                        }
                    } else if (Intrinsics.areEqual(lowerCase, RxOSikXE.ADD_MONEY.b())) {
                        c7Var.isAddMoneyWidgetAdded = true;
                        i10++;
                        c7Var.addMoneyWidgetPosition = c7Var.sfWalletItemList.size();
                        c7Var.sfWalletItemList.add(c7Var.l67YuttP(view));
                    } else if (Intrinsics.areEqual(lowerCase, RxOSikXE.TRANSIT_CARD.b())) {
                        String strMdZSo = p497q7.Lx1jI.mdZSo(c7Var.requireContext());
                        if (strMdZSo != null && strMdZSo.length() != 0) {
                            d dVar = d.eszJ2B0a;
                            String strOZ7qYn = c7Var.kycState;
                            if (strOZ7qYn == null) {
                                strOZ7qYn = com.paytmbank.walletnew.utilitycommon.XbU7b.oZ7qYn();
                            }
                            if (dVar.zPJpxWz(String.valueOf(strOZ7qYn), strMdZSo)) {
                                c7Var.isSFResponseContainsTransitCard = true;
                                i10++;
                                c7Var.transitCardWidgetPosition = c7Var.sfWalletItemList.size();
                                ArrayList arrayList2 = c7Var.sfWalletItemList;
                                Long id2 = view.getId();
                                long jLongValue = id2 != null ? id2.longValue() : 0L;
                                String title = view.getTitle();
                                if (title == null) {
                                    title = "";
                                }
                                String imageUrl = view.getImageUrl();
                                arrayList2.add(new WalletTransitCardItem(jLongValue, title, false, imageUrl == null ? "" : imageUrl, null, 20, null));
                            }
                        }
                    } else {
                        c7Var.sfWalletItemList.add(view);
                    }
                } else {
                    c7Var.sfWalletItemList.add(view);
                }
            }
            data.setRenderList(c7.this.sfWalletItemList);
            if (i10 == 0) {
                String str = c7.this.TAG;
                new AAnYcst();
                Method enclosingMethod = AAnYcst.class.getEnclosingMethod();
                HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str, (enclosingMethod == null || (name2 = enclosingMethod.getName()) == null) ? "" : name2, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOCAL_ERROR", "WALLET_LANDING", null, 32, null), "No SF custom vertical widget item is visible", "");
            }
            if (c7.this.sfWalletItemList != null) {
                ArrayList arrayList3 = c7.this.sfWalletItemList;
                Integer numValueOf = arrayList3 != null ? Integer.valueOf(arrayList3.size()) : null;
                Intrinsics.checkNotNull(numValueOf);
                if (numValueOf.intValue() > 0) {
                    c7.this.y2LsG();
                }
            }
            if (!c7.this.isAddMoneyWidgetAdded) {
                String str2 = c7.this.TAG;
                new RFQ3AA8();
                Method enclosingMethod2 = RFQ3AA8.class.getEnclosingMethod();
                HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str2, (enclosingMethod2 == null || (name = enclosingMethod2.getName()) == null) ? "" : name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), SDKConstants.API_ERROR, "WALLET_LANDING", null, 32, null), "Add Money widget is not visible. Widget not coming in SF response ", "");
            }
            c7.this.mEx3H();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class IMpOqqn {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class ItX6BnZf {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Jg4Z0Io9 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JmXmcSi {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LksRT6 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class NUIvmoc extends FunctionReferenceImpl implements Function1 {
        public NUIvmoc(Object obj) {
            super(1, obj, c7.class, "checkPasscodeExist", "checkPasscodeExist(Lcom/paytmbank/walletnew/utilitycommon/WalletPasscodeSetStatus;)V", 0);
        }

        public final void a(WalletPasscodeSetStatus p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            ((c7) this.receiver).ydWkWRd(p10);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((WalletPasscodeSetStatus) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class PGzD6265 implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            Double doubleOrNull = StringsKt.toDoubleOrNull(((AmSuggestionAmount) obj).getValue());
            Double dValueOf = Double.valueOf(doubleOrNull != null ? doubleOrNull.doubleValue() : 0.0d);
            Double doubleOrNull2 = StringsKt.toDoubleOrNull(((AmSuggestionAmount) obj2).getValue());
            return ComparisonsKt.compareValues(dValueOf, Double.valueOf(doubleOrNull2 != null ? doubleOrNull2.doubleValue() : 0.0d));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Qq2TyU2J {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public RFQ3AA8(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.RNKsLmd) && (obj instanceof FunctionAdapter)) {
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
    public static final class RNKsLmd {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RkdvoZ {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends AnimatorListenerAdapter {
        public final /* synthetic */ int aXYSYCVY;

        public SFMiYa(int i10) {
            this.aXYSYCVY = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            n3 n3Var = c7.this.binder;
            if (n3Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binder");
                n3Var = null;
            }
            n3Var.f3587j.setVisibility(this.aXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends AnimatorListenerAdapter {
        public final /* synthetic */ int aXYSYCVY;

        public U080F(int i10) {
            this.aXYSYCVY = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            n3 n3Var = c7.this.binder;
            if (n3Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binder");
                n3Var = null;
            }
            n3Var.f3593p.setVisibility(this.aXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends AnimatorListenerAdapter {
        public final /* synthetic */ int aXYSYCVY;

        public VI3TfJlk(int i10) {
            this.aXYSYCVY = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            n3 n3Var = c7.this.binder;
            if (n3Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binder");
                n3Var = null;
            }
            n3Var.f3581d.setVisibility(this.aXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class VVpVRy {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AQgXmd6m.values().length];
            try {
                iArr[AQgXmd6m.NOT_APPLIED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements android.view.View.OnLayoutChangeListener {
        public final /* synthetic */ int vo5p9AUA;

        public W7Cnq5(int i10) {
            this.vo5p9AUA = i10;
        }

        public static final void eszJ2B0a(c7 c7Var, int i10) {
            n3 n3Var = c7Var.binder;
            if (n3Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binder");
                n3Var = null;
            }
            n3Var.f3584g.smoothScrollToPosition(i10);
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(android.view.View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            Intrinsics.checkNotNullParameter(view, "view");
            n3 n3Var = c7.this.binder;
            n3 n3Var2 = null;
            if (n3Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binder");
                n3Var = null;
            }
            n3Var.f3584g.removeOnLayoutChangeListener(this);
            n3 n3Var3 = c7.this.binder;
            if (n3Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binder");
            } else {
                n3Var2 = n3Var3;
            }
            RecyclerView recyclerView = n3Var2.f3584g;
            final c7 c7Var = c7.this;
            final int i18 = this.vo5p9AUA;
            recyclerView.post(new Runnable() { // from class: com.paytmbank.walletnew.U9eqL
                @Override // java.lang.Runnable
                public final void run() {
                    c7.W7Cnq5.eszJ2B0a(c7Var, i18);
                }
            });
            if (c7.this.callDestinationForPayment) {
                c7.this.callDestinationForPayment = false;
                if (!c7.this.isSelectDestinationBottomSheet) {
                    c7 c7Var2 = c7.this;
                    c7Var2.sMxPLer(c7Var2.subscriptionAmount);
                    return;
                }
                c7.this.isSelectDestinationBottomSheet = false;
                x0 x0Var = c7.this.viewModel;
                if (x0Var != null) {
                    x0Var.e6rmnLZn(c7.this.tGEOvI2());
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XR9Xco implements XnqFbJkM.MY3jR {
        public XR9Xco() {
        }

        public static final Unit oZ7qYn(c7 c7Var, AMWalletCard aMWalletCard) {
            x0 x0Var = c7Var.viewModel;
            if (x0Var != null) {
                AMWalletCardDetails vdc = aMWalletCard.getVdc();
                x0Var.bx8pGa(vdc != null ? vdc.getCardAlias() : null);
            }
            return Unit.INSTANCE;
        }

        @Override // com.paytmbank.walletnew.XnqFbJkM.MY3jR
        public void aXYSYCVY(AMWalletCard item) {
            Intrinsics.checkNotNullParameter(item, "item");
            c7.this.e(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM("amWalletCardManageDeeplink", "paytmmp://payment_bank?featuretype=prepaid_card&userType=old"));
            UHllT.MY3jR.eszJ2B0a(c7.this, "custom_event", GAConstants.WALLET_CARD_CLICKED, CollectionsKt.arrayListOf("Wallet Card"), null, 8, null);
        }

        @Override // com.paytmbank.walletnew.XnqFbJkM.MY3jR
        public void dUI84(AQgXmd6m cardState) {
            Intrinsics.checkNotNullParameter(cardState, "cardState");
            c7.this.hTBFqFPh(cardState);
        }

        @Override // com.paytmbank.walletnew.XnqFbJkM.MY3jR
        public void eLbhX59K(AMWalletCard item) {
            Intrinsics.checkNotNullParameter(item, "item");
            c7.this.e(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM("amWalletCardBenefitPageDeeplink", "paytmmp://payment_bank?featuretype=prepaid_card&userType=new"));
            UHllT.MY3jR.eszJ2B0a(c7.this, "custom_event", GAConstants.CARD_ACTIVATE_CLICKED, CollectionsKt.arrayListOf("Activate"), null, 8, null);
        }

        @Override // com.paytmbank.walletnew.XnqFbJkM.MY3jR
        public void eszJ2B0a(final AMWalletCard item) {
            Intrinsics.checkNotNullParameter(item, "item");
            c7 c7Var = c7.this;
            Pcdg2.Companion companion = Pcdg2.INSTANCE;
            String string = c7Var.getString(KOcix7AQ.am_walletcard_reactivate_alert_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = c7.this.getString(KOcix7AQ.am_walletcard_reactivate_alert_subtitle);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = c7.this.getString(KOcix7AQ.am_walletcard_reactivate_alert_confirm);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            c7Var.reactivateCardAlert = companion.eszJ2B0a(string, string2, string3);
            Pcdg2 pcdg2 = c7.this.reactivateCardAlert;
            if (pcdg2 != null) {
                pcdg2.show(c7.this.getChildFragmentManager(), Pcdg2.class.getName());
            }
            Pcdg2 pcdg3 = c7.this.reactivateCardAlert;
            if (pcdg3 != null) {
                final c7 c7Var2 = c7.this;
                pcdg3.dxmdhl6(new Function0() { // from class: com.paytmbank.walletnew.DrFoIW5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return c7.XR9Xco.oZ7qYn(c7Var2, item);
                    }
                });
            }
            MkXy0K3.oZ7qYn(c7.this.requireContext(), "paytm_wallet_card", "card_click", null, "card_deactivated", "reactivate_popup");
        }

        @Override // com.paytmbank.walletnew.XnqFbJkM.MY3jR
        public void ivfTYNl(AMWalletCard item) {
            Intrinsics.checkNotNullParameter(item, "item");
            x0 x0Var = c7.this.viewModel;
            if (x0Var != null) {
                x0Var.bJqVw();
            }
            MkXy0K3.oZ7qYn(c7.this.requireContext(), "paytm_wallet_card", GAConstants.CARD_RETRY_NOW_CLICKED, null, "Retry Now", null);
        }

        @Override // com.paytmbank.walletnew.XnqFbJkM.MY3jR
        public void osx7Pl0E(AMWalletCard item) {
            Intrinsics.checkNotNullParameter(item, "item");
            c7.this.e(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM("amWalletCardManageDeeplink", "paytmmp://payment_bank?featuretype=prepaid_card&userType=old"));
            UHllT.MY3jR.eszJ2B0a(c7.this, "custom_event", GAConstants.VIEW_CARD_DETAILS_CLICKED, CollectionsKt.arrayListOf("View Card Details"), null, 8, null);
        }

        @Override // com.paytmbank.walletnew.XnqFbJkM.MY3jR
        public void zDWsfFRp(AMWalletCard item) {
            Intrinsics.checkNotNullParameter(item, "item");
            c7.this.e(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM("amWalletCardKnowmoreDeeplink", "paytmmp://payment_bank?featuretype=prepaid_card&userType=new"));
            UHllT.MY3jR.eszJ2B0a(c7.this, "custom_event", GAConstants.CARD_KNOW_MORE_CLICKED, CollectionsKt.arrayListOf("Know more"), null, 8, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class ZKBAd {
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/paytmbank/walletnew/c7$m", "Lcom/google/gson/reflect/TypeToken;", "", "Lcom/paytmbank/walletnew/Hz9FyX6;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class m extends TypeToken<List<? extends FreezeType>> {
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/paytmbank/walletnew/c7$o", "Lcom/google/gson/reflect/TypeToken;", "Lcom/paytmbank/walletnew/IstGFG;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class o extends TypeToken<InactiveType> {
    }

    public static final Unit aI4k8(c7 c7Var, YHkH3a yHkH3a) {
        XyHtCm.eszJ2B0a(yHkH3a.eszJ2B0a());
        return Unit.INSTANCE;
    }

    public static final Unit aNX6Tlo(c7 c7Var, Boolean bool) {
        String string;
        Context context = c7Var.getContext();
        if (context == null || (string = context.getString(KOcix7AQ.please_wait)) == null) {
            string = "";
        }
        Intrinsics.checkNotNull(bool);
        c7Var.hYBrF(new GrTvJ4t(string, bool.booleanValue()));
        return Unit.INSTANCE;
    }

    public static final Unit b2Rm3GCi(c7 c7Var, Pair pair) {
        Pcdg2 pcdg2 = c7Var.reactivateCardAlert;
        if (pcdg2 != null) {
            pcdg2.dismiss();
        }
        c7Var.reactivateCardAlert = null;
        return Unit.INSTANCE;
    }

    public static final Unit bbm3Ae8Q(c7 c7Var, Unit unit) {
        androidx.databinding.JQAVH jqavhAdXMZ;
        android.view.View viewFindViewById;
        n3 n3Var = c7Var.binder;
        if (n3Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
            n3Var = null;
        }
        RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForLayoutPosition = n3Var.f3584g.findViewHolderForLayoutPosition(c7Var.addMoneyWidgetPosition);
        if ((gMtmhHQFindViewHolderForLayoutPosition instanceof S42ndFj) && (viewFindViewById = ((S42ndFj) gMtmhHQFindViewHolderForLayoutPosition).itemView.findViewById(IN53Wicu.amw_amount_input_et)) != null) {
            viewFindViewById.requestFocus();
        }
        c7Var.gwhB7FAW();
        c7Var.mEK9Xv();
        x0 x0Var = c7Var.viewModel;
        if (x0Var != null && (jqavhAdXMZ = x0Var.adXMZ()) != null) {
            jqavhAdXMZ.set(c7Var.getString(KOcix7AQ.enter_valid_amnt));
        }
        return Unit.INSTANCE;
    }

    public static final void bnJzqfq(c7 c7Var, DialogInterface dialogInterface, int i10) {
        if (c7Var.f()) {
            c7Var.e(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_UPGRADE_WALLET_KYC_DEEPLINK, "paytmmp://upgrade_wallet"));
        }
    }

    public static final Unit dNJwzjp3(c7 c7Var, Boolean bool) {
        ArrayList arrayList = c7Var.sfWalletItemList;
        n3 n3Var = null;
        Object orNull = arrayList != null ? CollectionsKt.getOrNull(arrayList, c7Var.addMoneyWidgetPosition) : null;
        if (orNull instanceof AddMoneyItem) {
            ((AddMoneyItem) orNull).a(bool.booleanValue());
            c7Var.sfWalletItemList.set(c7Var.addMoneyWidgetPosition, orNull);
            n3 n3Var2 = c7Var.binder;
            if (n3Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binder");
            } else {
                n3Var = n3Var2;
            }
            RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForLayoutPosition = n3Var.f3584g.findViewHolderForLayoutPosition(c7Var.addMoneyWidgetPosition);
            if (gMtmhHQFindViewHolderForLayoutPosition instanceof S42ndFj) {
                ((S42ndFj) gMtmhHQFindViewHolderForLayoutPosition).egsKh(bool);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit eLTtT(c7 c7Var, Long l10) {
        ArrayList arrayList = c7Var.sfWalletItemList;
        V7Gka v7Gka = null;
        Object orNull = arrayList != null ? CollectionsKt.getOrNull(arrayList, c7Var.paytmBalanceWidgetPosition) : null;
        if (orNull instanceof AmPaytmBalance) {
            ((AmPaytmBalance) orNull).a(l10.longValue());
            c7Var.sfWalletItemList.set(c7Var.paytmBalanceWidgetPosition, orNull);
            V7Gka v7Gka2 = c7Var.sfWalletLandingAdapter;
            if (v7Gka2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sfWalletLandingAdapter");
            } else {
                v7Gka = v7Gka2;
            }
            v7Gka.notifyItemChanged(c7Var.paytmBalanceWidgetPosition);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x011d  */
    public static final void eg2JS(c7 c7Var) {
        boolean z10;
        boolean z11;
        androidx.lifecycle.AfGFIA afGFIAMdZSo;
        String strC7h0nDNJ;
        Double doubleOrNull;
        String name;
        androidx.lifecycle.AfGFIA afGFIAQ621agW;
        androidx.lifecycle.AfGFIA afGFIASTQ00MK;
        androidx.lifecycle.AfGFIA afGFIAUahdTd;
        if (c7Var.takeToPgPageItem.c() && c7Var.takeToPgPageItem.a()) {
            x0 x0Var = c7Var.viewModel;
            IGmZk iGmZk = (x0Var == null || (afGFIAUahdTd = x0Var.uahdTd()) == null) ? null : (IGmZk) afGFIAUahdTd.getValue();
            x0 x0Var2 = c7Var.viewModel;
            boolean z12 = iGmZk != ((x0Var2 == null || (afGFIASTQ00MK = x0Var2.sTQ00MK()) == null) ? null : (IGmZk) afGFIASTQ00MK.getValue());
            if (!c7Var.isAddMoneyWidgetAdded || z12) {
                z10 = true;
            } else {
                x0 x0Var3 = c7Var.viewModel;
                if ((x0Var3 == null || (afGFIAQ621agW = x0Var3.q621agW()) == null) ? false : Intrinsics.areEqual(afGFIAQ621agW.getValue(), Boolean.TRUE)) {
                    c7Var.takeToPgPageItem.a(false);
                    c7Var.takeToPgPageItem.b(true);
                    n3 n3Var = c7Var.binder;
                    if (n3Var == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binder");
                        n3Var = null;
                    }
                    RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForLayoutPosition = n3Var.f3584g.findViewHolderForLayoutPosition(c7Var.addMoneyWidgetPosition);
                    if (gMtmhHQFindViewHolderForLayoutPosition instanceof S42ndFj) {
                        x0 x0Var4 = c7Var.viewModel;
                        if (x0Var4 == null || (strC7h0nDNJ = x0Var4.c7h0nDNJ()) == null || (doubleOrNull = StringsKt.toDoubleOrNull(strC7h0nDNJ)) == null) {
                            z11 = true;
                        } else if (doubleOrNull.doubleValue() >= c7Var.deeplinkMinAmountThreshold) {
                            CustomAmountTextInputEditText customAmountTextInputEditText = (CustomAmountTextInputEditText) ((S42ndFj) gMtmhHQFindViewHolderForLayoutPosition).itemView.findViewById(IN53Wicu.amw_amount_input_et);
                            if (customAmountTextInputEditText != null) {
                                customAmountTextInputEditText.setText(strC7h0nDNJ);
                            }
                            z11 = true;
                        } else {
                            String str = c7Var.TAG;
                            new Gyx10a();
                            Method enclosingMethod = Gyx10a.class.getEnclosingMethod();
                            String str2 = (enclosingMethod == null || (name = enclosingMethod.getName()) == null) ? "" : name;
                            StackTraceElement stackTraceElement = new Throwable().getStackTrace()[0];
                            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str, str2, String.valueOf(stackTraceElement != null ? Integer.valueOf(stackTraceElement.getLineNumber()) : null), "LOG_DATA", "WALLET_LANDING", null, 32, null), "Can't proceed. Deep link amount: " + strC7h0nDNJ, "");
                            z11 = false;
                        }
                        if (z11) {
                            x0 x0Var5 = c7Var.viewModel;
                            if (x0Var5 != null && (afGFIAMdZSo = x0Var5.mdZSo()) != null) {
                                afGFIAMdZSo.setValue(Boolean.TRUE);
                            }
                            ((S42ndFj) gMtmhHQFindViewHolderForLayoutPosition).baBvqf();
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                    } else {
                        z10 = true;
                    }
                } else {
                    z10 = true;
                }
            }
            if (z12) {
                UHllT.MY3jR.eszJ2B0a(c7Var, "custom_event", GAConstants.TAKE_TO_PG_PAGE_TARGET_CHANGE_EVENT, null, null, 12, null);
            }
            if (z10) {
                c7Var.takeToPgPageItem.b(false);
                yCg4C59z(c7Var, new GrTvJ4t("", false), 0L, 2, null);
            }
        }
    }

    public static final Unit egPsQi(c7 c7Var, Double d10) {
        ArrayList arrayList = c7Var.sfWalletItemList;
        V7Gka v7Gka = null;
        Object orNull = arrayList != null ? CollectionsKt.getOrNull(arrayList, c7Var.paytmBalanceWidgetPosition) : null;
        if (orNull instanceof AmPaytmBalance) {
            ((AmPaytmBalance) orNull).a(d10);
            c7Var.sfWalletItemList.set(c7Var.paytmBalanceWidgetPosition, orNull);
            V7Gka v7Gka2 = c7Var.sfWalletLandingAdapter;
            if (v7Gka2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sfWalletLandingAdapter");
            } else {
                v7Gka = v7Gka2;
            }
            v7Gka.notifyModelChanged(c7Var.paytmBalanceWidgetPosition);
        }
        return Unit.INSTANCE;
    }

    public static final void fHcjTPEy(c7 c7Var, android.view.View view) {
        x0 x0Var;
        if ((c7Var.getActivity() instanceof AddMoneyNewActivity) && p497q7.Lx1jI.eGN7m5(c7Var.requireContext())) {
            x0 x0Var2 = c7Var.viewModel;
            if (x0Var2 != null) {
                x0Var2.cD2sVQK();
            }
            if (!com.paytmbank.walletnew.utilitycommon.XbU7b.zPJpxWz() && (x0Var = c7Var.viewModel) != null) {
                x0Var.roOlr();
            }
            FragmentActivity activity = c7Var.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.paytmbank.walletnew.walletlanding.view.AddMoneyNewActivity");
            ((AddMoneyNewActivity) activity).openNewAddmoneyWalletFragment(c7Var.isCasaAccountExist, c7Var.casaAccountType);
        }
    }

    public static final void fNlKEW8(c7 c7Var) {
        n3 n3Var = c7Var.binder;
        n3 n3Var2 = null;
        if (n3Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
            n3Var = null;
        }
        n3Var.f3594q.setVisibility(8);
        LRxkbC lRxkbC = LRxkbC.eszJ2B0a;
        n3 n3Var3 = c7Var.binder;
        if (n3Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
        } else {
            n3Var2 = n3Var3;
        }
        lRxkbC.aXYSYCVY(n3Var2.f3595r);
    }

    public static final void fXhhr6w(DialogInterface dialogInterface, int i10) {
        dialogInterface.cancel();
    }

    public static final void gPR8wSDL(Activity activity, BottomSheetDialog bottomSheetDialog, android.view.View view) {
        Intent intentForAJRWebViewActivity = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getIntentForAJRWebViewActivity(activity);
        intentForAJRWebViewActivity.putExtra("url", AddMoneyConstants.ADD_MONEY_GV_KNOW_MORE_URL);
        intentForAJRWebViewActivity.putExtra("title", activity.getString(KOcix7AQ.uam_gv_t_n_c));
        activity.startActivity(intentForAJRWebViewActivity);
        bottomSheetDialog.dismiss();
    }

    public static final Unit hjl7J(c7 c7Var, Unit unit) {
        if (c7Var.f()) {
            c7Var.mEK9Xv();
            p497q7.Lx1jI.gQqCm(c7Var.getActivity(), c7Var.getString(KOcix7AQ.am_invalid_add_money_message), true, false);
        }
        return Unit.INSTANCE;
    }

    public static final Unit i73tA(c7 c7Var, String str) {
        if (!TextUtils.isEmpty(str)) {
            c7Var.handlePromoClick(c7Var.tGEOvI2());
        }
        return Unit.INSTANCE;
    }

    public static final Unit iQdQxA(c7 c7Var, SwmaT swmaT) {
        if (swmaT != null && c7Var.getActivity() != null) {
            if (!StringsKt.equals(swmaT.getStatusCode(), CJRWalletConstants.SEND_MONEY_STATUS_CODE_SUCCESS, true)) {
                String strB = swmaT.b();
                Intrinsics.checkNotNullExpressionValue(strB, "getStatusMessage(...)");
                c7Var.izL1tQ93(strB);
            } else if (swmaT.a() != null) {
                x0 x0Var = c7Var.viewModel;
                if (x0Var != null) {
                    String strC = swmaT.a().c();
                    if (strC == null) {
                        strC = "";
                    }
                    x0Var.iu8f9oI(strC);
                }
                FragmentActivity activity = c7Var.getActivity();
                if (activity != null) {
                    d dVar = d.eszJ2B0a;
                    FragmentActivity fragmentActivityRequireActivity = c7Var.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                    activity.startActivityForResult(dVar.aXYSYCVY(swmaT, fragmentActivityRequireActivity), 1001);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00cc A[PHI: r6 r7 r8 r13
  0x00cc: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v3 java.lang.String), (r6v3 java.lang.String) binds: [B:44:0x009d, B:57:0x00c3, B:59:0x00c9] A[DONT_GENERATE, DONT_INLINE]
  0x00cc: PHI (r7v1 int) = (r7v0 int), (r7v3 int), (r7v3 int) binds: [B:44:0x009d, B:57:0x00c3, B:59:0x00c9] A[DONT_GENERATE, DONT_INLINE]
  0x00cc: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v0 java.lang.String), (r8v7 java.lang.String) binds: [B:44:0x009d, B:57:0x00c3, B:59:0x00c9] A[DONT_GENERATE, DONT_INLINE]
  0x00cc: PHI (r13v3 java.lang.String) = (r13v2 java.lang.String), (r13v7 java.lang.String), (r13v7 java.lang.String) binds: [B:44:0x009d, B:57:0x00c3, B:59:0x00c9] A[DONT_GENERATE, DONT_INLINE]] */
    public static final Unit ii763sXT(c7 c7Var, DUbrP2J dUbrP2J) {
        String str;
        androidx.lifecycle.ZKBAd zKBAdXtQACAHT;
        androidx.lifecycle.ZKBAd zKBAdXtQACAHT2;
        androidx.lifecycle.ZKBAd zKBAdXtQACAHT3;
        n3 n3Var = c7Var.binder;
        V7Gka v7Gka = null;
        userWalletFreezeDetails = null;
        UserWalletFreezeDetails userWalletFreezeDetails = null;
        V7Gka v7Gka2 = null;
        if (n3Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
            n3Var = null;
        }
        RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForLayoutPosition = n3Var.f3584g.findViewHolderForLayoutPosition(c7Var.paytmBalanceWidgetPosition);
        if (gMtmhHQFindViewHolderForLayoutPosition instanceof Xuk0Xw) {
            ((Xuk0Xw) gMtmhHQFindViewHolderForLayoutPosition).yiLiUsMh(false);
        }
        if (dUbrP2J == null) {
            String freezeCode = c7Var.cachedFreezeCode;
            x0 x0Var = c7Var.viewModel;
            UserWalletFreezeDetails userWalletFreezeDetails2 = (x0Var == null || (zKBAdXtQACAHT3 = x0Var.xtQACAHT()) == null) ? null : (UserWalletFreezeDetails) zKBAdXtQACAHT3.getValue();
            if (!StringsKt.contains((CharSequence) ((userWalletFreezeDetails2 != null && freezeCode.length() == 0 && (freezeCode = userWalletFreezeDetails2.getFreezeCode()) == null) ? "" : freezeCode), (CharSequence) "MFR", true)) {
                x0 x0Var2 = c7Var.viewModel;
                if (x0Var2 != null && (zKBAdXtQACAHT2 = x0Var2.xtQACAHT()) != null) {
                    userWalletFreezeDetails = (UserWalletFreezeDetails) zKBAdXtQACAHT2.getValue();
                }
                c7Var.pI1P8L2(userWalletFreezeDetails);
            }
        } else {
            ArrayList arrayList = c7Var.sfWalletItemList;
            Object orNull = arrayList != null ? CollectionsKt.getOrNull(arrayList, c7Var.paytmBalanceWidgetPosition) : null;
            if (orNull instanceof AmPaytmBalance) {
                AmPaytmBalance amPaytmBalance = (AmPaytmBalance) orNull;
                amPaytmBalance.a(dUbrP2J.a());
                amPaytmBalance.a((UserWalletFreezeDetails) null);
                String walletRbiState = c7Var.cachedKycStatus;
                String str2 = c7Var.cachedUserState;
                int freezeStatus = c7Var.cachedFreezeStatus;
                String freezeCode2 = c7Var.cachedFreezeCode;
                x0 x0Var3 = c7Var.viewModel;
                UserWalletFreezeDetails userWalletFreezeDetails3 = (x0Var3 == null || (zKBAdXtQACAHT = x0Var3.xtQACAHT()) == null) ? null : (UserWalletFreezeDetails) zKBAdXtQACAHT.getValue();
                if (userWalletFreezeDetails3 != null) {
                    if (str2.length() == 0) {
                        str2 = userWalletFreezeDetails3.getActive() ? "ACTIVE" : "INACTIVE";
                    }
                    if (walletRbiState.length() == 0) {
                        walletRbiState = userWalletFreezeDetails3.getWalletRbiState();
                    }
                    if (freezeStatus != 0) {
                        freezeStatus = userWalletFreezeDetails3.getFreezeStatus();
                    }
                    str = (freezeCode2.length() == 0 && (freezeCode2 = userWalletFreezeDetails3.getFreezeCode()) == null) ? "" : freezeCode2;
                }
                if (StringsKt.equals(str2, "INACTIVE", true)) {
                    amPaytmBalance.a(WNxFDvX.INACTIVE);
                } else if (str.length() > 0) {
                    amPaytmBalance.a(WNxFDvX.FREEZE);
                } else {
                    amPaytmBalance.a(WNxFDvX.NONE);
                }
                amPaytmBalance.b(walletRbiState);
                amPaytmBalance.c(str2);
                amPaytmBalance.a(freezeStatus);
                amPaytmBalance.a(str);
                c7Var.sfWalletItemList.set(c7Var.paytmBalanceWidgetPosition, orNull);
                if (StringsKt.equals(str2, "INACTIVE", true)) {
                    V7Gka v7Gka3 = c7Var.sfWalletLandingAdapter;
                    if (v7Gka3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sfWalletLandingAdapter");
                    } else {
                        v7Gka2 = v7Gka3;
                    }
                    v7Gka2.mK94T(false);
                } else {
                    V7Gka v7Gka4 = c7Var.sfWalletLandingAdapter;
                    if (v7Gka4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sfWalletLandingAdapter");
                    } else {
                        v7Gka = v7Gka4;
                    }
                    v7Gka.mK94T(true);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final void ilErYR(c7 c7Var, String str) {
        String name;
        c7Var.vpaDetail = str;
        if (TextUtils.isEmpty(str)) {
            str = "";
        } else {
            Intrinsics.checkNotNull(str);
        }
        try {
            HashMap map = new HashMap();
            map.put(HawkEyeUtils.FILE_NAME, c7Var.TAG);
            new Qq2TyU2J();
            Method enclosingMethod = Qq2TyU2J.class.getEnclosingMethod();
            if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
                name = "";
            }
            map.put(HawkEyeUtils.FUNCTION_NAME, name);
            map.put(HawkEyeUtils.LINE_NUMBER, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()));
            map.put("origin", "LOG_DATA");
            map.put("flowType", "WALLET_LANDING");
            map.put(HawkEyeUtils.FLOW_DATA, str);
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.WALLET_INTEROP_SCREEN_NAME, (HashMap<String, String>) map, "", "");
        } catch (Exception e10) {
            e10.getMessage();
        }
        c7Var.ncaY0ovd();
    }

    public static final void jMuFaJ(c7 c7Var, PBCommonNetworkCall pBCommonNetworkCall, DialogInterface dialogInterface, int i10) {
        dialogInterface.cancel();
        if (!p497q7.Lx1jI.eGN7m5(c7Var.getActivity())) {
            c7Var.hKDYFgjB(pBCommonNetworkCall);
            return;
        }
        x0 x0Var = c7Var.viewModel;
        if (x0Var != null) {
            x0Var.gSaZIdj(true);
        }
        pBCommonNetworkCall.performNetworkRequest();
    }

    public static final void kNsovV(Activity activity, c7 c7Var, BottomSheetDialog bottomSheetDialog, android.view.View view) {
        androidx.databinding.JQAVH jqavhHE6Cgm;
        x0 x0Var = c7Var.viewModel;
        MkXy0K3.zDWsfFRp(activity, "gift_voucher", "gv_knowmore_closed", "/gift-voucher", CollectionsKt.arrayListOf("", "", "", (x0Var == null || (jqavhHE6Cgm = x0Var.hE6Cgm()) == null) ? null : (String) jqavhHE6Cgm.get()), null);
        bottomSheetDialog.dismiss();
    }

    public static final Unit lgDOB(c7 c7Var, String str) {
        androidx.databinding.JQAVH jqavhAdXMZ;
        android.view.View viewFindViewById;
        if (str != null) {
            n3 n3Var = c7Var.binder;
            String string = null;
            if (n3Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binder");
                n3Var = null;
            }
            RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForLayoutPosition = n3Var.f3584g.findViewHolderForLayoutPosition(c7Var.addMoneyWidgetPosition);
            if ((gMtmhHQFindViewHolderForLayoutPosition instanceof S42ndFj) && (viewFindViewById = ((S42ndFj) gMtmhHQFindViewHolderForLayoutPosition).itemView.findViewById(IN53Wicu.amw_amount_input_et)) != null) {
                viewFindViewById.requestFocus();
            }
            c7Var.gwhB7FAW();
            c7Var.mEK9Xv();
            Context context = c7Var.getContext();
            if (context != null) {
                string = context.getString(KOcix7AQ.add_money_max_amount_error, c7Var.getString(KOcix7AQ.rupees) + " " + c.eszJ2B0a.eTQUrp(str));
            }
            x0 x0Var = c7Var.viewModel;
            if (x0Var != null && (jqavhAdXMZ = x0Var.adXMZ()) != null) {
                jqavhAdXMZ.set(string);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit m4NIP(c7 c7Var, Boolean bool) {
        x0 x0Var;
        androidx.lifecycle.AfGFIA afGFIAUahdTd;
        if (bool.booleanValue() && (x0Var = c7Var.viewModel) != null && (afGFIAUahdTd = x0Var.uahdTd()) != null) {
            afGFIAUahdTd.setValue(IGmZk.TO_GIFTVOUCHER);
        }
        return Unit.INSTANCE;
    }

    public static final Unit mJ8rD82V(c7 c7Var, Boolean bool) {
        n3 n3Var = c7Var.binder;
        if (n3Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
            n3Var = null;
        }
        RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForLayoutPosition = n3Var.f3584g.findViewHolderForLayoutPosition(c7Var.paytmBalanceWidgetPosition);
        if (gMtmhHQFindViewHolderForLayoutPosition instanceof Xuk0Xw) {
            ((Xuk0Xw) gMtmhHQFindViewHolderForLayoutPosition).ydGaB1bU(false);
        }
        return Unit.INSTANCE;
    }

    public static final void mbWjAV(c7 c7Var) {
        if (c7Var.isFirstTime) {
            return;
        }
        Rect rect = new Rect();
        n3 n3Var = c7Var.binder;
        n3 n3Var2 = null;
        if (n3Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
            n3Var = null;
        }
        n3Var.f3584g.getWindowVisibleDisplayFrame(rect);
        n3 n3Var3 = c7Var.binder;
        if (n3Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
        } else {
            n3Var2 = n3Var3;
        }
        int height = n3Var2.f3584g.getRootView().getHeight();
        double d10 = height - rect.bottom;
        double d11 = ((double) height) * 0.15d;
        if (d10 > d11 && !c7Var.isKPOpen) {
            c7Var.isKPOpen = true;
            c7Var.ddYrw();
        } else {
            if (d10 > d11 || !c7Var.isKPOpen) {
                return;
            }
            c7Var.isKPOpen = false;
            c7Var.o4gzeD();
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x009d  */
    public static final Unit nixfT0(c7 c7Var, UserWalletFreezeDetails userWalletFreezeDetails) {
        boolean isDynamicBannerFeatureEnabled;
        Unit unit;
        androidx.lifecycle.AfGFIA afGFIAQ621agW;
        androidx.lifecycle.AfGFIA afGFIAQ621agW2;
        if (userWalletFreezeDetails == null) {
            c7Var.akPTh9t();
        } else {
            if (c7Var.getActivity() == null || !(c7Var.requireActivity() instanceof AddMoneyNewActivity)) {
                isDynamicBannerFeatureEnabled = false;
            } else {
                FragmentActivity fragmentActivityRequireActivity = c7Var.requireActivity();
                Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.paytmbank.walletnew.walletlanding.view.AddMoneyNewActivity");
                isDynamicBannerFeatureEnabled = ((AddMoneyNewActivity) fragmentActivityRequireActivity).getIsDynamicBannerFeatureEnabled();
            }
            if (isDynamicBannerFeatureEnabled) {
                String str = c7Var.cachedFreezeCode;
                String freezeCode = userWalletFreezeDetails.getFreezeCode();
                if (freezeCode == null) {
                    freezeCode = "";
                }
                boolean zAreEqual = Intrinsics.areEqual(str, freezeCode);
                unit = null;
                if (!zAreEqual || StringsKt.equals(c7Var.cachedUserState, "ACTIVE", true) != userWalletFreezeDetails.getActive() || c7Var.cachedFreezeStatus != userWalletFreezeDetails.getFreezeStatus()) {
                    CJRFetchUserDetailsManager.fetchUserDetailsAndCache$default(FetchUserDetailsIntent.DATA_MISMATCH, c7Var.new AfGFIA(userWalletFreezeDetails), false, 4, null);
                    unit = Unit.INSTANCE;
                } else if (StringsKt.equals(c7Var.cachedUserState, "INACTIVE", true)) {
                    x0 x0Var = c7Var.viewModel;
                    if (x0Var != null && (afGFIAQ621agW2 = x0Var.q621agW()) != null) {
                        afGFIAQ621agW2.setValue(Boolean.FALSE);
                    }
                    c7Var.mEK9Xv();
                    unit = Unit.INSTANCE;
                } else {
                    x0 x0Var2 = c7Var.viewModel;
                    if (x0Var2 != null && (afGFIAQ621agW = x0Var2.q621agW()) != null) {
                        afGFIAQ621agW.setValue(Boolean.TRUE);
                    }
                    c7Var.akPTh9t();
                    x0 x0Var3 = c7Var.viewModel;
                    if (x0Var3 != null) {
                        x0Var3.ziEMq();
                        unit = Unit.INSTANCE;
                    }
                }
            } else {
                c7Var.pI1P8L2(userWalletFreezeDetails);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                c7Var.akPTh9t();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit odQfI1(c7 c7Var, YHkH3a yHkH3a) {
        c7Var.hKDYFgjB((PBCommonNetworkCall) yHkH3a.eszJ2B0a());
        return Unit.INSTANCE;
    }

    public static final void qCGxj(c7 c7Var, android.view.View view) {
        FragmentActivity activity = c7Var.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public static final Unit qYChtxHu(c7 c7Var, String str) {
        c7Var.eTQUrp(str);
        return Unit.INSTANCE;
    }

    public static final void r3XKhbvb(BottomSheetBehavior bottomSheetBehavior, DialogInterface dialogInterface) {
        bottomSheetBehavior.setState(4);
    }

    public static final void rXpArQh(c7 c7Var) {
        FragmentActivity activity;
        FragmentActivity activity2 = c7Var.getActivity();
        if (activity2 == null || activity2.isFinishing() || (activity = c7Var.getActivity()) == null) {
            return;
        }
        activity.finish();
    }

    public static final Unit rqdlQdup(c7 c7Var, Boolean bool) {
        c7Var.subWalletVisibilityStatus = bool.booleanValue();
        return Unit.INSTANCE;
    }

    public static final Unit t9z87atr(c7 c7Var, Boolean bool) {
        ArrayList arrayList = c7Var.sfWalletItemList;
        V7Gka v7Gka = null;
        Object orNull = arrayList != null ? CollectionsKt.getOrNull(arrayList, c7Var.paytmBalanceWidgetPosition) : null;
        if (orNull instanceof AmPaytmBalance) {
            ((AmPaytmBalance) orNull).a(bool.booleanValue());
            c7Var.sfWalletItemList.set(c7Var.paytmBalanceWidgetPosition, orNull);
            V7Gka v7Gka2 = c7Var.sfWalletLandingAdapter;
            if (v7Gka2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sfWalletLandingAdapter");
            } else {
                v7Gka = v7Gka2;
            }
            v7Gka.notifyItemChanged(c7Var.paytmBalanceWidgetPosition);
        }
        return Unit.INSTANCE;
    }

    public static final Unit uQYm2Wum(c7 c7Var, Boolean bool) {
        String str;
        if (bool.booleanValue()) {
            x0 x0Var = c7Var.viewModel;
            if ((x0Var != null ? x0Var.f65E22u() : 0.0d) <= 0.0d && (str = c7Var.kycState) != null && str.equals("PAYTM_MIN_KYC")) {
                c7Var.rDW7xvU(true);
            }
        } else {
            c7Var.mEK9Xv();
        }
        if (!c7Var.needToTracePaytmBalance) {
            c7Var.needToTracePaytmBalance = true;
        } else if (c7Var.getActivity() != null && (c7Var.requireActivity() instanceof AddMoneyNewActivity)) {
            FragmentActivity fragmentActivityRequireActivity = c7Var.requireActivity();
            Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.paytmbank.walletnew.walletlanding.view.AddMoneyNewActivity");
            AddMoneyNewActivity addMoneyNewActivity = (AddMoneyNewActivity) fragmentActivityRequireActivity;
            if (addMoneyNewActivity.getIsSFLoadingTraceEnabled()) {
                addMoneyNewActivity.stopSwipeTraceForPaytmBalance();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit ujRx4Hw0(c7 c7Var, Boolean bool) {
        ArrayList arrayList = c7Var.sfWalletItemList;
        V7Gka v7Gka = null;
        Object orNull = arrayList != null ? CollectionsKt.getOrNull(arrayList, c7Var.paytmBalanceWidgetPosition) : null;
        if (orNull instanceof AmPaytmBalance) {
            ((AmPaytmBalance) orNull).b(bool.booleanValue());
            c7Var.sfWalletItemList.set(c7Var.paytmBalanceWidgetPosition, orNull);
            V7Gka v7Gka2 = c7Var.sfWalletLandingAdapter;
            if (v7Gka2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sfWalletLandingAdapter");
            } else {
                v7Gka = v7Gka2;
            }
            v7Gka.notifyItemChanged(c7Var.paytmBalanceWidgetPosition);
        }
        return Unit.INSTANCE;
    }

    public static final void veWbWp(c7 c7Var, String str) {
        RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForLayoutPosition;
        c7Var.c(str);
        n3 n3Var = null;
        V7Gka v7Gka = null;
        n3 n3Var2 = null;
        if (TextUtils.isEmpty(str)) {
            x0 x0Var = c7Var.viewModel;
            if (x0Var != null) {
                x0Var.n40GqHTQ();
            }
            c7Var.isPromoApplied = false;
            V7Gka v7Gka2 = c7Var.sfWalletLandingAdapter;
            if (v7Gka2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sfWalletLandingAdapter");
                v7Gka2 = null;
            }
            if (v7Gka2.getItemCount() == 1) {
                n3 n3Var3 = c7Var.binder;
                if (n3Var3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binder");
                } else {
                    n3Var2 = n3Var3;
                }
                gMtmhHQFindViewHolderForLayoutPosition = n3Var2.f3584g.findViewHolderForLayoutPosition(0);
            } else {
                n3 n3Var4 = c7Var.binder;
                if (n3Var4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binder");
                } else {
                    n3Var = n3Var4;
                }
                gMtmhHQFindViewHolderForLayoutPosition = n3Var.f3584g.findViewHolderForLayoutPosition(c7Var.addMoneyWidgetPosition);
            }
            if (gMtmhHQFindViewHolderForLayoutPosition instanceof S42ndFj) {
                ((S42ndFj) gMtmhHQFindViewHolderForLayoutPosition).f4bPf(false, "", "");
            }
        } else {
            c7Var.isPromoApplied = true;
            c7Var.oOerG9Fl();
            V7Gka v7Gka3 = c7Var.sfWalletLandingAdapter;
            if (v7Gka3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sfWalletLandingAdapter");
            } else {
                v7Gka = v7Gka3;
            }
            v7Gka.notifyModelChanged(c7Var.addMoneyWidgetPosition);
        }
        c7Var.mPromoCode = str;
    }

    public static final Unit wfoNLtWI(c7 c7Var, YHkH3a yHkH3a) {
        PBNetworkResponse pBNetworkResponse;
        String name;
        if (yHkH3a != null) {
            PBNetworkCustomError pBNetworkCustomError = (PBNetworkCustomError) yHkH3a.eszJ2B0a();
            if (PBNetworkCustomError.ErrorType.NetworkError.equals(pBNetworkCustomError != null ? pBNetworkCustomError.getErrorType() : null)) {
                c7Var.hKDYFgjB(null);
            } else {
                c.eszJ2B0a.qLLw0g(c7Var.getActivity(), pBNetworkCustomError, AddMoneyNewActivity.class.getCanonicalName(), null, Boolean.FALSE);
                String str = c7Var.TAG;
                new ZKBAd();
                Method enclosingMethod = ZKBAd.class.getEnclosingMethod();
                HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str, (enclosingMethod == null || (name = enclosingMethod.getName()) == null) ? "" : name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), SDKConstants.API_ERROR, "WALLET_LANDING", String.valueOf((pBNetworkCustomError == null || (pBNetworkResponse = pBNetworkCustomError.networkResponse) == null) ? null : Integer.valueOf(pBNetworkResponse.statusCode))), "Error message: " + (pBNetworkCustomError != null ? pBNetworkCustomError.getMessage() : null), "");
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit xUx1Ru(c7 c7Var, List list) {
        ArrayList arrayList = c7Var.sfWalletItemList;
        V7Gka v7Gka = null;
        Object orNull = arrayList != null ? CollectionsKt.getOrNull(arrayList, c7Var.paytmBalanceWidgetPosition) : null;
        if (orNull instanceof AmPaytmBalance) {
            ((AmPaytmBalance) orNull).a(list);
            c7Var.sfWalletItemList.set(c7Var.paytmBalanceWidgetPosition, orNull);
            V7Gka v7Gka2 = c7Var.sfWalletLandingAdapter;
            if (v7Gka2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sfWalletLandingAdapter");
            } else {
                v7Gka = v7Gka2;
            }
            v7Gka.notifyModelChanged(c7Var.paytmBalanceWidgetPosition);
        }
        return Unit.INSTANCE;
    }

    public static final Unit xpUQKT(c7 c7Var, List list) {
        ArrayList arrayList = c7Var.sfWalletItemList;
        V7Gka v7Gka = null;
        Object orNull = arrayList != null ? CollectionsKt.getOrNull(arrayList, c7Var.transitCardWidgetPosition) : null;
        if (orNull instanceof WalletTransitCardItem) {
            if (list.isEmpty()) {
                c7Var.sfWalletItemList.remove(c7Var.transitCardWidgetPosition);
                V7Gka v7Gka2 = c7Var.sfWalletLandingAdapter;
                if (v7Gka2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sfWalletLandingAdapter");
                } else {
                    v7Gka = v7Gka2;
                }
                v7Gka.sMxPLer(c7Var.transitCardWidgetPosition);
            } else {
                WalletTransitCardItem walletTransitCardItem = (WalletTransitCardItem) orNull;
                walletTransitCardItem.a(false);
                walletTransitCardItem.a(list);
                c7Var.sfWalletItemList.set(c7Var.transitCardWidgetPosition, orNull);
                V7Gka v7Gka3 = c7Var.sfWalletLandingAdapter;
                if (v7Gka3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sfWalletLandingAdapter");
                } else {
                    v7Gka = v7Gka3;
                }
                v7Gka.notifyModelChanged(c7Var.transitCardWidgetPosition);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void yCg4C59z(c7 c7Var, GrTvJ4t grTvJ4t, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        c7Var.vpxfL5(grTvJ4t, j10);
    }

    public static final Unit zHXKq7(c7 c7Var, A7mylo a7mylo) {
        androidx.lifecycle.AfGFIA afGFIAJZtQfzH;
        androidx.lifecycle.AfGFIA afGFIAJZtQfzH2;
        androidx.lifecycle.AfGFIA afGFIAJZtQfzH3;
        if (a7mylo.c()) {
            x0 x0Var = c7Var.viewModel;
            if (x0Var != null && (afGFIAJZtQfzH3 = x0Var.jZtQfzH()) != null) {
                afGFIAJZtQfzH3.postValue(Boolean.FALSE);
            }
            c7Var.mEK9Xv();
            if (a7mylo.b()) {
                String str = c7Var.kycState;
                if (str == null || !str.equals(RsBhoBTN.PAYTM_PRIME_WALLET.toString())) {
                    String strA = a7mylo.a();
                    if (strA.length() == 0) {
                        strA = c7Var.getString(KOcix7AQ.am_limit_reached_default_message);
                        Intrinsics.checkNotNullExpressionValue(strA, "getString(...)");
                    }
                    c7Var.gN3IwJ(strA);
                } else {
                    c7Var.izL1tQ93(a7mylo.a());
                }
            } else {
                c7Var.izL1tQ93(a7mylo.a());
            }
        } else {
            x0 x0Var2 = c7Var.viewModel;
            if ((x0Var2 == null || (afGFIAJZtQfzH2 = x0Var2.jZtQfzH()) == null) ? false : Intrinsics.areEqual(afGFIAJZtQfzH2.getValue(), Boolean.TRUE)) {
                x0 x0Var3 = c7Var.viewModel;
                if (x0Var3 != null && (afGFIAJZtQfzH = x0Var3.jZtQfzH()) != null) {
                    afGFIAJZtQfzH.postValue(Boolean.FALSE);
                }
                c7Var.ixFdeR(null);
            } else {
                x0 x0Var4 = c7Var.viewModel;
                if (x0Var4 != null) {
                    x0Var4.nuVNgEgU(true);
                }
                c7Var.xDJjduz(true);
                f0.INSTANCE.eszJ2B0a(p4g65ppv.LNd998w.aXYSYCVY(TuplesKt.to("amount", c7Var.enteredEditTextAmount))).show(c7Var.getChildFragmentManager(), "AddMoneySubscriptionBottomSheet");
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit zYSqZs0r(c7 c7Var, Boolean bool) {
        if (bool.booleanValue()) {
            yCg4C59z(c7Var, new GrTvJ4t("Please wait", true), 0L, 2, null);
        } else if (c7Var.takeToPgPageItem.d()) {
            c7Var.vpxfL5(new GrTvJ4t("", false), SFConstants.SF_INFO_BAR_SWITCHING_DELAY);
        }
        return Unit.INSTANCE;
    }

    public final void B() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            P2bListenerProvider.INSTANCE.getP2bInteractionListener().getPasscodeStatus(activity, new NUIvmoc(this));
        }
    }

    @Override // com.paytmbank.walletnew.UHllT
    public Activity a() {
        if (getActivity() != null) {
            return requireActivity();
        }
        return null;
    }

    public final void aDOYv() {
        androidx.lifecycle.ZKBAd zKBAdNimiGA;
        x0 x0Var = this.viewModel;
        if (x0Var == null || (zKBAdNimiGA = x0Var.nimiGA()) == null) {
            return;
        }
        zKBAdNimiGA.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.KwfuHA
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return c7.dNJwzjp3(this.njNibPNp, (Boolean) obj);
            }
        }));
    }

    public final void aIDER(Context context, Integer passbookType, AMSubWallet wallet) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wallet, "wallet");
        Intent intent = new Intent(context, (Class<?>) PassbookSubwalletActivity.class);
        intent.putExtra("display_name", wallet.getDisplayName());
        intent.putExtra("subwallet-list", dtqdTx(passbookType, wallet));
        intent.putExtra("sub_wallet_type", passbookType);
        intent.putExtra("isOpenFromNewPassbook", true);
        intent.setFlags(603979776);
        context.startActivity(intent);
    }

    @Override // com.paytmbank.walletnew.UHllT
    public void aJzbOa5L(com.paytm.eventflux.sdk.GU39Hcg eventData) {
        String string;
        String name;
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        try {
            if (eventData.toString() != null) {
                string = eventData.toString();
                Intrinsics.checkNotNull(string);
            } else {
                string = "";
            }
            HashMap map = new HashMap();
            map.put(HawkEyeUtils.FILE_NAME, this.TAG);
            new N1vNRFSd();
            Method enclosingMethod = N1vNRFSd.class.getEnclosingMethod();
            if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
                name = "";
            }
            map.put(HawkEyeUtils.FUNCTION_NAME, name);
            map.put(HawkEyeUtils.LINE_NUMBER, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()));
            map.put("origin", "LOG_DATA");
            map.put("flowType", "WALLET_LANDING");
            map.put(HawkEyeUtils.FLOW_DATA, string);
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.WALLET_INTEROP_SCREEN_NAME, (HashMap<String, String>) map, "", "");
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void ag50RLn1(AMSubWallet amSubWallet) {
        String name;
        int subWalletType = amSubWallet.getSubWalletType();
        PassbookType passbookType = PassbookType.PAYTM_WALLET;
        if (subWalletType == passbookType.getValue()) {
            if (getActivity() == null || !isAdded()) {
                return;
            }
            UHllT.MY3jR.eszJ2B0a(this, "custom_event", GAConstants.PAYTM_BALANCE_ITEM_CLICKED, CollectionsKt.arrayListOf(passbookType.getWalletName()), null, 8, null);
            IAddMoneyListener addMoneyListener = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            addMoneyListener.checkDeepLinking(fragmentActivityRequireActivity, AddMoneyDeepLinkConstant.DL_OPEN_PB_WALLET);
            return;
        }
        PassbookType passbookType2 = PassbookType.FOOD_WALLET;
        if (subWalletType == passbookType2.getValue()) {
            if (getActivity() == null || !isAdded()) {
                return;
            }
            UHllT.MY3jR.eszJ2B0a(this, "custom_event", GAConstants.PAYTM_BALANCE_ITEM_CLICKED, CollectionsKt.arrayListOf(passbookType2.getWalletName()), null, 8, null);
            zqnm7T(amSubWallet.getSubWalletType(), amSubWallet.getId(), amSubWallet.getIssuerId());
            return;
        }
        PassbookType passbookType3 = PassbookType.FUEL_WALLET;
        String str = "";
        if (subWalletType == passbookType3.getValue()) {
            if (getActivity() == null || !isAdded()) {
                return;
            }
            UHllT.MY3jR.eszJ2B0a(this, "custom_event", GAConstants.PAYTM_BALANCE_ITEM_CLICKED, CollectionsKt.arrayListOf(passbookType3.getWalletName()), null, 8, null);
            zqnm7T(amSubWallet.getSubWalletType(), amSubWallet.getId(), "");
            return;
        }
        PassbookType passbookType4 = PassbookType.ALLOWALANCE_WALLET;
        if (subWalletType == passbookType4.getValue()) {
            if (getActivity() == null || !isAdded()) {
                return;
            }
            UHllT.MY3jR.eszJ2B0a(this, "custom_event", GAConstants.PAYTM_BALANCE_ITEM_CLICKED, CollectionsKt.arrayListOf(passbookType4.getWalletName()), null, 8, null);
            zqnm7T(amSubWallet.getSubWalletType(), amSubWallet.getId(), amSubWallet.getIssuerId());
            return;
        }
        PassbookType passbookType5 = PassbookType.GIFT_VOUCHER;
        if (subWalletType == passbookType5.getValue()) {
            if (getActivity() == null || !isAdded()) {
                return;
            }
            UHllT.MY3jR.eszJ2B0a(this, "custom_event", GAConstants.PAYTM_BALANCE_ITEM_CLICKED, CollectionsKt.arrayListOf(passbookType5.getWalletName()), null, 8, null);
            zqnm7T(amSubWallet.getSubWalletType(), amSubWallet.getId(), amSubWallet.getIssuerId());
            return;
        }
        PassbookType passbookType6 = PassbookType.COMMUNICATION_WALLET;
        if (subWalletType == passbookType6.getValue()) {
            if (getActivity() == null || !isAdded()) {
                return;
            }
            UHllT.MY3jR.eszJ2B0a(this, "custom_event", GAConstants.PAYTM_BALANCE_ITEM_CLICKED, CollectionsKt.arrayListOf(passbookType6.getWalletName()), null, 8, null);
            zqnm7T(amSubWallet.getSubWalletType(), amSubWallet.getId(), amSubWallet.getIssuerId());
            return;
        }
        PassbookType passbookType7 = PassbookType.GIFT_CARDS;
        if (subWalletType == passbookType7.getValue()) {
            if (getActivity() == null || !isAdded()) {
                return;
            }
            UHllT.MY3jR.eszJ2B0a(this, "custom_event", GAConstants.PAYTM_BALANCE_ITEM_CLICKED, CollectionsKt.arrayListOf(passbookType7.getWalletName()), null, 8, null);
            zqnm7T(amSubWallet.getSubWalletType(), amSubWallet.getId(), amSubWallet.getIssuerId());
            return;
        }
        PassbookType passbookType8 = PassbookType.TRANSIT;
        if (subWalletType == passbookType8.getValue()) {
            if (getActivity() == null || !isAdded()) {
                return;
            }
            UHllT.MY3jR.eszJ2B0a(this, "custom_event", GAConstants.PAYTM_BALANCE_ITEM_CLICKED, CollectionsKt.arrayListOf(passbookType8.getWalletName()), null, 8, null);
            AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
            IAddMoneyListener addMoneyListener2 = companion.getAddMoneyListener();
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            addMoneyListener2.checkDeepLinking(fragmentActivityRequireActivity2, companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.ADDMONEY_TRANSIT_WALLET_DEEPLINK_KEY, "paytmmp://mini-app?aId=2ec00a6a370f45519bcfdc14539f4b10&data=eyJwYXJhbXMiOiIiLCJwYXRoIjoiL21hbmFnZS10YXAtY2FyZCIsInNwYXJhbXMiOnsicHVsbFJlZnJlc2giOmZhbHNlLCJjYW5QdWxsRG93biI6ZmFsc2UsInNob3dUaXRsZUJhciI6ZmFsc2UsInJlbmRlcldpdGhpblNhZmVBcmVhIjp0cnVlfX0="));
            return;
        }
        PassbookType passbookType9 = PassbookType.TOLL;
        if (subWalletType == passbookType9.getValue()) {
            if (getActivity() == null || !isAdded()) {
                return;
            }
            UHllT.MY3jR.eszJ2B0a(this, "custom_event", GAConstants.PAYTM_BALANCE_ITEM_CLICKED, CollectionsKt.arrayListOf(passbookType9.getWalletName()), null, 8, null);
            AddMoneyListenerProvider.Companion companion2 = AddMoneyListenerProvider.INSTANCE;
            IAddMoneyListener addMoneyListener3 = companion2.getAddMoneyListener();
            FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
            addMoneyListener3.checkDeepLinking(fragmentActivityRequireActivity3, companion2.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_FASTAG_SUB_WALLET_DEEPLINK, "paytmmp://mini-app?aId=dcdb8651f559d43d96061bd7b6d0a940fe456b49&data=eyJwYXJhbXMiOiIiLCJwYXRoIjoiL21hbmFnZS1mYXN0YWciLCJzcGFyYW1zIjp7InNob3dTdGF0dXNCYXIiOnRydWUsInJlbmRlcldpdGhpblNhZmVBcmVhIjp0cnVlLCJzaG93VGl0bGVCYXIiOmZhbHNlfX0=&url=https://paytm.com"));
            return;
        }
        if (getActivity() == null || !isAdded()) {
            return;
        }
        String displayName = amSubWallet.getDisplayName();
        Intrinsics.checkNotNull(displayName);
        String lowerCase = displayName.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        UHllT.MY3jR.eszJ2B0a(this, "custom_event", GAConstants.PAYTM_BALANCE_ITEM_CLICKED, CollectionsKt.arrayListOf(StringsKt.replace$default(lowerCase, " ", "_", false, 4, (Object) null)), null, 8, null);
        try {
            HashMap map = new HashMap();
            map.put(HawkEyeUtils.FILE_NAME, this.TAG);
            new GMtmhHQ();
            Method enclosingMethod = GMtmhHQ.class.getEnclosingMethod();
            if (enclosingMethod != null && (name = enclosingMethod.getName()) != null) {
                str = name;
            }
            map.put(HawkEyeUtils.FUNCTION_NAME, str);
            map.put(HawkEyeUtils.LINE_NUMBER, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()));
            map.put("origin", "LOG_DATA");
            map.put("flowType", "WALLET_LANDING");
            String string = getString(KOcix7AQ.am_hawkeye_new_sub_wallet_msg, String.valueOf(amSubWallet.getSubWalletType()), String.valueOf(amSubWallet.getId()), amSubWallet.getIssuerId());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.FLOW_NAME_HANDLE_NEW_SUB_WALLET, (HashMap<String, String>) map, string, AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_GENERIC_SUB_WALLET_DEEPLINK, "paytmmp://cash_wallet?featuretype=cash_ledger&tab=subwallet"));
        } catch (Exception e10) {
            e10.getMessage();
        }
        zqnm7T(amSubWallet.getSubWalletType(), amSubWallet.getId(), amSubWallet.getIssuerId());
    }

    public final void akPTh9t() {
        n3 n3Var = this.binder;
        if (n3Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
            n3Var = null;
        }
        n3Var.f3584g.post(new Runnable() { // from class: com.paytmbank.walletnew.Uwwei
            @Override // java.lang.Runnable
            public final void run() {
                c7.eg2JS(this.njNibPNp);
            }
        });
    }

    public final void awwDYus() {
        androidx.lifecycle.ZKBAd zKBAdQIyFhFZs;
        x0 x0Var = this.viewModel;
        if (x0Var == null || (zKBAdQIyFhFZs = x0Var.qIyFhFZs()) == null) {
            return;
        }
        zKBAdQIyFhFZs.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.XZrRsIp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return c7.ujRx4Hw0(this.njNibPNp, (Boolean) obj);
            }
        }));
    }

    @Override // com.paytmbank.walletnew.UHllT
    /* JADX INFO: renamed from: b, reason: from getter */
    public InternationalUserConfig getInternationUserConfig() {
        return this.internationUserConfig;
    }

    public final void bPMWP() {
        androidx.lifecycle.ZKBAd zKBAdFxjjp3L;
        x0 x0Var = this.viewModel;
        if (x0Var == null || (zKBAdFxjjp3L = x0Var.fxjjp3L()) == null) {
            return;
        }
        zKBAdFxjjp3L.observe(getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.walletnew.LvJBllW
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                c7.veWbWp(this.njNibPNp, (String) obj);
            }
        });
    }

    @Override // com.paytmbank.walletnew.UHllT
    /* JADX INFO: renamed from: c, reason: from getter */
    public boolean getIsInternationalNumber() {
        return this.isInternationalNumber;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0029  */
    public final void cHqesYC() {
        boolean z10;
        String strANB31q = p497q7.Lx1jI.aNB31q(getActivity());
        String stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_LOW_BALANCE_ENABLED_VERSION, AddMoneyConstants.WALLET_COMPLIANCE_DEFAULT_VERSION);
        if (stringfromGTM.length() > 0) {
            CJRWalletUtility cJRWalletUtility = CJRWalletUtility.INSTANCE;
            Intrinsics.checkNotNull(strANB31q);
            if (cJRWalletUtility.isFeatureCompatibleWithMinVersion(stringfromGTM, strANB31q)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        this.isLowBalanceTagEnabled = z10;
        if (z10) {
            this.isLowBalanceTagEnabled = ydGOtm8();
        }
    }

    public final void cSdI7() {
        androidx.lifecycle.AfGFIA afGFIAQ621agW;
        if (this.sfWalletItemList.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.sfWalletItemList;
        V7Gka v7Gka = null;
        n3 n3Var = null;
        Object orNull = arrayList != null ? CollectionsKt.getOrNull(arrayList, this.paytmBalanceWidgetPosition) : null;
        if (orNull instanceof AmPaytmBalance) {
            AmPaytmBalance amPaytmBalance = (AmPaytmBalance) orNull;
            amPaytmBalance.a((UserWalletFreezeDetails) null);
            amPaytmBalance.a((DUbrP2J.MY3jR) null);
            amPaytmBalance.a(WNxFDvX.NONE);
            amPaytmBalance.b("");
            amPaytmBalance.c("");
            amPaytmBalance.a(0);
            amPaytmBalance.a("");
            this.sfWalletItemList.set(this.paytmBalanceWidgetPosition, orNull);
            V7Gka v7Gka2 = this.sfWalletLandingAdapter;
            if (v7Gka2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sfWalletLandingAdapter");
                v7Gka2 = null;
            }
            if (v7Gka2.eTQUrp()) {
                n3 n3Var2 = this.binder;
                if (n3Var2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binder");
                } else {
                    n3Var = n3Var2;
                }
                RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForLayoutPosition = n3Var.f3584g.findViewHolderForLayoutPosition(this.paytmBalanceWidgetPosition);
                if (gMtmhHQFindViewHolderForLayoutPosition instanceof Xuk0Xw) {
                    ((Xuk0Xw) gMtmhHQFindViewHolderForLayoutPosition).hOK23P5();
                    return;
                }
                return;
            }
            x0 x0Var = this.viewModel;
            if (x0Var != null && (afGFIAQ621agW = x0Var.q621agW()) != null) {
                afGFIAQ621agW.setValue(Boolean.TRUE);
            }
            V7Gka v7Gka3 = this.sfWalletLandingAdapter;
            if (v7Gka3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sfWalletLandingAdapter");
            } else {
                v7Gka = v7Gka3;
            }
            v7Gka.mK94T(true);
        }
    }

    @Override // com.paytmbank.walletnew.UHllT
    public void d(String addedAmount) {
        Intrinsics.checkNotNullParameter(addedAmount, "addedAmount");
        FtRxP0tp ftRxP0tp = new FtRxP0tp();
        Bundle bundle = new Bundle();
        bundle.putSerializable("amount", p497q7.Lx1jI.gOqrBax(addedAmount));
        ftRxP0tp.setArguments(bundle);
        ftRxP0tp.show(getChildFragmentManager(), FtRxP0tp.class.getName());
    }

    public final void ddYrw() {
        uYRSwDm(8);
        a(0);
        this.isAddMoneyWidgetExpandedMode = true;
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.sfWalletItemList.get(this.addMoneyWidgetPosition));
        V7Gka v7Gka = this.sfWalletLandingAdapter;
        if (v7Gka == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sfWalletLandingAdapter");
            v7Gka = null;
        }
        v7Gka.submitList(arrayList);
    }

    public final MultiSubWallet dtqdTx(Integer passbookType, AMSubWallet amSubWallet) {
        try {
            Object objFromJson = new Gson().fromJson(new Gson().toJson(amSubWallet), (Class<Object>) CJRSubWallet.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            CJRSubWallet cJRSubWallet = (CJRSubWallet) objFromJson;
            MultiSubWallet multiSubWallet = new MultiSubWallet(passbookType != null ? passbookType.intValue() : 0, false);
            multiSubWallet.addSubWallet(cJRSubWallet);
            return multiSubWallet;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void dxmdhl6() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            v8p4FNN();
            return;
        }
        if (!arguments.containsKey("amount")) {
            v8p4FNN();
            return;
        }
        double d10 = arguments.getDouble("amount");
        if (d10 <= this.deeplinkMinAmountThreshold) {
            x0 x0Var = this.viewModel;
            if (x0Var != null) {
                c cVar = c.eszJ2B0a;
                String strMam7B = p497q7.Lx1jI.mam7B(Double.valueOf(d10));
                if (strMam7B == null) {
                    strMam7B = "";
                }
                String strIvfTYNl = cVar.ivfTYNl(strMam7B);
                x0Var.mVdmkF(strIvfTYNl != null ? strIvfTYNl : "");
            }
            v8p4FNN();
            return;
        }
        String strMam7B2 = p497q7.Lx1jI.mam7B(Double.valueOf(d10));
        if (strMam7B2 == null) {
            strMam7B2 = "";
        }
        this.mAmount = strMam7B2;
        String strIvfTYNl2 = c.eszJ2B0a.ivfTYNl(strMam7B2);
        String str = strIvfTYNl2 != null ? strIvfTYNl2 : "";
        this.enteredEditTextAmount = str;
        this.initialAmount = str;
        x0 x0Var2 = this.viewModel;
        if (x0Var2 != null) {
            x0Var2.mVdmkF(str);
        }
    }

    @Override // com.paytmbank.walletnew.UHllT
    public List e() {
        String name;
        try {
            Object objFromJson = new Gson().fromJson(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_WALLET_FREEZE_DATA, AddMoneyConstants.AM_WALLET_FREEZE_DATA_LOCALISED), new m().getType());
            Intrinsics.checkNotNull(objFromJson);
            return (List) objFromJson;
        } catch (Exception e10) {
            String str = this.TAG;
            new LksRT6();
            Method enclosingMethod = LksRT6.class.getEnclosingMethod();
            if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
                name = "";
            }
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str, name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOCAL_ERROR", "WALLET_LANDING", null, 32, null), "WalletFreezeData catch block message: " + e10.getMessage(), "");
            return new ArrayList();
        }
    }

    public final void eHSR2Y6h(String amount) {
        String name;
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        if (companion.getAddMoneyListener().getBooleanValueFromGTM(AddMoneyGTMConstants.AM_SUBSCRIPTION_WRONG_AMOUNT_CRASH_LOG_ENABLED, true)) {
            String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.ADD_MONEY_AMOUNT_KEY, "");
            String stringfromGTM2 = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_DEFAULT_AMOUNT, "");
            try {
                String displayName = Locale.getDefault().getDisplayName();
                String string = Settings.Secure.getString(requireContext().getContentResolver(), "default_input_method");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = "Testing WrongAmountCrashLog Amount: " + amount + ", current keyboard: " + string + ", deviceDisplayLanguage: " + displayName + ", addMoneyExperimentAmount: " + stringfromGTM + " & addMoneyDefaultAmount: " + stringfromGTM2;
                Ac.HicDZW.eLbhX59K(str);
                if (getActivity() != null) {
                    Object systemService = requireActivity().getSystemService("input_method");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                    InputMethodSubtype currentInputMethodSubtype = ((InputMethodManager) systemService).getCurrentInputMethodSubtype();
                    String locale = currentInputMethodSubtype != null ? currentInputMethodSubtype.getLocale() : null;
                    if (locale != null) {
                        String displayLanguage = new Locale(locale).getDisplayLanguage();
                        Intrinsics.checkNotNullExpressionValue(displayLanguage, "getDisplayLanguage(...)");
                        String str2 = "Testing WrongAmountCrashLog localeString: " + locale + " & currentLanguage: " + displayLanguage;
                        Ac.HicDZW.eLbhX59K(str2);
                        str = ((Object) str) + " & " + ((Object) str2);
                    }
                }
                HashMap map = new HashMap();
                map.put(HawkEyeUtils.FILE_NAME, this.TAG);
                new MY3jR();
                Method enclosingMethod = MY3jR.class.getEnclosingMethod();
                if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
                    name = "";
                }
                map.put(HawkEyeUtils.FUNCTION_NAME, name);
                map.put(HawkEyeUtils.LINE_NUMBER, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()));
                map.put("origin", "LOCAL_ERROR");
                map.put("flowType", "WALLET_LANDING");
                HawkEyeUtils.sendSilentHawkEyeEvent(this.TAG, (HashMap<String, String>) map, str, "");
            } catch (Exception unused) {
                Ac.HicDZW.eLbhX59K("Testing WrongAmountCrashLog catch block");
            }
        }
    }

    public final void eHqOrL0f() {
        androidx.lifecycle.ZKBAd zKBAdP7HVIC;
        x0 x0Var = this.viewModel;
        if (x0Var == null || (zKBAdP7HVIC = x0Var.p7HVIC()) == null) {
            return;
        }
        zKBAdP7HVIC.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.ARNUWjfH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return c7.b2Rm3GCi(this.njNibPNp, (Pair) obj);
            }
        }));
    }

    public final void eKMa02P() {
        androidx.lifecycle.AfGFIA afGFIAUahdTd;
        x0 x0Var = this.viewModel;
        if (x0Var == null || (afGFIAUahdTd = x0Var.uahdTd()) == null) {
            return;
        }
        afGFIAUahdTd.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.EwWEUyG
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return c7.aDAs2Wj(this.njNibPNp, (IGmZk) obj);
            }
        }));
    }

    @Override // com.paytmbank.walletnew.UHllT
    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public boolean getIsFirstTime() {
        return this.isFirstTime;
    }

    public final void eQJA4mG() {
        x0 x0Var = this.viewModel;
        if (x0Var != null) {
            x0Var.ewis9(false);
        }
        hYBrF(new GrTvJ4t("", false));
    }

    @Override // com.paytmbank.walletnew.UHllT
    public void eS7gMnr(String event, String action, ArrayList labels, Map custom) {
        androidx.databinding.JQAVH jqavhHE6Cgm;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(labels, "labels");
        String str = this.kycState;
        x0 x0Var = this.viewModel;
        V5yw5Kcl.zPJpxWz(this, event, action, labels, str, (x0Var == null || (jqavhHE6Cgm = x0Var.hE6Cgm()) == null) ? null : (String) jqavhHE6Cgm.get(), GAConstants.WALLET_HOME_SCREEN_NAME, custom);
    }

    public final void eTQUrp(String subscriptionAmount) {
        this.subscriptionAmount = subscriptionAmount;
        if (!this.isAddMoneyWidgetExpandedMode) {
            sMxPLer(subscriptionAmount);
        } else {
            this.callDestinationForPayment = true;
            kizXFy();
        }
    }

    public final void eYV4OT() {
        n3 n3Var = this.binder;
        if (n3Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
            n3Var = null;
        }
        n3Var.f3579b.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.paytmbank.walletnew.EkcMGl
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                c7.qCGxj(this.njNibPNp, view);
            }
        });
    }

    public final void egsKh() {
        V7Gka v7Gka = null;
        this.mPromoCode = null;
        this.mSelectedCoupon = null;
        this.isPromoApplied = false;
        x0 x0Var = this.viewModel;
        if (x0Var != null) {
            x0Var.n40GqHTQ();
        }
        V7Gka v7Gka2 = this.sfWalletLandingAdapter;
        if (v7Gka2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sfWalletLandingAdapter");
        } else {
            v7Gka = v7Gka2;
        }
        v7Gka.notifyModelChanged(this.addMoneyWidgetPosition);
    }

    @Override // com.paytmbank.walletnew.UHllT
    public boolean f() {
        return (getActivity() == null || requireActivity().isFinishing()) ? false : true;
    }

    public final void f4bPf() {
        androidx.lifecycle.AfGFIA afGFIAUahdTd;
        ArrayList arrayList = this.sfWalletItemList;
        IGmZk iGmZk = null;
        Object orNull = arrayList != null ? CollectionsKt.getOrNull(arrayList, this.addMoneyWidgetPosition) : null;
        if (orNull instanceof AddMoneyItem) {
            this.sfPulseImpressionLogItem.a(true);
            AddMoneyItem addMoneyItem = (AddMoneyItem) orNull;
            if (!addMoneyItem.getPrefilledDisableImpression()) {
                s6YWl(CollectionsKt.arrayListOf(this.enteredEditTextAmount, "", "", "", addMoneyItem.getPrefilledCtCampaignId(), addMoneyItem.getPrefilledBannerId(), addMoneyItem.getViewId()));
            }
            List<AmSuggestionAmount> suggestionAmountList = addMoneyItem.getSuggestionAmountList();
            if (suggestionAmountList != null) {
                for (AmSuggestionAmount amSuggestionAmount : suggestionAmountList) {
                    if (!amSuggestionAmount.getDisableImpression()) {
                        s6YWl(CollectionsKt.arrayListOf(amSuggestionAmount.getValue(), "", "", "", amSuggestionAmount.getCtCampaignId(), amSuggestionAmount.getBannerId(), addMoneyItem.getViewId()));
                    }
                }
            }
            x0 x0Var = this.viewModel;
            if (x0Var != null && (afGFIAUahdTd = x0Var.uahdTd()) != null) {
                iGmZk = (IGmZk) afGFIAUahdTd.getValue();
            }
            if (iGmZk != IGmZk.TO_WALLET || p497q7.Lx1jI.mdZSo(requireContext()) == null || addMoneyItem.getOfferName().length() <= 0 || addMoneyItem.getOfferDisableImpression()) {
                return;
            }
            s6YWl(CollectionsKt.arrayListOf(addMoneyItem.getOfferName(), "", "", "", addMoneyItem.getOfferCtCampaignId(), addMoneyItem.getOfferBannerId(), addMoneyItem.getViewId()));
        }
    }

    public final void fqMRXWn() {
        androidx.lifecycle.AfGFIA afGFIAIoVdxLDA;
        x0 x0Var = this.viewModel;
        if (x0Var == null || (afGFIAIoVdxLDA = x0Var.ioVdxLDA()) == null) {
            return;
        }
        afGFIAIoVdxLDA.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.NwDeEAw
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return c7.zHXKq7(this.njNibPNp, (A7mylo) obj);
            }
        }));
    }

    @Override // com.paytmbank.walletnew.UHllT
    public String g() {
        String str = this.maxDigitPaytmCash;
        if (str == null || str.length() == 0) {
            this.maxDigitPaytmCash = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM("max_digit_paytmcash");
        }
        return this.maxDigitPaytmCash;
    }

    public final void gN3IwJ(String limitMessage) {
        String name;
        try {
            if (f()) {
                AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
                builder.setTitle(getString(KOcix7AQ.add_money));
                builder.setMessage(limitMessage);
                builder.setPositiveButton(getString(KOcix7AQ.am_limit_reached_kyc_ok), new DialogInterface.OnClickListener() { // from class: com.paytmbank.walletnew.Vf0z6JgQ
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        c7.bnJzqfq(this.njNibPNp, dialogInterface, i10);
                    }
                });
                builder.setNegativeButton(getString(KOcix7AQ.am_limit_reached_kyc_cancel), new DialogInterface.OnClickListener() { // from class: com.paytmbank.walletnew.DGVjZrdA
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        c7.eeNMl(dialogInterface, i10);
                    }
                });
                builder.setCancelable(true);
                builder.show();
            }
        } catch (Exception e10) {
            String str = this.TAG;
            new HicDZW();
            Method enclosingMethod = HicDZW.class.getEnclosingMethod();
            if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
                name = "";
            }
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str, name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOCAL_ERROR", "WALLET_LANDING", null, 32, null), "KYCUpgradeErrorDialog catch block message: " + e10.getMessage(), "");
        }
    }

    @Override // com.paytmbank.walletnew.UHllT
    /* JADX INFO: renamed from: getAmount, reason: from getter */
    public String getMAmount() {
        return this.mAmount;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public SFDataObserver getDataObserver() {
        H8UuVVi h8UuVVi = new H8UuVVi();
        this.sfDataObserver = h8UuVVi;
        return h8UuVVi;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public RecyclerView getRecyclerView() {
        n3 n3Var = this.binder;
        if (n3Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
            n3Var = null;
        }
        RecyclerView sfWalletLandingRecyclerView = n3Var.f3584g;
        Intrinsics.checkNotNullExpressionValue(sfWalletLandingRecyclerView, "sfWalletLandingRecyclerView");
        return sfWalletLandingRecyclerView;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    /* JADX INFO: renamed from: getVerticalAdapter */
    public SFRVHybridAdapter getNewToMobileAdapter() {
        V7Gka v7Gka = new V7Gka(this.viewModel, this);
        this.sfWalletLandingAdapter = v7Gka;
        return v7Gka;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public CJRCommonNetworkCall.VerticalId getVerticalId() {
        CJRCommonNetworkCall.VerticalId verticalIdI8UtiT = p497q7.Lx1jI.i8UtiT("WALLET");
        Intrinsics.checkNotNull(verticalIdI8UtiT);
        return verticalIdI8UtiT;
    }

    public final void gqSXcI(kotlinx.coroutines.IDClkQ0 iDClkQ0) {
        Intrinsics.checkNotNullParameter(iDClkQ0, "<set-?>");
        this.job = iDClkQ0;
    }

    public final void gwhB7FAW() {
        String name;
        try {
            Rect rect = new Rect();
            n3 n3Var = this.binder;
            n3 n3Var2 = null;
            if (n3Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binder");
                n3Var = null;
            }
            n3Var.f3584g.getHitRect(rect);
            n3 n3Var3 = this.binder;
            if (n3Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binder");
                n3Var3 = null;
            }
            RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForLayoutPosition = n3Var3.f3584g.findViewHolderForLayoutPosition(this.addMoneyWidgetPosition);
            if (gMtmhHQFindViewHolderForLayoutPosition instanceof S42ndFj ? ((S42ndFj) gMtmhHQFindViewHolderForLayoutPosition).itemView.findViewById(IN53Wicu.amw_amount_input_et).getLocalVisibleRect(rect) : false) {
                return;
            }
            n3 n3Var4 = this.binder;
            if (n3Var4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binder");
                n3Var4 = null;
            }
            RecyclerView recyclerView = n3Var4.f3584g;
            n3 n3Var5 = this.binder;
            if (n3Var5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binder");
            } else {
                n3Var2 = n3Var5;
            }
            recyclerView.scrollTo(0, n3Var2.f3584g.getTop());
        } catch (Exception e10) {
            String str = this.TAG;
            new LNd998w();
            Method enclosingMethod = LNd998w.class.getEnclosingMethod();
            if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
                name = "";
            }
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str, name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOCAL_ERROR", "WALLET_LANDING", null, 32, null), "scrollToErrorIfNecessory catch block message: " + e10.getMessage(), "");
        }
    }

    @Override // com.paytmbank.walletnew.UHllT
    /* JADX INFO: renamed from: h, reason: from getter */
    public boolean getIsDefaultAmountChanged() {
        return this.isDefaultAmountChanged;
    }

    @Override // com.paytmbank.walletnew.UHllT
    public void h8vFiYqL(boolean state) {
        this.isWalletRemoved = state;
    }

    public final void hKDYFgjB(final PBCommonNetworkCall request) {
        String name;
        if (f()) {
            AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
            builder.setTitle(getResources().getString(KOcix7AQ.no_connection));
            Resources resources = getResources();
            int i10 = KOcix7AQ.no_internet;
            builder.setMessage(resources.getString(i10));
            if (request != null) {
                builder.setPositiveButton(getResources().getString(KOcix7AQ.network_retry_yes), new DialogInterface.OnClickListener() { // from class: com.paytmbank.walletnew.Y1UruIs
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        c7.jMuFaJ(this.njNibPNp, request, dialogInterface, i11);
                    }
                });
            } else {
                builder.setPositiveButton(getResources().getString(KOcix7AQ.f2581ok), new DialogInterface.OnClickListener() { // from class: com.paytmbank.walletnew.BP1wQ
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        c7.fXhhr6w(dialogInterface, i11);
                    }
                });
            }
            builder.show();
            String str = this.TAG;
            new JQAVH();
            Method enclosingMethod = JQAVH.class.getEnclosingMethod();
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str, (enclosingMethod == null || (name = enclosingMethod.getName()) == null) ? "" : name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOCAL_ERROR", "WALLET_LANDING", null, 32, null), "Show no internet dialog, msg: " + getResources().getString(i10), "");
        }
    }

    public final void hRM5qm3() {
        androidx.lifecycle.AfGFIA afGFIAUahdTd;
        x0 x0Var = this.viewModel;
        if (x0Var != null && !x0Var.wsnPLH()) {
            xDJjduz(false);
        }
        IGmZk iGmZk = null;
        if (!p497q7.Lx1jI.eGN7m5(requireContext())) {
            x0 x0Var2 = this.viewModel;
            if (x0Var2 != null) {
                x0Var2.ewis9(true);
            }
            hKDYFgjB(null);
            return;
        }
        x0 x0Var3 = this.viewModel;
        if (x0Var3 != null) {
            String strTGEOvI2 = tGEOvI2();
            x0 x0Var4 = this.viewModel;
            if (x0Var4 != null && (afGFIAUahdTd = x0Var4.uahdTd()) != null) {
                iGmZk = (IGmZk) afGFIAUahdTd.getValue();
            }
            x0Var3.mbqfW(strTGEOvI2, iGmZk);
        }
    }

    public final void hTBFqFPh(AQgXmd6m cardState) {
        FragmentActivity activity;
        if (cardState != null) {
            if (VVpVRy.eszJ2B0a[cardState.ordinal()] == 1 && (activity = getActivity()) != null && d.eszJ2B0a.rJCQt16(activity)) {
                iONTfh();
            }
            yhHcx(cardState);
        }
    }

    public final void hYBrF(GrTvJ4t loaderWrapper) {
        RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForLayoutPosition;
        V7Gka v7Gka = this.sfWalletLandingAdapter;
        n3 n3Var = null;
        if (v7Gka == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sfWalletLandingAdapter");
            v7Gka = null;
        }
        if (v7Gka.getItemCount() == 1) {
            n3 n3Var2 = this.binder;
            if (n3Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binder");
            } else {
                n3Var = n3Var2;
            }
            gMtmhHQFindViewHolderForLayoutPosition = n3Var.f3584g.findViewHolderForLayoutPosition(0);
        } else {
            n3 n3Var3 = this.binder;
            if (n3Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binder");
            } else {
                n3Var = n3Var3;
            }
            gMtmhHQFindViewHolderForLayoutPosition = n3Var.f3584g.findViewHolderForLayoutPosition(this.addMoneyWidgetPosition);
        }
        if (gMtmhHQFindViewHolderForLayoutPosition instanceof S42ndFj) {
            ((S42ndFj) gMtmhHQFindViewHolderForLayoutPosition).z3luKc(loaderWrapper);
        }
    }

    @Override // com.paytmbank.walletnew.UHllT
    public void handlePromoClick(String addedAmount) {
        Intrinsics.checkNotNullParameter(addedAmount, "addedAmount");
        if (!this.isOrOfferEnabled) {
            UHllT.MY3jR.eszJ2B0a(this, "custom_event", GAConstants.APPLY_PROMO_CODE_CLICKED, CollectionsKt.arrayListOf("old_promo_flow"), null, 8, null);
            u4hrVG5i(addedAmount);
            return;
        }
        try {
            FragmentActivity activity = getActivity();
            String strGOqrBax = p497q7.Lx1jI.gOqrBax(tGEOvI2());
            Intrinsics.checkNotNullExpressionValue(strGOqrBax, "getCleanString(...)");
            KPH7ZX6 kph7zx6 = new KPH7ZX6(activity, strGOqrBax);
            AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
            String str = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.PROMOCODE_SEARCH_PRODUCT_V2, "") + companion.getAddMoneyListener().getStringfromGTM("PaytmCashProductId_v2", "19999") + companion.getAddMoneyListener().getStringfromGTM("PaytmCashProductId_v2", "/offers?orderBy=created_at&cross_sell=1&sortType=2");
            UHllT.MY3jR.eszJ2B0a(this, "custom_event", GAConstants.APPLY_PROMO_CODE_CLICKED, CollectionsKt.arrayListOf("new_promo_flow"), null, 8, null);
            kizXFy();
            IAddMoneyListener addMoneyListener = companion.getAddMoneyListener();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            String strGOqrBax2 = p497q7.Lx1jI.gOqrBax(tGEOvI2());
            Intrinsics.checkNotNullExpressionValue(strGOqrBax2, "getCleanString(...)");
            addMoneyListener.initApplyPromoFlow(contextRequireContext, Double.parseDouble(strGOqrBax2), str, kph7zx6);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void hideLoader() {
        n3 n3Var = this.binder;
        if (n3Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
            n3Var = null;
        }
        n3Var.f3585h.setDisplayedChild(0);
        mfomz4e(false);
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void hideNoNetwork() {
        n3 n3Var = this.binder;
        if (n3Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
            n3Var = null;
        }
        n3Var.f3585h.setDisplayedChild(0);
        mfomz4e(false);
    }

    @Override // com.paytmbank.walletnew.UHllT
    public boolean i() {
        if (getActivity() == null || !(requireActivity() instanceof AddMoneyNewActivity)) {
            return false;
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.paytmbank.walletnew.walletlanding.view.AddMoneyNewActivity");
        return ((AddMoneyNewActivity) fragmentActivityRequireActivity).getIsDynamicBannerFeatureEnabled();
    }

    public final void iONTfh() {
        new TBnnG9V().show(getChildFragmentManager(), TBnnG9V.class.getName());
        FragmentActivity activity = getActivity();
        if (activity != null) {
            d.eszJ2B0a.oyaOvpOs(activity);
            MkXy0K3.eszJ2B0a(activity, "paytm_wallet_card_intro");
        }
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isCacheEnabled() {
        String strANB31q = p497q7.Lx1jI.aNB31q(requireContext());
        IAddMoneyListener addMoneyListener = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener();
        Intrinsics.checkNotNull(strANB31q);
        String stringfromGTM = addMoneyListener.getStringfromGTM(AddMoneyGTMConstants.AM_SF_WALLET_LANDING_IS_CACHE_ENABLED_VERSION, strANB31q);
        return stringfromGTM.length() > 0 && CJRWalletUtility.INSTANCE.isFeatureCompatibleWithMinVersion(stringfromGTM, strANB31q);
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isHeaderSFSupported() {
        return true;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isLoaderVisible() {
        return false;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isSmartLoaderEnabled() {
        String strANB31q = p497q7.Lx1jI.aNB31q(requireContext());
        IAddMoneyListener addMoneyListener = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener();
        Intrinsics.checkNotNull(strANB31q);
        String stringfromGTM = addMoneyListener.getStringfromGTM(AddMoneyGTMConstants.AM_SF_WALLET_LANDING_IS_SMART_LOADER_ENABLED_VERSION, strANB31q);
        return stringfromGTM.length() > 0 && CJRWalletUtility.INSTANCE.isFeatureCompatibleWithMinVersion(stringfromGTM, strANB31q);
    }

    public final void ixFdeR(String subscriptionAmount) {
        androidx.lifecycle.AfGFIA afGFIAZ4RQA;
        x0 x0Var;
        androidx.lifecycle.AfGFIA afGFIAZ4RQA2;
        androidx.lifecycle.ZKBAd zKBAdAaT6EaG;
        x0 x0Var2 = this.viewModel;
        boolean zAreEqual = false;
        if ((x0Var2 == null || (zKBAdAaT6EaG = x0Var2.aaT6EaG()) == null) ? false : Intrinsics.areEqual(zKBAdAaT6EaG.getValue(), Boolean.TRUE)) {
            x0 x0Var3 = this.viewModel;
            if (x0Var3 != null && (afGFIAZ4RQA2 = x0Var3.z4RQA()) != null) {
                zAreEqual = Intrinsics.areEqual(afGFIAZ4RQA2.getValue(), Boolean.TRUE);
            }
            if (zAreEqual) {
                if (subscriptionAmount != null && (x0Var = this.viewModel) != null) {
                    x0Var.aJzbOa5L(subscriptionAmount, tGEOvI2());
                }
                x0 x0Var4 = this.viewModel;
                if (x0Var4 == null || (afGFIAZ4RQA = x0Var4.z4RQA()) == null) {
                    return;
                }
                afGFIAZ4RQA.postValue(Boolean.FALSE);
                return;
            }
        }
        hRM5qm3();
    }

    @Override // com.paytmbank.walletnew.UHllT
    /* JADX INFO: renamed from: j, reason: from getter */
    public J7jXoCx getSfPulseImpressionLogItem() {
        return this.sfPulseImpressionLogItem;
    }

    public final void jwHWK(String errorMessage) {
        hYBrF(new GrTvJ4t("", false));
    }

    @Override // com.paytmbank.walletnew.UHllT
    /* JADX INFO: renamed from: k, reason: from getter */
    public boolean getIsDynamicBannerVisible() {
        return this.isDynamicBannerVisible;
    }

    public final void k1LND7E1() {
        if (p497q7.Lx1jI.eGN7m5(requireContext())) {
            x0 x0Var = this.viewModel;
            if (x0Var != null) {
                x0Var.bJqVw();
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        AMWalletCard aMWalletCard = new AMWalletCard(null, null, null, null, 15, null);
        AMWalletCardDetails aMWalletCardDetails = new AMWalletCardDetails(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
        aMWalletCardDetails.b(AQgXmd6m.FAILED.toString());
        aMWalletCard.a(aMWalletCardDetails);
        arrayList.add(aMWalletCard);
        ArrayList arrayList2 = this.sfWalletItemList;
        V7Gka v7Gka = null;
        Object orNull = arrayList2 != null ? CollectionsKt.getOrNull(arrayList2, this.transitCardWidgetPosition) : null;
        if (orNull instanceof WalletTransitCardItem) {
            WalletTransitCardItem walletTransitCardItem = (WalletTransitCardItem) orNull;
            walletTransitCardItem.a(false);
            walletTransitCardItem.a(arrayList);
            this.sfWalletItemList.set(this.transitCardWidgetPosition, orNull);
            V7Gka v7Gka2 = this.sfWalletLandingAdapter;
            if (v7Gka2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sfWalletLandingAdapter");
            } else {
                v7Gka = v7Gka2;
            }
            v7Gka.notifyModelChanged(this.transitCardWidgetPosition);
        }
    }

    public final void k3ZBqHt3() {
        androidx.lifecycle.ZKBAd zKBAdMO2eijT;
        x0 x0Var = this.viewModel;
        if (x0Var == null || (zKBAdMO2eijT = x0Var.mO2eijT()) == null) {
            return;
        }
        zKBAdMO2eijT.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.KFNgqf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return c7.iQdQxA(this.njNibPNp, (SwmaT) obj);
            }
        }));
    }

    public final void k5jtefQd() {
        androidx.lifecycle.AfGFIA afGFIAVtWRdB6;
        x0 x0Var = this.viewModel;
        if (x0Var == null || (afGFIAVtWRdB6 = x0Var.vtWRdB6()) == null) {
            return;
        }
        afGFIAVtWRdB6.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.QOSZnybR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return c7.rqdlQdup(this.njNibPNp, (Boolean) obj);
            }
        }));
    }

    public final void kizXFy() {
        p497q7.Lx1jI.mO2eijT(requireActivity());
    }

    @Override // com.paytmbank.walletnew.UHllT
    public void ksKCnVS(List subWalletTypeList, AMSubWallet amSubWallet) {
        String name;
        Intrinsics.checkNotNullParameter(subWalletTypeList, "subWalletTypeList");
        Intrinsics.checkNotNullParameter(amSubWallet, "amSubWallet");
        if (this.walletInactiveBannerVisible) {
            return;
        }
        if (subWalletTypeList.contains(Integer.valueOf(amSubWallet.getSubWalletType()))) {
            Ac.HicDZW.eLbhX59K("handleNewSubWalletDeepLink subWalletType: " + amSubWallet.getSubWalletType() + " & id: " + amSubWallet.getId() + " & issuerId: " + amSubWallet.getIssuerId());
            ag50RLn1(amSubWallet);
            return;
        }
        Ac.HicDZW.eLbhX59K("handleLegacySubWalletDeepLink subWalletType: " + amSubWallet.getSubWalletType() + " & id: " + amSubWallet.getId() + " & issuerId: " + amSubWallet.getIssuerId());
        int subWalletType = amSubWallet.getSubWalletType();
        PassbookType passbookType = PassbookType.PAYTM_WALLET;
        if (subWalletType == passbookType.getValue()) {
            if (getActivity() == null || !isAdded()) {
                return;
            }
            UHllT.MY3jR.eszJ2B0a(this, "custom_event", GAConstants.PAYTM_BALANCE_ITEM_CLICKED, CollectionsKt.arrayListOf(passbookType.getWalletName()), null, 8, null);
            IAddMoneyListener addMoneyListener = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            addMoneyListener.checkDeepLinking(fragmentActivityRequireActivity, AddMoneyDeepLinkConstant.DL_OPEN_PB_WALLET);
            return;
        }
        PassbookType passbookType2 = PassbookType.FOOD_WALLET;
        if (subWalletType == passbookType2.getValue()) {
            if (getActivity() == null || !isAdded()) {
                return;
            }
            UHllT.MY3jR.eszJ2B0a(this, "custom_event", GAConstants.PAYTM_BALANCE_ITEM_CLICKED, CollectionsKt.arrayListOf(passbookType2.getWalletName()), null, 8, null);
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            yuVF0a(fragmentActivityRequireActivity2, Integer.valueOf(amSubWallet.getSubWalletType()), Integer.valueOf(amSubWallet.getId()), amSubWallet.getIssuerId());
            return;
        }
        PassbookType passbookType3 = PassbookType.FUEL_WALLET;
        if (subWalletType == passbookType3.getValue()) {
            if (getActivity() == null || !isAdded()) {
                return;
            }
            UHllT.MY3jR.eszJ2B0a(this, "custom_event", GAConstants.PAYTM_BALANCE_ITEM_CLICKED, CollectionsKt.arrayListOf(passbookType3.getWalletName()), null, 8, null);
            FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
            aIDER(fragmentActivityRequireActivity3, Integer.valueOf(amSubWallet.getSubWalletType()), amSubWallet);
            return;
        }
        PassbookType passbookType4 = PassbookType.ALLOWALANCE_WALLET;
        if (subWalletType == passbookType4.getValue()) {
            if (getActivity() == null || !isAdded()) {
                return;
            }
            UHllT.MY3jR.eszJ2B0a(this, "custom_event", GAConstants.PAYTM_BALANCE_ITEM_CLICKED, CollectionsKt.arrayListOf(passbookType4.getWalletName()), null, 8, null);
            FragmentActivity fragmentActivityRequireActivity4 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity4, "requireActivity(...)");
            yuVF0a(fragmentActivityRequireActivity4, Integer.valueOf(amSubWallet.getSubWalletType()), Integer.valueOf(amSubWallet.getId()), amSubWallet.getIssuerId());
            return;
        }
        PassbookType passbookType5 = PassbookType.GIFT_VOUCHER;
        if (subWalletType == passbookType5.getValue()) {
            if (getActivity() == null || !isAdded()) {
                return;
            }
            UHllT.MY3jR.eszJ2B0a(this, "custom_event", GAConstants.PAYTM_BALANCE_ITEM_CLICKED, CollectionsKt.arrayListOf(passbookType5.getWalletName()), null, 8, null);
            FragmentActivity fragmentActivityRequireActivity5 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity5, "requireActivity(...)");
            yuVF0a(fragmentActivityRequireActivity5, Integer.valueOf(amSubWallet.getSubWalletType()), Integer.valueOf(amSubWallet.getId()), amSubWallet.getIssuerId());
            return;
        }
        PassbookType passbookType6 = PassbookType.COMMUNICATION_WALLET;
        if (subWalletType == passbookType6.getValue()) {
            if (getActivity() == null || !isAdded()) {
                return;
            }
            UHllT.MY3jR.eszJ2B0a(this, "custom_event", GAConstants.PAYTM_BALANCE_ITEM_CLICKED, CollectionsKt.arrayListOf(passbookType6.getWalletName()), null, 8, null);
            FragmentActivity fragmentActivityRequireActivity6 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity6, "requireActivity(...)");
            aIDER(fragmentActivityRequireActivity6, Integer.valueOf(amSubWallet.getSubWalletType()), amSubWallet);
            return;
        }
        PassbookType passbookType7 = PassbookType.GIFT_CARDS;
        if (subWalletType == passbookType7.getValue()) {
            if (getActivity() == null || !isAdded()) {
                return;
            }
            UHllT.MY3jR.eszJ2B0a(this, "custom_event", GAConstants.PAYTM_BALANCE_ITEM_CLICKED, CollectionsKt.arrayListOf(passbookType7.getWalletName()), null, 8, null);
            FragmentActivity fragmentActivityRequireActivity7 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity7, "requireActivity(...)");
            aIDER(fragmentActivityRequireActivity7, Integer.valueOf(amSubWallet.getSubWalletType()), amSubWallet);
            return;
        }
        PassbookType passbookType8 = PassbookType.TRANSIT;
        if (subWalletType == passbookType8.getValue()) {
            if (getActivity() == null || !isAdded()) {
                return;
            }
            UHllT.MY3jR.eszJ2B0a(this, "custom_event", GAConstants.PAYTM_BALANCE_ITEM_CLICKED, CollectionsKt.arrayListOf(passbookType8.getWalletName()), null, 8, null);
            AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
            IAddMoneyListener addMoneyListener2 = companion.getAddMoneyListener();
            FragmentActivity fragmentActivityRequireActivity8 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity8, "requireActivity(...)");
            addMoneyListener2.checkDeepLinking(fragmentActivityRequireActivity8, companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.ADDMONEY_TRANSIT_WALLET_DEEPLINK_KEY, "paytmmp://mini-app?aId=2ec00a6a370f45519bcfdc14539f4b10&data=eyJwYXJhbXMiOiIiLCJwYXRoIjoiL21hbmFnZS10YXAtY2FyZCIsInNwYXJhbXMiOnsicHVsbFJlZnJlc2giOmZhbHNlLCJjYW5QdWxsRG93biI6ZmFsc2UsInNob3dUaXRsZUJhciI6ZmFsc2UsInJlbmRlcldpdGhpblNhZmVBcmVhIjp0cnVlfX0="));
            return;
        }
        if (getActivity() == null || !isAdded()) {
            return;
        }
        String displayName = amSubWallet.getDisplayName();
        Intrinsics.checkNotNull(displayName);
        String lowerCase = displayName.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        UHllT.MY3jR.eszJ2B0a(this, "custom_event", GAConstants.PAYTM_BALANCE_ITEM_CLICKED, CollectionsKt.arrayListOf(StringsKt.replace$default(lowerCase, " ", "_", false, 4, (Object) null)), null, 8, null);
        try {
            HashMap map = new HashMap();
            map.put(HawkEyeUtils.FILE_NAME, this.TAG);
            new AAnYcst();
            Method enclosingMethod = AAnYcst.class.getEnclosingMethod();
            if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
                name = "";
            }
            map.put(HawkEyeUtils.FUNCTION_NAME, name);
            map.put(HawkEyeUtils.LINE_NUMBER, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()));
            map.put("origin", "LOG_DATA");
            map.put("flowType", "WALLET_LANDING");
            String string = getString(KOcix7AQ.am_hawkeye_legacy_sub_wallet_msg, String.valueOf(amSubWallet.getSubWalletType()), String.valueOf(amSubWallet.getId()), amSubWallet.getIssuerId());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.FLOW_NAME_HANDLE_LEGACY_SUB_WALLET, (HashMap<String, String>) map, string, AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_GENERIC_SUB_WALLET_DEEPLINK, "paytmmp://cash_wallet?featuretype=cash_ledger&tab=subwallet"));
        } catch (Exception e10) {
            e10.getMessage();
        }
        FragmentActivity fragmentActivityRequireActivity9 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity9, "requireActivity(...)");
        yuVF0a(fragmentActivityRequireActivity9, Integer.valueOf(amSubWallet.getSubWalletType()), Integer.valueOf(amSubWallet.getId()), amSubWallet.getIssuerId());
    }

    @Override // com.paytmbank.walletnew.UHllT
    /* JADX INFO: renamed from: l, reason: from getter */
    public boolean getIsNumberCheckEnabled() {
        return this.isNumberCheckEnabled;
    }

    public final AddMoneyItem l67YuttP(View view) {
        Object orDefault;
        Object orDefault2;
        String name;
        Object orDefault3;
        Long id2 = view.getId();
        AddMoneyItem addMoneyItem = new AddMoneyItem(id2 != null ? id2.longValue() : 0L, null, null, null, null, null, false, null, null, null, null, null, null, null, null, false, false, null, false, 524286, null);
        String title = view.getTitle();
        if (title == null) {
            title = "";
        }
        addMoneyItem.k(title);
        Object id3 = view.getId();
        if (id3 == null) {
            id3 = "";
        }
        addMoneyItem.l(id3.toString());
        ArrayList arrayList = new ArrayList();
        List<Item> mItems = view.mItems;
        Intrinsics.checkNotNullExpressionValue(mItems, "mItems");
        for (Item item : mItems) {
            if (item != null) {
                String itemType = item.getItemType();
                if (itemType == null || !StringsKt.equals(itemType, "prefilled_value", true)) {
                    String itemType2 = item.getItemType();
                    if (itemType2 == null || !StringsKt.startsWith(itemType2, "addition_pills", true)) {
                        String itemType3 = item.getItemType();
                        if (itemType3 != null && StringsKt.equals(itemType3, "Add_Money_Banner", true)) {
                            String str = item.getmId();
                            if (str == null) {
                                str = "";
                            }
                            addMoneyItem.d(str);
                            String ctCampaignId = item.getCtCampaignId();
                            if (ctCampaignId == null) {
                                ctCampaignId = "";
                            }
                            addMoneyItem.b(ctCampaignId);
                            String str2 = item.getmName();
                            if (str2 == null) {
                                str2 = "";
                            }
                            addMoneyItem.f(str2);
                            String str3 = item.getmImageUrl();
                            if (str3 == null) {
                                str3 = "";
                            }
                            addMoneyItem.e(str3);
                            String url = item.getUrl();
                            if (url == null) {
                                url = "";
                            }
                            addMoneyItem.c(url);
                            String bannerId = item.getBannerId();
                            if (bannerId == null) {
                                bannerId = "";
                            }
                            addMoneyItem.a(bannerId);
                            Latkr latkr = Latkr.eszJ2B0a;
                            SFJsonObject customProperties = item.getCustomProperties();
                            if (customProperties == null || (orDefault = customProperties.getOrDefault((Object) "disable_impression", (Object) Boolean.FALSE)) == null) {
                                orDefault = Boolean.FALSE;
                            }
                            addMoneyItem.b(latkr.eLbhX59K(orDefault));
                        }
                    } else {
                        String str4 = item.getmName();
                        String str5 = str4 == null ? "" : str4;
                        SFJsonObject customProperties2 = item.getCustomProperties();
                        String strValueOf = String.valueOf(customProperties2 != null ? customProperties2.getOrDefault((Object) "UIText", (Object) "") : null);
                        Latkr latkr2 = Latkr.eszJ2B0a;
                        SFJsonObject customProperties3 = item.getCustomProperties();
                        if (customProperties3 == null || (orDefault2 = customProperties3.getOrDefault((Object) "disable_impression", (Object) Boolean.FALSE)) == null) {
                            orDefault2 = Boolean.FALSE;
                        }
                        boolean zELbhX59K = latkr2.eLbhX59K(orDefault2);
                        if (str5.length() > 0 && strValueOf.length() > 0) {
                            String str6 = item.getmId();
                            String str7 = str6 == null ? "" : str6;
                            String ctCampaignId2 = item.getCtCampaignId();
                            String str8 = ctCampaignId2 == null ? "" : ctCampaignId2;
                            String bannerId2 = item.getBannerId();
                            arrayList.add(new AmSuggestionAmount(str7, str8, str5, strValueOf, bannerId2 == null ? "" : bannerId2, zELbhX59K));
                        }
                    }
                } else {
                    String str9 = item.getmName();
                    if (str9 == null) {
                        str9 = "";
                    }
                    addMoneyItem.g(str9);
                    String str10 = item.getmId();
                    if (str10 == null) {
                        str10 = "";
                    }
                    addMoneyItem.j(str10);
                    String ctCampaignId3 = item.getCtCampaignId();
                    if (ctCampaignId3 == null) {
                        ctCampaignId3 = "";
                    }
                    addMoneyItem.i(ctCampaignId3);
                    if (this.mAmount.length() == 0) {
                        try {
                            String str11 = item.getmName();
                            double d10 = str11 != null ? Double.parseDouble(str11) : 0.0d;
                            if (d10 > 0.0d && TextUtils.isEmpty(this.enteredEditTextAmount)) {
                                String strMam7B = p497q7.Lx1jI.mam7B(Double.valueOf(d10));
                                if (strMam7B == null) {
                                    strMam7B = "";
                                }
                                this.mAmount = strMam7B;
                                this.enteredEditTextAmount = strMam7B;
                                this.initialAmount = strMam7B;
                            }
                        } catch (Exception e10) {
                            String str12 = this.TAG;
                            new AliKj1I();
                            Method enclosingMethod = AliKj1I.class.getEnclosingMethod();
                            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str12, (enclosingMethod == null || (name = enclosingMethod.getName()) == null) ? "" : name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOCAL_ERROR", "WALLET_LANDING", null, 32, null), "getWalletAddMoneyItem catch block message: " + e10.getMessage(), "");
                        }
                    }
                    if (this.mAmount.length() == 0 && TextUtils.isEmpty(this.enteredEditTextAmount)) {
                        String str13 = this.amountFromAppManger;
                        this.mAmount = str13;
                        this.enteredEditTextAmount = str13;
                        this.initialAmount = str13;
                    }
                    String bannerId3 = item.getBannerId();
                    if (bannerId3 == null) {
                        bannerId3 = "";
                    }
                    addMoneyItem.h(bannerId3);
                    Latkr latkr3 = Latkr.eszJ2B0a;
                    SFJsonObject customProperties4 = item.getCustomProperties();
                    if (customProperties4 == null || (orDefault3 = customProperties4.getOrDefault((Object) "disable_impression", (Object) Boolean.FALSE)) == null) {
                        orDefault3 = Boolean.FALSE;
                    }
                    addMoneyItem.c(latkr3.eLbhX59K(orDefault3));
                }
            }
        }
        if (arrayList.size() > 1) {
            CollectionsKt.sortWith(arrayList, new PGzD6265());
        }
        addMoneyItem.a(arrayList);
        return addMoneyItem;
    }

    public final void l9JoL(WalletInteropItem walletInteropItem) {
        this.walletInteropItem = walletInteropItem;
    }

    public final void lF33E() {
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.amGlobalLayoutListener;
        if (onGlobalLayoutListener != null) {
            n3 n3Var = this.binder;
            if (n3Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binder");
                n3Var = null;
            }
            n3Var.f3584g.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    public final void loOdI(boolean isGvRecomended) {
        n3 n3Var = this.binder;
        if (n3Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
            n3Var = null;
        }
        RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForLayoutPosition = n3Var.f3584g.findViewHolderForLayoutPosition(this.addMoneyWidgetPosition);
        if (gMtmhHQFindViewHolderForLayoutPosition instanceof S42ndFj) {
            ((S42ndFj) gMtmhHQFindViewHolderForLayoutPosition).d3penA(isGvRecomended);
        }
    }

    @Override // com.paytmbank.walletnew.UHllT
    /* JADX INFO: renamed from: m, reason: from getter */
    public boolean getSubWalletVisibilityStatus() {
        return this.subWalletVisibilityStatus;
    }

    public final void mEK9Xv() {
        if (this.takeToPgPageItem.d()) {
            this.takeToPgPageItem.b(false);
            yCg4C59z(this, new GrTvJ4t("", false), 0L, 2, null);
        }
    }

    public final void mEx3H() {
        if (getActivity() == null || !(getActivity() instanceof AddMoneyNewActivity)) {
            return;
        }
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.paytmbank.walletnew.walletlanding.view.AddMoneyNewActivity");
        AddMoneyNewActivity addMoneyNewActivity = (AddMoneyNewActivity) activity;
        if (addMoneyNewActivity.getIsSFLoadingTraceEnabled()) {
            addMoneyNewActivity.stopSwipeTrace();
            if (this.needToTracePaytmBalance) {
                addMoneyNewActivity.stopSwipeTraceForPaytmBalance();
            } else {
                this.needToTracePaytmBalance = true;
            }
        }
    }

    public final boolean mWpOmnr5() {
        String name;
        String str = this.kycState;
        if (str == null || str.length() == 0) {
            String str2 = this.TAG;
            new JmXmcSi();
            Method enclosingMethod = JmXmcSi.class.getEnclosingMethod();
            String str3 = (enclosingMethod == null || (name = enclosingMethod.getName()) == null) ? "" : name;
            StackTraceElement stackTraceElement = new Throwable().getStackTrace()[0];
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str2, str3, String.valueOf(stackTraceElement != null ? Integer.valueOf(stackTraceElement.getLineNumber()) : null), "LOG_DATA", "WALLET_LANDING", null, 32, null), "Can't show AAM Bottom Sheet. Cause kycState is null or empty: " + this.kycState, "");
        } else {
            String stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_AAM_BOTTOM_SHEET_ALLOWED_RBI_KYC_STATES, AddMoneyConstants.AM_AAM_BOTTOM_SHEET_ALLOWED_RBI_KYC_STATES);
            if (!TextUtils.isEmpty(stringfromGTM) && CollectionsKt.contains(new Regex("\\s*,\\s*").split(stringfromGTM, 0), this.kycState)) {
                return true;
            }
        }
        return false;
    }

    public final void mfomz4e(boolean isShow) {
        n3 n3Var = this.binder;
        if (n3Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
            n3Var = null;
        }
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) n3Var.f3585h.findViewById(IN53Wicu.shimmerWalletLanding);
        if (isShow) {
            shimmerFrameLayout.qLLw0g();
        } else {
            shimmerFrameLayout.q1ORKN();
        }
    }

    @Override // com.paytmbank.walletnew.UHllT
    /* JADX INFO: renamed from: n, reason: from getter */
    public boolean getIsLowBalanceTagEnabled() {
        return this.isLowBalanceTagEnabled;
    }

    @Override // com.paytmbank.walletnew.UHllT
    public void n40GqHTQ(AmCta amCta) {
        Intrinsics.checkNotNullParameter(amCta, "amCta");
        String deeplink = amCta.getDeeplink();
        if (deeplink != null) {
            e(deeplink);
            String title = amCta.getTitle();
            if (title == null) {
                title = "";
            }
            UHllT.MY3jR.eszJ2B0a(this, "custom_event", GAConstants.TOP_MENU_ITEM_CLICKED, CollectionsKt.arrayListOf(title, "", "", "", amCta.getCtCampaignId(), amCta.getBannerId(), amCta.getId()), null, 8, null);
        }
    }

    @Override // com.paytmbank.walletnew.UHllT
    public void nCkWf(final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        String giftVoucherTitleNew = companion.getAddMoneyListener().getGiftVoucherTitleNew();
        if (giftVoucherTitleNew == null) {
            giftVoucherTitleNew = "";
        }
        android.view.View viewInflate = activity.getLayoutInflater().inflate(UpCEL.uam_gv_layout_know_more, (ViewGroup) null);
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(activity);
        bottomSheetDialog.setContentView(viewInflate);
        Object parent = viewInflate != null ? viewInflate.getParent() : null;
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((android.view.View) parent);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        bottomSheetBehaviorFrom.setPeekHeight(displayMetrics.heightPixels);
        bottomSheetDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.paytmbank.walletnew.BD4iT
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                c7.r3XKhbvb(bottomSheetBehaviorFrom, dialogInterface);
            }
        });
        bottomSheetBehaviorFrom.setState(3);
        if (!activity.isFinishing()) {
            bottomSheetDialog.show();
        }
        ((TextView) viewInflate.findViewById(IN53Wicu.tv_title)).setText(giftVoucherTitleNew);
        ((ImageView) viewInflate.findViewById(IN53Wicu.iv_close)).setOnClickListener(new android.view.View.OnClickListener() { // from class: com.paytmbank.walletnew.Uacm7jy7
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                c7.kNsovV(activity, this, bottomSheetDialog, view);
            }
        });
        ((TextView) viewInflate.findViewById(IN53Wicu.tv_info_2)).setText(activity.getString(KOcix7AQ.uam_gv_info_2, giftVoucherTitleNew));
        String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_GV_POP_UP_KNOW_MORE);
        if (!TextUtils.isEmpty(stringfromGTM)) {
            ((ImageView) viewInflate.findViewById(IN53Wicu.iv_success_3)).setVisibility(0);
            TextView textView = (TextView) viewInflate.findViewById(IN53Wicu.tv_info_3);
            textView.setText(stringfromGTM);
            textView.setVisibility(0);
        }
        ((TextView) viewInflate.findViewById(IN53Wicu.tv_hint)).setText(activity.getString(KOcix7AQ.uam_gv_hint, giftVoucherTitleNew));
        ImageView imageView = (ImageView) viewInflate.findViewById(IN53Wicu.iv_know_more);
        if (imageView != null) {
            String stringfromGTM2 = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.WALLET_GV_KNOW_MORE_LOGO_URL_1, AddMoneyConstants.WALLET_GV_KNOW_MORE_LOGO_URL);
            if (!TextUtils.isEmpty(stringfromGTM2)) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context = imageView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), stringfromGTM2, null, 2, null), imageView, null, 2, null);
            }
        }
        ((TextView) viewInflate.findViewById(IN53Wicu.tv_terms_and_condition)).setOnClickListener(new android.view.View.OnClickListener() { // from class: com.paytmbank.walletnew.ZX92kUl
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                c7.gPR8wSDL(activity, bottomSheetDialog, view);
            }
        });
    }

    public final void nZA6mbkU() {
        androidx.lifecycle.ZKBAd zKBAdQuq9gmL;
        x0 x0Var = this.viewModel;
        if (x0Var == null || (zKBAdQuq9gmL = x0Var.quq9gmL()) == null) {
            return;
        }
        zKBAdQuq9gmL.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.Ob1LI9Ui
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return c7.i73tA(this.njNibPNp, (String) obj);
            }
        }));
    }

    public final void ncaY0ovd() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.sfWalletItemList;
        if (arrayList2 != null) {
            arrayList2.size();
        }
        if (this.sfWalletLandingAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sfWalletLandingAdapter");
        }
        x0 x0Var = this.viewModel;
        V7Gka v7Gka = null;
        Boolean boolValueOf = x0Var != null ? Boolean.valueOf(x0Var.pVONR3()) : null;
        Intrinsics.checkNotNull(boolValueOf);
        if (!boolValueOf.booleanValue()) {
            if (TextUtils.isEmpty(this.vpaDetail) || (arrayList = this.sfWalletItemList) == null || arrayList.size() <= 1 || this.isKPOpen) {
                return;
            }
            V7Gka v7Gka2 = this.sfWalletLandingAdapter;
            if (v7Gka2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sfWalletLandingAdapter");
            } else {
                v7Gka = v7Gka2;
            }
            v7Gka.notifyModelChanged(this.paytmBalanceWidgetPosition);
            return;
        }
        if (!TextUtils.isEmpty(this.vpaDetail)) {
            ArrayList arrayList3 = this.sfWalletItemList;
            if (arrayList3 == null || arrayList3.size() <= 1) {
                return;
            }
            int i10 = this.paytmBalanceWidgetPosition;
            if (i10 >= 0) {
                ArrayList arrayList4 = this.sfWalletItemList;
                Integer numValueOf = arrayList4 != null ? Integer.valueOf(arrayList4.size()) : null;
                Intrinsics.checkNotNull(numValueOf);
                if (i10 < numValueOf.intValue()) {
                    Object orNull = CollectionsKt.getOrNull(this.sfWalletItemList, this.paytmBalanceWidgetPosition);
                    if (orNull instanceof AmPaytmBalance) {
                        n3 n3Var = this.binder;
                        if (n3Var == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binder");
                            n3Var = null;
                        }
                        RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForLayoutPosition = n3Var.f3584g.findViewHolderForLayoutPosition(this.paytmBalanceWidgetPosition);
                        if (gMtmhHQFindViewHolderForLayoutPosition instanceof Xuk0Xw) {
                            ((Xuk0Xw) gMtmhHQFindViewHolderForLayoutPosition).d3penA(((AmPaytmBalance) orNull).getBottomViewItemList());
                        }
                    }
                }
            }
            WalletInteropItem walletInteropItem = this.walletInteropItem;
            if (walletInteropItem != null) {
                ArrayList arrayList5 = this.sfWalletItemList;
                Intrinsics.checkNotNull(walletInteropItem);
                if (arrayList5.contains(walletInteropItem)) {
                    if (!this.isKPOpen) {
                        ArrayList arrayList6 = this.sfWalletItemList;
                        if (arrayList6 != null) {
                            WalletInteropItem walletInteropItem2 = this.walletInteropItem;
                            Intrinsics.checkNotNull(walletInteropItem2);
                            arrayList6.remove(walletInteropItem2);
                        }
                        V7Gka v7Gka3 = this.sfWalletLandingAdapter;
                        if (v7Gka3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("sfWalletLandingAdapter");
                        } else {
                            v7Gka = v7Gka3;
                        }
                        v7Gka.submitList(this.sfWalletItemList);
                    }
                    wPmIc();
                    return;
                }
                return;
            }
            return;
        }
        ArrayList arrayList7 = this.sfWalletItemList;
        if (arrayList7 == null || arrayList7.size() <= 1) {
            return;
        }
        int i11 = this.paytmBalanceWidgetPosition;
        if (i11 >= 0) {
            ArrayList arrayList8 = this.sfWalletItemList;
            Integer numValueOf2 = arrayList8 != null ? Integer.valueOf(arrayList8.size()) : null;
            Intrinsics.checkNotNull(numValueOf2);
            if (i11 < numValueOf2.intValue()) {
                Object orNull2 = CollectionsKt.getOrNull(this.sfWalletItemList, this.paytmBalanceWidgetPosition);
                if (orNull2 instanceof AmPaytmBalance) {
                    n3 n3Var2 = this.binder;
                    if (n3Var2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binder");
                        n3Var2 = null;
                    }
                    RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForLayoutPosition2 = n3Var2.f3584g.findViewHolderForLayoutPosition(this.paytmBalanceWidgetPosition);
                    if (gMtmhHQFindViewHolderForLayoutPosition2 instanceof Xuk0Xw) {
                        ((Xuk0Xw) gMtmhHQFindViewHolderForLayoutPosition2).d3penA(((AmPaytmBalance) orNull2).getBottomViewItemList());
                    }
                }
            }
        }
        WalletInteropItem walletInteropItem3 = this.walletInteropItem;
        if (walletInteropItem3 != null) {
            ArrayList arrayList9 = this.sfWalletItemList;
            Intrinsics.checkNotNull(walletInteropItem3);
            if (arrayList9.contains(walletInteropItem3)) {
                return;
            }
            ArrayList arrayList10 = this.sfWalletItemList;
            if (arrayList10 != null) {
                int i12 = this.walletInteropWidgetPosition;
                WalletInteropItem walletInteropItem4 = this.walletInteropItem;
                Intrinsics.checkNotNull(walletInteropItem4);
                arrayList10.add(i12, walletInteropItem4);
            }
            wPmIc();
            if (this.isKPOpen) {
                return;
            }
            new ArrayList().addAll(this.sfWalletItemList);
            V7Gka v7Gka4 = this.sfWalletLandingAdapter;
            if (v7Gka4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sfWalletLandingAdapter");
            } else {
                v7Gka = v7Gka4;
            }
            v7Gka.submitList(this.sfWalletItemList);
        }
    }

    @Override // com.paytmbank.walletnew.UHllT
    /* JADX INFO: renamed from: o, reason: from getter */
    public boolean getWalletInactiveBannerVisible() {
        return this.walletInactiveBannerVisible;
    }

    public final void o4gzeD() {
        a(8);
        uYRSwDm(0);
        this.isAddMoneyWidgetExpandedMode = false;
        V7Gka v7Gka = this.sfWalletLandingAdapter;
        n3 n3Var = null;
        if (v7Gka == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sfWalletLandingAdapter");
            v7Gka = null;
        }
        v7Gka.submitList(this.sfWalletItemList);
        n3 n3Var2 = this.binder;
        if (n3Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
        } else {
            n3Var = n3Var2;
        }
        n3Var.f3584g.addOnLayoutChangeListener(new W7Cnq5(0));
    }

    public final void oBgel() {
        String name;
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            Boolean boolValueOf = arguments != null ? Boolean.valueOf(arguments.containsKey(UtilsConstants.IS_VPA_FEATURE_ENABLED)) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                Bundle arguments2 = getArguments();
                Boolean boolValueOf2 = arguments2 != null ? Boolean.valueOf(arguments2.getBoolean(UtilsConstants.IS_VPA_FEATURE_ENABLED)) : null;
                Intrinsics.checkNotNull(boolValueOf2);
                this.isVpaFeatureEnabled = boolValueOf2.booleanValue();
            }
        }
        x0 x0Var = this.viewModel;
        if (x0Var != null) {
            x0Var.jHZuq(this.isVpaFeatureEnabled);
        }
        if (this.isVpaFeatureEnabled) {
            String strYxejkub = d.eszJ2B0a.yxejkub();
            try {
                HashMap map = new HashMap();
                map.put(HawkEyeUtils.FILE_NAME, this.TAG);
                new Jg4Z0Io9();
                Method enclosingMethod = Jg4Z0Io9.class.getEnclosingMethod();
                if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
                    name = "";
                }
                map.put(HawkEyeUtils.FUNCTION_NAME, name);
                map.put(HawkEyeUtils.LINE_NUMBER, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()));
                map.put("origin", "LOG_DATA");
                map.put("flowType", "WALLET_LANDING");
                map.put(HawkEyeUtils.FLOW_DATA, "rbikyc:" + strYxejkub);
                HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.WALLET_INTEROP_SCREEN_NAME, (HashMap<String, String>) map, "", "");
            } catch (Exception e10) {
                e10.getMessage();
            }
            String stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_VPA_ALLOWED_LIST_KEY, AddMoneyGTMConstants.AM_VPA_ALLOWED_LIST_DEFAULT_VALUE);
            d dVar = d.eszJ2B0a;
            List listMTWLV = dVar.mTWLV(stringfromGTM);
            if (TextUtils.isEmpty(strYxejkub) || listMTWLV == null) {
                return;
            }
            Intrinsics.checkNotNull(strYxejkub);
            boolean zQLLw0g = dVar.qLLw0g(listMTWLV, strYxejkub);
            x0 x0Var2 = this.viewModel;
            if (x0Var2 != null) {
                x0Var2.cC1u7(zQLLw0g);
            }
        }
    }

    public final void oOerG9Fl() {
        String str = this.enteredEditTextAmount;
        this.initialAmount = str;
        this.mAmount = str;
        this.amountFromAppManger = str;
    }

    public final void oTNo2() {
        androidx.lifecycle.ZKBAd zKBAdLLajV96G;
        androidx.lifecycle.ZKBAd zKBAdPYrsb;
        androidx.lifecycle.ZKBAd zKBAdP5ixf7A;
        androidx.lifecycle.ZKBAd zKBAdCS1hSU;
        x0 x0Var = this.viewModel;
        if (x0Var != null && (zKBAdCS1hSU = x0Var.cS1hSU()) != null) {
            zKBAdCS1hSU.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.LyrCVI
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return c7.egPsQi(this.njNibPNp, (Double) obj);
                }
            }));
        }
        x0 x0Var2 = this.viewModel;
        if (x0Var2 != null && (zKBAdP5ixf7A = x0Var2.p5ixf7A()) != null) {
            zKBAdP5ixf7A.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.KK4Nq
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return c7.t9z87atr(this.njNibPNp, (Boolean) obj);
                }
            }));
        }
        x0 x0Var3 = this.viewModel;
        if (x0Var3 != null && (zKBAdPYrsb = x0Var3.pYrsb()) != null) {
            zKBAdPYrsb.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.U6RZ0emy
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return c7.eLTtT(this.njNibPNp, (Long) obj);
                }
            }));
        }
        x0 x0Var4 = this.viewModel;
        if (x0Var4 == null || (zKBAdLLajV96G = x0Var4.lLajV96G()) == null) {
            return;
        }
        zKBAdLLajV96G.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.YnWyJ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return c7.xUx1Ru(this.njNibPNp, (List) obj);
            }
        }));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005c A[PHI: r1
  0x005c: PHI (r1v4 java.lang.String) = (r1v3 java.lang.String), (r1v20 java.lang.String) binds: [B:20:0x0067, B:15:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    public final android.view.View oUtADv(final AmCta amCta) {
        String title;
        TextView textView = new TextView(requireContext());
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        String titleKey = amCta.getTitleKey();
        String titleKey2 = "";
        if (titleKey == null || titleKey.length() == 0) {
            title = amCta.getTitle();
            if (title != null) {
                titleKey2 = title;
            }
        } else {
            String titleKey3 = amCta.getTitleKey();
            if (titleKey3 == null || !StringsKt.contains$default((CharSequence) titleKey3, (CharSequence) "_", false, 2, (Object) null)) {
                titleKey2 = amCta.getTitleKey();
            } else {
                d dVar = d.eszJ2B0a;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                int iEszJ2B0a = dVar.eszJ2B0a(contextRequireContext, amCta.getTitleKey());
                if (iEszJ2B0a != 0) {
                    titleKey2 = requireContext().getResources().getString(iEszJ2B0a);
                } else {
                    title = amCta.getTitle();
                    if (title != null) {
                        titleKey2 = title;
                    }
                }
            }
        }
        textView.setText(titleKey2);
        if (StringsKt.equals$default(amCta.getTitleKey(), "am_wallet_settings", false, 2, null)) {
            UyXz6Ev.eszJ2B0a(textView, getString(KOcix7AQ.pb_wallet_accessibility_wallet_landing_settings_button_desc), getString(KOcix7AQ.pb_wallet_accessibility_wallet_landing_settings_button_action));
        } else if (StringsKt.equals$default(amCta.getTitleKey(), "am_wallet_help", false, 2, null)) {
            UyXz6Ev.eszJ2B0a(textView, getString(KOcix7AQ.pb_wallet_accessibility_wallet_landing_help_button_desc), getString(KOcix7AQ.pb_wallet_accessibility_wallet_landing_help_button_action));
        }
        textView.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.paytmbank.walletnew.NOqYPcR
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                c7.o5jRF(amCta, this, view);
            }
        });
        textView.setPadding(0, 0, 60, 0);
        textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), GOEop.color_00b8f5));
        textView.setTextSize(2, 14.0f);
        return textView;
    }

    public final boolean oXxpXY() {
        x0 x0Var;
        androidx.lifecycle.AfGFIA afGFIAUahdTd;
        androidx.lifecycle.AfGFIA afGFIAUahdTd2;
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("tab")) {
            return false;
        }
        String string = arguments.getString("tab");
        if (string != null && string.equals("wallet")) {
            x0 x0Var2 = this.viewModel;
            if (x0Var2 != null && (afGFIAUahdTd2 = x0Var2.uahdTd()) != null) {
                afGFIAUahdTd2.setValue(IGmZk.TO_WALLET);
            }
        } else if (string != null && string.equals(AddMoneyConstants.GIFT_VOUCHER) && (x0Var = this.viewModel) != null && (afGFIAUahdTd = x0Var.uahdTd()) != null) {
            afGFIAUahdTd.setValue(IGmZk.TO_GIFTVOUCHER);
        }
        return true;
    }

    public final void odvXYK9() {
        ArrayList arrayList = this.sfWalletItemList;
        Object orNull = arrayList != null ? CollectionsKt.getOrNull(arrayList, this.paytmBalanceWidgetPosition) : null;
        if (orNull instanceof AmPaytmBalance) {
            this.sfPulseImpressionLogItem.b(true);
            AmPaytmBalance amPaytmBalance = (AmPaytmBalance) orNull;
            String title = amPaytmBalance.getTitle();
            if (title == null) {
                title = "";
            }
            ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(title);
            if (this.isLowBalIndicatorTagVisible) {
                arrayListArrayListOf.add(GAConstants.EVENT_LABEL_DISPLAY_LOW_BALANCE_INDICATOR);
            } else {
                arrayListArrayListOf.add("");
            }
            UHllT.MY3jR.eszJ2B0a(this, "custom_event", GAConstants.EVENT_ACTION_WIDGET_ITEM_LOADED, arrayListArrayListOf, null, 8, null);
            ArrayList<AmCta> topCtaItemList = amPaytmBalance.getTopCtaItemList();
            if (topCtaItemList == null) {
                topCtaItemList = new ArrayList();
            }
            for (AmCta amCta : topCtaItemList) {
                if (!amCta.getDisableImpression()) {
                    String title2 = amCta.getTitle();
                    s6YWl(CollectionsKt.arrayListOf(title2 == null ? "" : title2, "", "", "", amCta.getCtCampaignId(), amCta.getBannerId(), String.valueOf(amPaytmBalance.getId())));
                }
            }
        }
    }

    public final void ofGNXQ6U() {
        if (this.isVpaFeatureEnabled) {
            x0 x0Var = this.viewModel;
            Boolean boolValueOf = x0Var != null ? Boolean.valueOf(x0Var.pVONR3()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                SvuYQNU svuYQNU = SvuYQNU.njNibPNp;
                svuYQNU.aXYSYCVY(this);
                gqSXcI(svuYQNU.eszJ2B0a());
            }
            xpah1X();
        }
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean onBackPressSFSupported() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public android.view.View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.binder = (n3) androidx.databinding.W7Cnq5.oZ7qYn(inflater, UpCEL.fragment_sf_wallet_landing, container, false);
        FragmentActivity activity = getActivity();
        n3 n3Var = null;
        if (activity != null) {
            PUGL0nwi.MY3jR mY3jR = PUGL0nwi.zDWsfFRp;
            FragmentActivity activity2 = getActivity();
            this.viewModel = (x0) new androidx.lifecycle.KpPYc30(activity, mY3jR.eszJ2B0a(activity2 != null ? activity2.getApplication() : null, this)).eszJ2B0a(x0.class);
        }
        n3 n3Var2 = this.binder;
        if (n3Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
            n3Var2 = null;
        }
        n3Var2.a(this.viewModel);
        n3 n3Var3 = this.binder;
        if (n3Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
            n3Var3 = null;
        }
        n3Var3.setLifecycleOwner(this);
        oBgel();
        xdu68();
        n3 n3Var4 = this.binder;
        if (n3Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
            n3Var4 = null;
        }
        ViewFlipper sfWalletLandingViewFlipper = n3Var4.f3585h;
        Intrinsics.checkNotNullExpressionValue(sfWalletLandingViewFlipper, "sfWalletLandingViewFlipper");
        Integer numZPJpxWz = NaInibRC.rjljd6i().zPJpxWz();
        Intrinsics.checkNotNullExpressionValue(numZPJpxWz, "getLandingPageHorizontalMargin(...)");
        defpackage.N1vNRFSd.aXYSYCVY(sfWalletLandingViewFlipper, numZPJpxWz.intValue());
        n3 n3Var5 = this.binder;
        if (n3Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
        } else {
            n3Var = n3Var5;
        }
        return n3Var.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        kotlinx.coroutines.IDClkQ0 iDClkQ0ZQo6G;
        super.onDetach();
        x0 x0Var = this.viewModel;
        if (x0Var != null) {
            x0Var.n40GqHTQ();
        }
        x0 x0Var2 = this.viewModel;
        if (x0Var2 != null) {
            x0Var2.nuVNgEgU(false);
        }
        x0 x0Var3 = this.viewModel;
        if (x0Var3 != null) {
            x0Var3.cSLNcU();
        }
        try {
            if (this.job == null || (iDClkQ0ZQo6G = zQo6G()) == null) {
                return;
            }
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0ZQo6G, null, 1, null);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (uzOFe9()) {
            this.isOnPausedCalled = true;
        }
        lF33E();
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        uyFebS();
        oOerG9Fl();
        x0 x0Var = this.viewModel;
        if (x0Var != null) {
            x0Var.ewis9(false);
        }
        hYBrF(new GrTvJ4t("", false));
        if (getActivity() != null && (requireActivity() instanceof AddMoneyNewActivity)) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.paytmbank.walletnew.walletlanding.view.AddMoneyNewActivity");
            if (((AddMoneyNewActivity) fragmentActivityRequireActivity).getIsDynamicBannerFeatureEnabled()) {
                zECWbFJ();
            }
        }
        if (this.isSFResponseContainsTransitCard && P2bListenerProvider.INSTANCE.getP2bInteractionListener().getBankSSOToken() != null && this.shouldCallWalletCardApi) {
            this.shouldCallWalletCardApi = false;
            k1LND7E1();
        }
        if (this.isWalletAdded || this.isWalletRemoved) {
            m8HD8Uh();
        }
        if (this.isOnPausedCalled && uzOFe9()) {
            B();
        }
    }

    public final AmPaytmBalance ot8ywK(View view) {
        String name;
        List<Item> list;
        Sequence sequenceAsSequence;
        Sequence<Item> sequenceTake;
        Object orDefault;
        ArrayList arrayList = new ArrayList();
        int intfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getIntfromGTM(AddMoneyGTMConstants.PB_WALLET_CTA_COUNT_WALLET_BALANCE, 8);
        List<Item> list2 = view.mItems;
        if (list2 != null && (sequenceAsSequence = CollectionsKt.asSequence(list2)) != null && (sequenceTake = SequencesKt.take(sequenceAsSequence, intfromGTM)) != null) {
            for (Item item : sequenceTake) {
                if (item != null) {
                    Item.LayoutData layoutData = item.mLayout;
                    Tag tag = layoutData != null ? new Tag("", layoutData.mLabel, layoutData.getLabelColor(), layoutData.getLabelBgColor(), null) : null;
                    Latkr latkr = Latkr.eszJ2B0a;
                    SFJsonObject customProperties = item.getCustomProperties();
                    if (customProperties == null || (orDefault = customProperties.getOrDefault((Object) "disable_impression", (Object) Boolean.FALSE)) == null) {
                        orDefault = Boolean.FALSE;
                    }
                    boolean zELbhX59K = latkr.eLbhX59K(orDefault);
                    String str = item.getmId();
                    String str2 = str == null ? "" : str;
                    String ctCampaignId = item.getCtCampaignId();
                    String str3 = ctCampaignId == null ? "" : ctCampaignId;
                    String str4 = item.getmName();
                    String mUrl = item.getMUrl();
                    String str5 = mUrl == null ? "" : mUrl;
                    String str6 = item.getmImageUrl();
                    String str7 = str6 == null ? "" : str6;
                    String bannerId = item.getBannerId();
                    arrayList.add(new AmCta(str2, str3, str4, "", null, "", str5, tag, str7, bannerId == null ? "" : bannerId, zELbhX59K));
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        if (view.getmViewItems() != null) {
            List<Item> list3 = view.getmViewItems();
            Integer numValueOf = list3 != null ? Integer.valueOf(list3.size()) : null;
            Intrinsics.checkNotNull(numValueOf);
            if (numValueOf.intValue() > 0 && (list = view.getmViewItems()) != null) {
                for (Item item2 : list) {
                    arrayList2.add(new PaytmBalanceWalletInteropCta(item2 != null ? item2.getmName() : null, item2 != null ? item2.getmImageUrl() : null, item2 != null ? item2.getmTag() : null, item2 != null ? item2.getMUrl() : null));
                }
            }
        }
        if (arrayList.size() == 0) {
            String str8 = this.TAG;
            new ItX6BnZf();
            Method enclosingMethod = ItX6BnZf.class.getEnclosingMethod();
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str8, (enclosingMethod == null || (name = enclosingMethod.getName()) == null) ? "" : name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOCAL_ERROR", "WALLET_LANDING", null, 32, null), "No top cta is visible", "");
        }
        Long id2 = view.getId();
        return new AmPaytmBalance(id2 != null ? id2.longValue() : 0L, view.getTitle(), view.getImageUrl(), arrayList, arrayList2, false, false, 0L, null, null, null, null, null, null, null, 0, null, 131040, null);
    }

    @Override // com.paytmbank.walletnew.UHllT
    public void p() {
        new GKyyOiH().show(getChildFragmentManager(), GKyyOiH.class.getName());
        UHllT.MY3jR.eszJ2B0a(this, "custom_event", GAConstants.PPI_DROPDOWN_CLICKED, null, null, 12, null);
    }

    public final void pI1P8L2(UserWalletFreezeDetails it2) {
        androidx.lifecycle.AfGFIA afGFIAQ621agW;
        androidx.lifecycle.AfGFIA afGFIAQ621agW2;
        if (it2 != null) {
            ArrayList arrayList = this.sfWalletItemList;
            V7Gka v7Gka = null;
            Object orNull = arrayList != null ? CollectionsKt.getOrNull(arrayList, this.paytmBalanceWidgetPosition) : null;
            if (orNull instanceof AmPaytmBalance) {
                AmPaytmBalance amPaytmBalance = (AmPaytmBalance) orNull;
                amPaytmBalance.a(it2);
                amPaytmBalance.a((DUbrP2J.MY3jR) null);
                if (!it2.getActive()) {
                    amPaytmBalance.a(WNxFDvX.INACTIVE);
                } else if (it2.getFreezeStatus() != 0) {
                    amPaytmBalance.a(WNxFDvX.FREEZE);
                } else {
                    amPaytmBalance.a(WNxFDvX.NONE);
                }
                amPaytmBalance.b("");
                amPaytmBalance.c("");
                amPaytmBalance.a(0);
                amPaytmBalance.a("");
                this.sfWalletItemList.set(this.paytmBalanceWidgetPosition, orNull);
                if (!it2.getActive()) {
                    x0 x0Var = this.viewModel;
                    if (x0Var != null && (afGFIAQ621agW = x0Var.q621agW()) != null) {
                        afGFIAQ621agW.setValue(Boolean.FALSE);
                    }
                    V7Gka v7Gka2 = this.sfWalletLandingAdapter;
                    if (v7Gka2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sfWalletLandingAdapter");
                    } else {
                        v7Gka = v7Gka2;
                    }
                    v7Gka.mK94T(false);
                    return;
                }
                x0 x0Var2 = this.viewModel;
                if (x0Var2 != null && (afGFIAQ621agW2 = x0Var2.q621agW()) != null) {
                    afGFIAQ621agW2.setValue(Boolean.TRUE);
                }
                V7Gka v7Gka3 = this.sfWalletLandingAdapter;
                if (v7Gka3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sfWalletLandingAdapter");
                } else {
                    v7Gka = v7Gka3;
                }
                v7Gka.mK94T(true);
                akPTh9t();
            }
        }
    }

    @Override // com.paytmbank.walletnew.UHllT
    public void pIeOLUO0(boolean state) {
        this.isWalletAdded = state;
        if (state) {
            m8HD8Uh();
        }
    }

    @Override // com.paytmbank.walletnew.UHllT
    public void pXVfQS(boolean isVisible) {
        this.isLowBalIndicatorTagVisible = isVisible;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ff  */
    @Override // com.paytmbank.walletnew.UHllT
    public void q() {
        androidx.lifecycle.AfGFIA afGFIAUahdTd;
        androidx.lifecycle.AfGFIA afGFIAMdZSo;
        androidx.lifecycle.ZKBAd zKBAdHOufK;
        String str;
        androidx.lifecycle.ZKBAd zKBAdHOufK2;
        String str2;
        androidx.lifecycle.ZKBAd zKBAdNimiGA;
        androidx.lifecycle.AfGFIA afGFIAUahdTd2;
        x0 x0Var = this.viewModel;
        if (x0Var != null) {
            x0Var.nuVNgEgU(false);
        }
        x0 x0Var2 = this.viewModel;
        if (((x0Var2 == null || (afGFIAUahdTd2 = x0Var2.uahdTd()) == null) ? null : (IGmZk) afGFIAUahdTd2.getValue()) != IGmZk.TO_WALLET) {
            x0 x0Var3 = this.viewModel;
            if (((x0Var3 == null || (afGFIAUahdTd = x0Var3.uahdTd()) == null) ? null : (IGmZk) afGFIAUahdTd.getValue()) == IGmZk.TO_GIFTVOUCHER) {
                eTQUrp(null);
                return;
            }
            return;
        }
        if (this.isAutoAddMoneyCTAEnabled && mWpOmnr5()) {
            x0 x0Var4 = this.viewModel;
            if ((x0Var4 == null || (zKBAdNimiGA = x0Var4.nimiGA()) == null) ? false : Intrinsics.areEqual(zKBAdNimiGA.getValue(), Boolean.FALSE)) {
                String mSelectedCoupon = getMSelectedCoupon();
                if (mSelectedCoupon == null || mSelectedCoupon.length() == 0) {
                    x0 x0Var5 = this.viewModel;
                    if ((x0Var5 == null || (zKBAdHOufK2 = x0Var5.hOufK()) == null || (str2 = (String) zKBAdHOufK2.getValue()) == null || !StringsKt.equals(str2, "PENDING", true)) ? false : true) {
                        eTQUrp(null);
                    } else {
                        x0 x0Var6 = this.viewModel;
                        if ((x0Var6 == null || (zKBAdHOufK = x0Var6.hOufK()) == null || (str = (String) zKBAdHOufK.getValue()) == null || !StringsKt.equals(str, AddMoneyConstants.STATUS_IN_PROGRESS, true)) ? false : true) {
                            eTQUrp(null);
                        } else if (this.isInternationalNumber) {
                            InternationalUserConfig internationalUserConfig = this.internationUserConfig;
                            if (internationalUserConfig != null ? Intrinsics.areEqual(internationalUserConfig.getIsAutomaticBottomSheetDisabled(), Boolean.TRUE) : false) {
                                eTQUrp(null);
                            } else if (this.takeToPgPageItem.b()) {
                                eTQUrp(null);
                            } else {
                                eTQUrp(null);
                            }
                        } else if (this.takeToPgPageItem.b() || this.isFromThirdPartyApp) {
                            eTQUrp(null);
                        } else {
                            x0 x0Var7 = this.viewModel;
                            if (x0Var7 != null) {
                                x0Var7.ewis9(false);
                            }
                            eHSR2Y6h(this.enteredEditTextAmount);
                            String strTGEOvI2 = tGEOvI2();
                            x0 x0Var8 = this.viewModel;
                            Boolean boolValueOf = x0Var8 != null ? Boolean.valueOf(x0Var8.tsmgBj0M(strTGEOvI2)) : null;
                            Boolean bool = Boolean.TRUE;
                            if (!Intrinsics.areEqual(boolValueOf, bool)) {
                                x0 x0Var9 = this.viewModel;
                                if (x0Var9 != null && (afGFIAMdZSo = x0Var9.mdZSo()) != null) {
                                    afGFIAMdZSo.postValue(bool);
                                }
                                eTQUrp(null);
                            } else if (this.isAddMoneyWidgetExpandedMode) {
                                this.isSelectDestinationBottomSheet = true;
                                this.callDestinationForPayment = true;
                                kizXFy();
                            } else {
                                x0 x0Var10 = this.viewModel;
                                if (x0Var10 != null) {
                                    x0Var10.e6rmnLZn(strTGEOvI2);
                                }
                            }
                        }
                    }
                } else {
                    eTQUrp(null);
                }
            } else {
                eTQUrp(null);
            }
        } else {
            eTQUrp(null);
        }
        this.takeToPgPageItem.b(false);
    }

    @Override // com.paytmbank.walletnew.UHllT
    public void qCP0O(boolean isVisible) {
        this.walletInactiveBannerVisible = isVisible;
    }

    public final void qD9SsQx() {
        androidx.lifecycle.AfGFIA afGFIALAA5v0F;
        androidx.lifecycle.ZKBAd zKBAdHvhb3;
        x0 x0Var = this.viewModel;
        if (x0Var != null && (zKBAdHvhb3 = x0Var.hvhb3()) != null) {
            zKBAdHvhb3.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.Rr0KE3Nx
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return c7.aNX6Tlo(this.njNibPNp, (Boolean) obj);
                }
            }));
        }
        x0 x0Var2 = this.viewModel;
        if (x0Var2 == null || (afGFIALAA5v0F = x0Var2.lAA5v0F()) == null) {
            return;
        }
        afGFIALAA5v0F.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.FKsYc5d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return c7.zYSqZs0r(this.njNibPNp, (Boolean) obj);
            }
        }));
    }

    public final void qOG2riO() {
        x0 x0Var;
        androidx.lifecycle.AfGFIA afGFIASTQ00MK;
        androidx.lifecycle.AfGFIA afGFIASTQ00MK2;
        androidx.lifecycle.AfGFIA afGFIASTQ00MK3;
        x0 x0Var2 = this.viewModel;
        if (x0Var2 != null && (afGFIASTQ00MK3 = x0Var2.sTQ00MK()) != null) {
            afGFIASTQ00MK3.setValue(IGmZk.TO_WALLET);
        }
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("tab")) {
            return;
        }
        String string = arguments.getString("tab");
        if (string != null && string.equals("wallet")) {
            x0 x0Var3 = this.viewModel;
            if (x0Var3 == null || (afGFIASTQ00MK2 = x0Var3.sTQ00MK()) == null) {
                return;
            }
            afGFIASTQ00MK2.setValue(IGmZk.TO_WALLET);
            return;
        }
        if (string == null || !string.equals(AddMoneyConstants.GIFT_VOUCHER) || (x0Var = this.viewModel) == null || (afGFIASTQ00MK = x0Var.sTQ00MK()) == null) {
            return;
        }
        afGFIASTQ00MK.setValue(IGmZk.TO_GIFTVOUCHER);
    }

    public final void rDW7xvU(boolean isGvRecomended) {
        androidx.lifecycle.AfGFIA afGFIAUahdTd;
        androidx.lifecycle.AfGFIA afGFIAUahdTd2;
        androidx.lifecycle.AfGFIA afGFIAUahdTd3;
        if (isGvRecomended) {
            x0 x0Var = this.viewModel;
            if (((x0Var == null || (afGFIAUahdTd3 = x0Var.uahdTd()) == null) ? null : (IGmZk) afGFIAUahdTd3.getValue()) == IGmZk.TO_WALLET) {
                loOdI(true);
                x0 x0Var2 = this.viewModel;
                if (x0Var2 == null || (afGFIAUahdTd2 = x0Var2.uahdTd()) == null) {
                    return;
                }
                afGFIAUahdTd2.setValue(IGmZk.TO_GIFTVOUCHER);
                return;
            }
        }
        if (isGvRecomended) {
            return;
        }
        loOdI(false);
        x0 x0Var3 = this.viewModel;
        if (x0Var3 == null || (afGFIAUahdTd = x0Var3.uahdTd()) == null) {
            return;
        }
        afGFIAUahdTd.setValue(IGmZk.TO_WALLET);
    }

    public final void rVUZ0kT() {
        androidx.lifecycle.AfGFIA afGFIAZY0gbzI;
        x0 x0Var = this.viewModel;
        if (x0Var == null || (afGFIAZY0gbzI = x0Var.zY0gbzI()) == null) {
            return;
        }
        afGFIAZY0gbzI.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.W1m5t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return c7.qYChtxHu(this.njNibPNp, (String) obj);
            }
        }));
    }

    @Override // com.paytmbank.walletnew.UHllT
    public String s() {
        String str = this.enteredEditTextAmount;
        return str == null ? "" : str;
    }

    public final void s6YWl(ArrayList labels) {
        androidx.databinding.JQAVH jqavhHE6Cgm;
        String str = this.kycState;
        x0 x0Var = this.viewModel;
        V5yw5Kcl.rjljd6i(this, "custom_event", GAConstants.EVENT_ACTION_WIDGET_ITEM_LOADED, labels, str, (x0Var == null || (jqavhHE6Cgm = x0Var.hE6Cgm()) == null) ? null : (String) jqavhHE6Cgm.get(), GAConstants.WALLET_HOME_SCREEN_NAME, GAConstants.EVENT_CATEGORY_WALLET_LANDING_IMPRESSION, null, 128, null);
    }

    public final void s8FtmDOZ() {
        String name;
        String title;
        n3 n3Var = this.binder;
        if (n3Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
            n3Var = null;
        }
        n3Var.f3586i.removeAllViews();
        try {
            List list = (List) new Gson().fromJson(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_TOP_ACTION_TEXTS, AddMoneyConstants.AM_WALLET_TOP_CTA_ACTION_ITEMS), new G().getType());
            if (list != null) {
                ArrayList<AmCta> arrayList = new ArrayList();
                for (Object obj : list) {
                    AmCta amCta = (AmCta) obj;
                    String deeplink = amCta.getDeeplink();
                    if (deeplink != null && deeplink.length() != 0 && (title = amCta.getTitle()) != null && title.length() != 0) {
                        arrayList.add(obj);
                    }
                }
                for (AmCta amCta2 : arrayList) {
                    n3 n3Var2 = this.binder;
                    if (n3Var2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binder");
                        n3Var2 = null;
                    }
                    n3Var2.f3586i.addView(oUtADv(amCta2));
                }
            }
        } catch (Exception e10) {
            String str = this.TAG;
            new XbU7b();
            Method enclosingMethod = XbU7b.class.getEnclosingMethod();
            if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
                name = "";
            }
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str, name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOCAL_ERROR", "WALLET_LANDING", null, 32, null), "TopActionTexts catch block message: " + e10.getMessage(), "");
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00df  */
    public final void sMxPLer(String subscriptionAmount) {
        Pair pairKYt7w;
        String str;
        androidx.lifecycle.AfGFIA afGFIAJZtQfzH;
        androidx.lifecycle.AfGFIA afGFIAMdZSo;
        androidx.lifecycle.AfGFIA afGFIAMdZSo2;
        androidx.lifecycle.AfGFIA afGFIAUahdTd;
        String str2 = !TextUtils.isEmpty(this.mSelectedCoupon) ? Ac.RFQ3AA8.GTM_EVENT_PROMO_APPLIED : "no_promo_applied";
        x0 x0Var = this.viewModel;
        boolean zAreEqual = false;
        if (((x0Var == null || (afGFIAUahdTd = x0Var.uahdTd()) == null) ? null : (IGmZk) afGFIAUahdTd.getValue()) != IGmZk.TO_WALLET) {
            x0 x0Var2 = this.viewModel;
            pairKYt7w = x0Var2 != null ? x0Var2.kYt7w(tGEOvI2()) : null;
            if (pairKYt7w != null && ((Boolean) pairKYt7w.getFirst()).booleanValue()) {
                zAreEqual = true;
            }
            if (!zAreEqual) {
                if (pairKYt7w == null || (str = (String) pairKYt7w.getSecond()) == null) {
                }
                if (getIsDefaultAmountChanged()) {
                    str = "custom_amount";
                } else {
                    str = "default_amount";
                }
                ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(GAConstants.GV, str, str, str2);
                String str3 = this.mSelectedCoupon;
                eS7gMnr("custom_event", "proceed_clicked", arrayListArrayListOf, MapsKt.mapOf(new Pair(GAConstants.PULSE_HC1, str3 != null ? str3 : ""), new Pair(GAConstants.PULSE_HC2, tGEOvI2())));
                return;
            }
            hRM5qm3();
            String str4 = "";
            if (getIsDefaultAmountChanged()) {
                str = "custom_amount";
            } else {
                str = "default_amount";
            }
            ArrayList arrayListArrayListOf2 = CollectionsKt.arrayListOf(GAConstants.GV, str4, str, str2);
            String str5 = this.mSelectedCoupon;
            eS7gMnr("custom_event", "proceed_clicked", arrayListArrayListOf2, MapsKt.mapOf(new Pair(GAConstants.PULSE_HC1, str5 != null ? str5 : ""), new Pair(GAConstants.PULSE_HC2, tGEOvI2())));
            return;
        }
        x0 x0Var3 = this.viewModel;
        pairKYt7w = x0Var3 != null ? x0Var3.pOWyalWZ(tGEOvI2()) : null;
        if (pairKYt7w == null || !((Boolean) pairKYt7w.getFirst()).booleanValue()) {
            x0 x0Var4 = this.viewModel;
            if (x0Var4 != null) {
                x0Var4.ewis9(false);
            }
            if (pairKYt7w != null) {
                return;
            }
            return;
        }
        x0 x0Var5 = this.viewModel;
        if (x0Var5 != null && (afGFIAMdZSo2 = x0Var5.mdZSo()) != null) {
            zAreEqual = Intrinsics.areEqual(afGFIAMdZSo2.getValue(), Boolean.TRUE);
        }
        if (!zAreEqual) {
            ixFdeR(subscriptionAmount);
            return;
        }
        x0 x0Var6 = this.viewModel;
        if (x0Var6 != null && (afGFIAMdZSo = x0Var6.mdZSo()) != null) {
            afGFIAMdZSo.postValue(Boolean.FALSE);
        }
        x0 x0Var7 = this.viewModel;
        if (x0Var7 != null && (afGFIAJZtQfzH = x0Var7.jZtQfzH()) != null) {
            afGFIAJZtQfzH.postValue(Boolean.TRUE);
        }
        x0 x0Var8 = this.viewModel;
        if (x0Var8 != null) {
            x0Var8.e6rmnLZn(tGEOvI2());
        }
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void showErrorLayout() {
        String name;
        n3 n3Var = this.binder;
        if (n3Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
            n3Var = null;
        }
        n3Var.f3585h.setDisplayedChild(2);
        mfomz4e(false);
        String str = this.TAG;
        new GU39Hcg();
        Method enclosingMethod = GU39Hcg.class.getEnclosingMethod();
        if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
            name = "";
        }
        HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str, name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOCAL_ERROR", "WALLET_LANDING", null, 32, null), "showErrorLayout is visible", "");
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void showLoader() {
        mfomz4e(true);
        n3 n3Var = this.binder;
        if (n3Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
            n3Var = null;
        }
        n3Var.f3585h.setDisplayedChild(3);
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void showNoNetwork() {
        String name;
        n3 n3Var = this.binder;
        if (n3Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
            n3Var = null;
        }
        n3Var.f3585h.setDisplayedChild(1);
        mfomz4e(false);
        String str = this.TAG;
        new Lx1jI();
        Method enclosingMethod = Lx1jI.class.getEnclosingMethod();
        if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
            name = "";
        }
        HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str, name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOCAL_ERROR", "WALLET_LANDING", null, 32, null), "showNoNetwork is visible", "");
    }

    public final void sxFvHXY() {
        androidx.lifecycle.AfGFIA afGFIACsdTuPIG;
        androidx.lifecycle.AfGFIA afGFIAX2wCHV;
        androidx.lifecycle.ZKBAd zKBAdKbvYIwF;
        androidx.lifecycle.AfGFIA afGFIAEexffCIX;
        androidx.lifecycle.AfGFIA afGFIAGQqCm;
        androidx.lifecycle.ZKBAd zKBAdT6NhO2;
        androidx.lifecycle.ZKBAd zKBAdXaBTL6e;
        androidx.lifecycle.ZKBAd zKBAdZnIff;
        x0 x0Var = this.viewModel;
        if (x0Var != null && (zKBAdZnIff = x0Var.znIff()) != null) {
            zKBAdZnIff.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.CIAsrc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return c7.wfoNLtWI(this.njNibPNp, (YHkH3a) obj);
                }
            }));
        }
        x0 x0Var2 = this.viewModel;
        if (x0Var2 != null && (zKBAdXaBTL6e = x0Var2.xaBTL6e()) != null) {
            zKBAdXaBTL6e.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.HQRep
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return c7.aI4k8(this.njNibPNp, (YHkH3a) obj);
                }
            }));
        }
        x0 x0Var3 = this.viewModel;
        if (x0Var3 != null && (zKBAdT6NhO2 = x0Var3.t6NhO2()) != null) {
            zKBAdT6NhO2.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.AdjET
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return c7.odQfI1(this.njNibPNp, (YHkH3a) obj);
                }
            }));
        }
        x0 x0Var4 = this.viewModel;
        if (x0Var4 != null && (afGFIAGQqCm = x0Var4.gQqCm()) != null) {
            afGFIAGQqCm.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.LsVQP
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return c7.bbm3Ae8Q(this.njNibPNp, (Unit) obj);
                }
            }));
        }
        x0 x0Var5 = this.viewModel;
        if (x0Var5 != null && (afGFIAEexffCIX = x0Var5.eexffCIX()) != null) {
            afGFIAEexffCIX.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.NoMqT4kP
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return c7.hjl7J(this.njNibPNp, (Unit) obj);
                }
            }));
        }
        x0 x0Var6 = this.viewModel;
        if (x0Var6 != null && (zKBAdKbvYIwF = x0Var6.kbvYIwF()) != null) {
            zKBAdKbvYIwF.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.JkhJwaFV
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return c7.lgDOB(this.njNibPNp, (String) obj);
                }
            }));
        }
        x0 x0Var7 = this.viewModel;
        if (x0Var7 != null && (afGFIAX2wCHV = x0Var7.x2wCHV()) != null) {
            afGFIAX2wCHV.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.MhQsRxS
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return c7.m4NIP(this.njNibPNp, (Boolean) obj);
                }
            }));
        }
        x0 x0Var8 = this.viewModel;
        if (x0Var8 == null || (afGFIACsdTuPIG = x0Var8.csdTuPIG()) == null) {
            return;
        }
        afGFIACsdTuPIG.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.P7pO8sMu
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return c7.uQYm2Wum(this.njNibPNp, (Boolean) obj);
            }
        }));
    }

    @Override // com.paytmbank.walletnew.UHllT
    /* JADX INFO: renamed from: t, reason: from getter */
    public String getMSelectedCoupon() {
        return this.mSelectedCoupon;
    }

    public final String tGEOvI2() {
        String strGOqrBax = p497q7.Lx1jI.gOqrBax(this.enteredEditTextAmount);
        return strGOqrBax == null ? "" : strGOqrBax;
    }

    @Override // com.paytmbank.walletnew.UHllT
    /* JADX INFO: renamed from: u, reason: from getter */
    public String getKycState() {
        return this.kycState;
    }

    public void u4hrVG5i(String addedAmount) {
        Intrinsics.checkNotNullParameter(addedAmount, "addedAmount");
    }

    public final void uGqEAGg() {
        n3 n3Var = this.binder;
        if (n3Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
            n3Var = null;
        }
        RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForLayoutPosition = n3Var.f3584g.findViewHolderForLayoutPosition(this.addMoneyWidgetPosition);
        if (gMtmhHQFindViewHolderForLayoutPosition instanceof S42ndFj) {
            ((S42ndFj) gMtmhHQFindViewHolderForLayoutPosition).oFBLnx7();
        }
    }

    public final void uYRSwDm(int visibility) {
        n3 n3Var = this.binder;
        if (n3Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
            n3Var = null;
        }
        n3Var.f3581d.animate().alpha(0.0f).setDuration(10L).setListener(new VI3TfJlk(visibility));
    }

    public final WalletInteropItem uwVTjyq(View view) {
        String imageUrl;
        String str;
        Long id2;
        List<Item> list;
        String ctCampaignId;
        String str2;
        List<Item> list2;
        ArrayList arrayList = new ArrayList();
        if ((view != null ? view.mItems : null) != null) {
            Integer numValueOf = (view == null || (list2 = view.mItems) == null) ? null : Integer.valueOf(list2.size());
            Intrinsics.checkNotNull(numValueOf);
            if (numValueOf.intValue() > 0 && view != null && (list = view.mItems) != null) {
                for (Item item : list) {
                    arrayList.add(new WalletInteropCtaItem((item == null || (str2 = item.getmId()) == null) ? "" : str2, (item == null || (ctCampaignId = item.getCtCampaignId()) == null) ? "" : ctCampaignId, item != null ? item.getmName() : null, item != null ? item.getMUrl() : null, item != null ? item.mTag : null));
                }
            }
        }
        long jLongValue = (view == null || (id2 = view.getId()) == null) ? 0L : id2.longValue();
        String title = view != null ? view.getTitle() : null;
        String subtitle = view != null ? view.getSubtitle() : null;
        if (view != null) {
            str = subtitle;
            imageUrl = view.getImageUrl();
        } else {
            String str3 = subtitle;
            imageUrl = null;
            str = str3;
        }
        return new WalletInteropItem(jLongValue, title, str, imageUrl, arrayList);
    }

    public final void uyFebS() {
        if (this.amGlobalLayoutListener == null) {
            this.amGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.paytmbank.walletnew.Gp5gErUi
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    c7.mbWjAV(this.njNibPNp);
                }
            };
        }
        n3 n3Var = this.binder;
        if (n3Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
            n3Var = null;
        }
        n3Var.f3584g.getViewTreeObserver().addOnGlobalLayoutListener(this.amGlobalLayoutListener);
    }

    public final boolean uzOFe9() {
        String strANB31q = p497q7.Lx1jI.aNB31q(getContext());
        String stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_IS_NEW_SET_PASSCODE_FLOW_ENABLED_VERSION, AddMoneyGTMConstants.AM_IS_NEW_SET_PASSCODE_FLOW_DEFAULT_VERSION);
        CJRWalletUtility cJRWalletUtility = CJRWalletUtility.INSTANCE;
        Intrinsics.checkNotNull(strANB31q);
        return cJRWalletUtility.isFeatureCompatibleWithMinVersion(stringfromGTM, strANB31q);
    }

    @Override // com.paytmbank.walletnew.UHllT
    public List v() {
        String name;
        try {
            String stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_SUB_WALLET_TYPE_LIST, "");
            if (TextUtils.isEmpty(stringfromGTM)) {
                return new ArrayList(0);
            }
            Object objFromJson = new Gson().fromJson(stringfromGTM, (Class<Object>) Integer[].class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return ArraysKt.asList((Object[]) objFromJson);
        } catch (Exception e10) {
            String str = this.TAG;
            new IMpOqqn();
            Method enclosingMethod = IMpOqqn.class.getEnclosingMethod();
            if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
                name = "";
            }
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str, name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOCAL_ERROR", "WALLET_LANDING", null, 32, null), "SubWalletTypeList catch block message: " + e10.getMessage(), "");
            return new ArrayList(0);
        }
    }

    public final void v0f69u99(String str) {
        this.mPromoCode = str;
    }

    public final void v8p4FNN() {
        String name;
        String name2;
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.ADD_MONEY_AMOUNT_KEY, "");
        if (p497q7.IJQvNt.aXYSYCVY(stringfromGTM)) {
            String stringfromGTM2 = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_DEFAULT_AMOUNT, "");
            if (p497q7.IJQvNt.aXYSYCVY(stringfromGTM2)) {
                return;
            }
            if (StringsKt.toDoubleOrNull(stringfromGTM2) != null) {
                this.amountFromAppManger = stringfromGTM2;
                return;
            }
            this.amountFromAppManger = "1000";
            String str = this.TAG;
            new O5Z56VT6();
            Method enclosingMethod = O5Z56VT6.class.getEnclosingMethod();
            String str2 = (enclosingMethod == null || (name = enclosingMethod.getName()) == null) ? "" : name;
            StackTraceElement stackTraceElement = new Throwable().getStackTrace()[0];
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str, str2, String.valueOf(stackTraceElement != null ? Integer.valueOf(stackTraceElement.getLineNumber()) : null), "LOG_DATA", "WALLET_LANDING", null, 32, null), "Invalid Default Amount GTM Key: addMoneyDefaultAmountToWallet value is: " + stringfromGTM2, "");
            return;
        }
        if (Intrinsics.areEqual(stringfromGTM, "0")) {
            this.amountFromAppManger = "";
            UHllT.MY3jR.eszJ2B0a(this, "custom_event", null, CollectionsKt.arrayListOf("Enter_Amount"), null, 10, null);
            return;
        }
        if (StringsKt.toDoubleOrNull(stringfromGTM) == null) {
            this.amountFromAppManger = "1000";
            String str3 = this.TAG;
            new AXWzg4r();
            Method enclosingMethod2 = AXWzg4r.class.getEnclosingMethod();
            String str4 = (enclosingMethod2 == null || (name2 = enclosingMethod2.getName()) == null) ? "" : name2;
            StackTraceElement stackTraceElement2 = new Throwable().getStackTrace()[0];
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str3, str4, String.valueOf(stackTraceElement2 != null ? Integer.valueOf(stackTraceElement2.getLineNumber()) : null), "LOG_DATA", "WALLET_LANDING", null, 32, null), "Invalid Default Amount GTM Key: addMoneyAmountKey value is: " + stringfromGTM, "");
        } else {
            this.amountFromAppManger = stringfromGTM;
        }
        UHllT.MY3jR.eszJ2B0a(this, "custom_event", null, CollectionsKt.arrayListOf(stringfromGTM), null, 10, null);
    }

    public final void vpxfL5(GrTvJ4t loaderWrapper, long delayMillis) {
        this.takeToPgPageItem.d(loaderWrapper.a());
        if (f()) {
            n3 n3Var = null;
            if (!loaderWrapper.a()) {
                n3 n3Var2 = this.binder;
                if (n3Var2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binder");
                } else {
                    n3Var = n3Var2;
                }
                n3Var.f3594q.postDelayed(new Runnable() { // from class: com.paytmbank.walletnew.SBUCIPYw
                    @Override // java.lang.Runnable
                    public final void run() {
                        c7.fNlKEW8(this.njNibPNp);
                    }
                }, delayMillis);
                return;
            }
            n3 n3Var3 = this.binder;
            if (n3Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binder");
                n3Var3 = null;
            }
            n3Var3.f3594q.setVisibility(0);
            LRxkbC lRxkbC = LRxkbC.eszJ2B0a;
            n3 n3Var4 = this.binder;
            if (n3Var4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binder");
            } else {
                n3Var = n3Var4;
            }
            lRxkbC.eszJ2B0a(n3Var.f3595r);
        }
    }

    public final void vxViW() {
        n3 n3Var = this.binder;
        n3 n3Var2 = null;
        if (n3Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
            n3Var = null;
        }
        ImageView imageView = n3Var.f3579b;
        if (imageView != null) {
            UyXz6Ev.eszJ2B0a(imageView, getString(KOcix7AQ.pb_wallet_accessibility_wallet_landing_back_button_desc), getString(KOcix7AQ.pb_wallet_accessibility_wallet_landing_back_button_action));
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.internationUserConfig = d.ivfTYNl(contextRequireContext);
        n3 n3Var3 = this.binder;
        if (n3Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
        } else {
            n3Var2 = n3Var3;
        }
        n3Var2.f3591n.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.paytmbank.walletnew.WwUhR
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                c7.fHcjTPEy(this.njNibPNp, view);
            }
        });
        s8FtmDOZ();
    }

    @Override // com.paytmbank.walletnew.UHllT
    public InactiveType w() {
        String name;
        try {
            return (InactiveType) new Gson().fromJson(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_WALLET_INACTIVE_DATA, AddMoneyConstants.AM_WALLET_INACTIVE_DATA_LOCALISED), new o().getType());
        } catch (Exception e10) {
            String str = this.TAG;
            new RkdvoZ();
            Method enclosingMethod = RkdvoZ.class.getEnclosingMethod();
            if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
                name = "";
            }
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str, name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOCAL_ERROR", "WALLET_LANDING", null, 32, null), "WalletInactiveData catch block message: " + e10.getMessage(), "");
            return null;
        }
    }

    public final void wPmIc() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.sfWalletItemList;
        if (arrayList2 != null) {
            Integer numValueOf = Integer.valueOf(arrayList2.size());
            Intrinsics.checkNotNull(numValueOf);
            if (numValueOf.intValue() <= 0 || (arrayList = this.sfWalletItemList) == null) {
                return;
            }
            int i10 = 0;
            for (Object obj : arrayList) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (obj instanceof AddMoneyItem) {
                    this.addMoneyWidgetPosition = i10;
                } else if (obj instanceof WalletTransitCardItem) {
                    this.transitCardWidgetPosition = i10;
                }
                i10 = i11;
            }
        }
    }

    public final void waq9tYt() {
        androidx.lifecycle.ZKBAd zKBAdXtQACAHT;
        androidx.lifecycle.ZKBAd zKBAdXtQACAHT2;
        x0 x0Var = this.viewModel;
        if (x0Var != null && (zKBAdXtQACAHT2 = x0Var.xtQACAHT()) != null) {
            zKBAdXtQACAHT2.removeObservers(getViewLifecycleOwner());
        }
        x0 x0Var2 = this.viewModel;
        if (x0Var2 == null || (zKBAdXtQACAHT = x0Var2.xtQACAHT()) == null) {
            return;
        }
        zKBAdXtQACAHT.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.PtCoT
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return c7.nixfT0(this.njNibPNp, (UserWalletFreezeDetails) obj);
            }
        }));
    }

    public final void wt5kWWR(String str) {
        this.mSelectedCoupon = str;
    }

    public final void xDJjduz(boolean isBottomSheet) {
        String str;
        androidx.lifecycle.AfGFIA afGFIAUahdTd;
        String str2 = !TextUtils.isEmpty(this.mSelectedCoupon) ? Ac.RFQ3AA8.GTM_EVENT_PROMO_APPLIED : "no_promo_applied";
        x0 x0Var = this.viewModel;
        if (((x0Var == null || (afGFIAUahdTd = x0Var.uahdTd()) == null) ? null : (IGmZk) afGFIAUahdTd.getValue()) == IGmZk.TO_WALLET) {
            x0 x0Var2 = this.viewModel;
            Pair pairPOWyalWZ = x0Var2 != null ? x0Var2.pOWyalWZ(tGEOvI2()) : null;
            if (TextUtils.isEmpty(pairPOWyalWZ != null ? (String) pairPOWyalWZ.getSecond() : null) || pairPOWyalWZ == null || (str = (String) pairPOWyalWZ.getSecond()) == null) {
                str = "";
            }
            ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf("Wallet", str, getIsDefaultAmountChanged() ? "custom_amount" : "default_amount", str2, isBottomSheet ? GAConstants.PROCEED_CLICK_LABEL_BOTTOM_SHEET : GAConstants.PROCEED_CLICK_LABEL_DIRECT_PG);
            String str3 = this.mSelectedCoupon;
            eS7gMnr("custom_event", "proceed_clicked", arrayListArrayListOf, MapsKt.mapOf(new Pair(GAConstants.PULSE_HC1, str3 != null ? str3 : ""), new Pair(GAConstants.PULSE_HC2, tGEOvI2())));
        }
    }

    @Override // com.paytmbank.walletnew.UHllT
    public void xINpNt2d(String action, String eventName, ArrayList labels) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(labels, "labels");
        V5yw5Kcl.qLLw0g(this, "custom_event", action, labels, this.kycState, eventName, GAConstants.WALLET_HOME_SCREEN_NAME, null, 64, null);
    }

    public final void xdu68() {
        androidx.lifecycle.ZKBAd zKBAdHk3cm;
        x0 x0Var = this.viewModel;
        if (x0Var == null || (zKBAdHk3cm = x0Var.hk3cm()) == null) {
            return;
        }
        zKBAdHk3cm.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.QSHd6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return c7.mJ8rD82V(this.njNibPNp, (Boolean) obj);
            }
        }));
    }

    public final void xpah1X() {
        androidx.lifecycle.ZKBAd zKBAdKD6QDVn;
        x0 x0Var = this.viewModel;
        if (x0Var == null || (zKBAdKD6QDVn = x0Var.kD6QDVn()) == null) {
            return;
        }
        zKBAdKD6QDVn.observe(getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.walletnew.RplbUWA
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                c7.ilErYR(this.njNibPNp, (String) obj);
            }
        });
    }

    public final void y2LsG() {
        awwDYus();
        oTNo2();
        waq9tYt();
        zDOLcbc();
        k5jtefQd();
        eKMa02P();
        aDOYv();
        if (this.isSFResponseContainsTransitCard) {
            zYX19F2d();
            if (this.shouldCallWalletCardApi) {
                k1LND7E1();
                x0 x0Var = this.viewModel;
                this.shouldCallWalletCardApi = !(x0Var != null && x0Var.xAtQNfA());
            }
            eHqOrL0f();
        }
        sxFvHXY();
        RecyclerView.AXWzg4r aXWzg4r = this.sfRecyclerViewOnScrollListener;
        n3 n3Var = null;
        if (aXWzg4r != null) {
            n3 n3Var2 = this.binder;
            if (n3Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binder");
                n3Var2 = null;
            }
            n3Var2.f3584g.removeOnScrollListener(aXWzg4r);
        }
        EY5bX eY5bX = new EY5bX();
        this.sfRecyclerViewOnScrollListener = eY5bX;
        n3 n3Var3 = this.binder;
        if (n3Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
        } else {
            n3Var = n3Var3;
        }
        n3Var.f3584g.addOnScrollListener(eY5bX);
    }

    @Override // com.paytmbank.walletnew.UHllT
    public XnqFbJkM yTRok27e(String cardImageURL, List amWalletCards) {
        Intrinsics.checkNotNullParameter(cardImageURL, "cardImageURL");
        Intrinsics.checkNotNullParameter(amWalletCards, "amWalletCards");
        return new XnqFbJkM(cardImageURL, amWalletCards, new XR9Xco());
    }

    public final boolean ydGOtm8() {
        String name;
        String str = this.kycState;
        if (str == null || str.length() == 0) {
            String str2 = this.TAG;
            new RNKsLmd();
            Method enclosingMethod = RNKsLmd.class.getEnclosingMethod();
            String str3 = (enclosingMethod == null || (name = enclosingMethod.getName()) == null) ? "" : name;
            StackTraceElement stackTraceElement = new Throwable().getStackTrace()[0];
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str2, str3, String.valueOf(stackTraceElement != null ? Integer.valueOf(stackTraceElement.getLineNumber()) : null), "LOG_DATA", "WALLET_LANDING", null, 32, null), "Can't show Low Balance Indicator. Cause kycState is null or empty: " + this.kycState, "");
        } else {
            String stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_LOW_BALANCE_INDICATOR_ALLOWED_WALLET_RBI_STATES, AddMoneyConstants.AM_LOW_BALANCE_INDICATOR_ALLOWED_WALLET_RBI_STATES);
            if (!TextUtils.isEmpty(stringfromGTM) && CollectionsKt.contains(new Regex("\\s*,\\s*").split(stringfromGTM, 0), this.kycState)) {
                return true;
            }
        }
        return false;
    }

    public final void ydWkWRd(WalletPasscodeSetStatus status) {
        FragmentActivity activity;
        Objects.toString(status);
        if ((status == WalletPasscodeSetStatus.PASSCODE_SET_UNKNOWN || status == WalletPasscodeSetStatus.PASSCODE_NOT_SET) && (activity = getActivity()) != null) {
            activity.runOnUiThread(new Runnable() { // from class: com.paytmbank.walletnew.UHx0g
                @Override // java.lang.Runnable
                public final void run() {
                    c7.rXpArQh(this.njNibPNp);
                }
            });
        }
    }

    public final void yhHcx(AQgXmd6m state) {
        FragmentActivity activity;
        if (AQgXmd6m.LOADING == state || (activity = getActivity()) == null) {
            return;
        }
        x0 x0Var = this.viewModel;
        MkXy0K3.oZ7qYn(activity, "paytm_wallet_card", "card_load", null, x0Var != null ? x0Var.nTsRtF9(state) : null, null);
    }

    /* JADX INFO: renamed from: yhZm6, reason: from getter */
    public final WalletInteropItem getWalletInteropItem() {
        return this.walletInteropItem;
    }

    @Override // com.paytmbank.walletnew.UHllT
    public void ytgMq(String offerName, String offerCtCampaignId, String offerBannerId, String offerId) {
        Intrinsics.checkNotNullParameter(offerName, "offerName");
        Intrinsics.checkNotNullParameter(offerCtCampaignId, "offerCtCampaignId");
        Intrinsics.checkNotNullParameter(offerBannerId, "offerBannerId");
        Intrinsics.checkNotNullParameter(offerId, "offerId");
        V5yw5Kcl.qLLw0g(this, "custom_event", GAConstants.EVENT_ACTION_OFFER_WIDGET_CLICKED, CollectionsKt.arrayListOf(offerName, "", "", "", offerCtCampaignId, offerBannerId, offerId), this.kycState, GAConstants.EVENT_LABEL_OFFER_WIDGET, GAConstants.WALLET_HOME_SCREEN_NAME, null, 64, null);
    }

    public final void yuVF0a(Context context, Integer passbookType, Integer wId, String issuerId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) PassbookL2Activity.class);
        intent.putExtra(CJRConstants.Passbook_TYPE, passbookType);
        intent.putExtra("clicked_wallet_id", wId);
        if (issuerId != null && issuerId.length() != 0) {
            intent.putExtra(CJRConstants.CLICKED_WALLET_ISSUER_ID, issuerId);
        }
        context.startActivity(intent);
    }

    public final void zDOLcbc() {
        androidx.lifecycle.ZKBAd zKBAdJU0WYe;
        androidx.lifecycle.ZKBAd zKBAdJU0WYe2;
        x0 x0Var = this.viewModel;
        if (x0Var != null && (zKBAdJU0WYe2 = x0Var.jU0WYe()) != null) {
            zKBAdJU0WYe2.removeObservers(getViewLifecycleOwner());
        }
        x0 x0Var2 = this.viewModel;
        if (x0Var2 == null || (zKBAdJU0WYe = x0Var2.jU0WYe()) == null) {
            return;
        }
        zKBAdJU0WYe.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.APwJ2z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return c7.ii763sXT(this.njNibPNp, (DUbrP2J) obj);
            }
        }));
    }

    public final void zECWbFJ() {
        String freezeCode;
        String userState;
        String kycStatus;
        Integer freezeStatus;
        CJRUserDetailsResponse cJRUserDetailsResponseFetchUserDetailsFromCache = CJRFetchUserDetailsManager.fetchUserDetailsFromCache();
        if (cJRUserDetailsResponseFetchUserDetailsFromCache != null) {
            CJRUserDetailsResponse.Response response = cJRUserDetailsResponseFetchUserDetailsFromCache.getResponse();
            String str = "";
            if (response == null || (freezeCode = response.getFreezeCode()) == null) {
                freezeCode = "";
            }
            this.cachedFreezeCode = freezeCode;
            CJRUserDetailsResponse.Response response2 = cJRUserDetailsResponseFetchUserDetailsFromCache.getResponse();
            if (response2 == null || (userState = response2.getUserState()) == null) {
                userState = "";
            }
            this.cachedUserState = userState;
            CJRUserDetailsResponse.Response response3 = cJRUserDetailsResponseFetchUserDetailsFromCache.getResponse();
            this.cachedFreezeStatus = (response3 == null || (freezeStatus = response3.getFreezeStatus()) == null) ? 0 : freezeStatus.intValue();
            CJRUserDetailsResponse.Response response4 = cJRUserDetailsResponseFetchUserDetailsFromCache.getResponse();
            if (response4 != null && (kycStatus = response4.getKycStatus()) != null) {
                str = kycStatus;
            }
            this.cachedKycStatus = str;
            if (!StringsKt.equals(this.cachedUserState, "INACTIVE", true) && this.cachedFreezeCode.length() <= 0) {
                cSdI7();
                x0 x0Var = this.viewModel;
                if (x0Var != null) {
                    x0Var.ziEMq();
                    return;
                }
                return;
            }
            n3 n3Var = this.binder;
            if (n3Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binder");
                n3Var = null;
            }
            RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForLayoutPosition = n3Var.f3584g.findViewHolderForLayoutPosition(this.paytmBalanceWidgetPosition);
            if (gMtmhHQFindViewHolderForLayoutPosition instanceof Xuk0Xw) {
                ((Xuk0Xw) gMtmhHQFindViewHolderForLayoutPosition).yiLiUsMh(true);
            }
            x0 x0Var2 = this.viewModel;
            if (x0Var2 != null) {
                x0Var2.ziEMq();
            }
        }
    }

    public final kotlinx.coroutines.IDClkQ0 zQo6G() {
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.job;
        if (iDClkQ0 != null) {
            return iDClkQ0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("job");
        return null;
    }

    public final void zYX19F2d() {
        androidx.lifecycle.ZKBAd zKBAdI79wcYC;
        x0 x0Var = this.viewModel;
        if (x0Var == null || (zKBAdI79wcYC = x0Var.i79wcYC()) == null) {
            return;
        }
        zKBAdI79wcYC.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.WFuYe7f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return c7.xpUQKT(this.njNibPNp, (List) obj);
            }
        }));
    }

    public final void zqnm7T(int subWalletType, int walletId, String issuerId) {
        String str = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_GENERIC_SUB_WALLET_DEEPLINK, "paytmmp://cash_wallet?featuretype=cash_ledger&tab=subwallet") + "&subWalletType=" + subWalletType + "&walletId=" + walletId;
        if (issuerId != null && issuerId.length() > 0) {
            str = str + "&issuerId=" + issuerId;
        }
        e(str);
    }

    public static final Unit aDAs2Wj(c7 c7Var, IGmZk iGmZk) {
        x0 x0Var;
        Object orNull = CollectionsKt.getOrNull(c7Var.sfWalletItemList, c7Var.addMoneyWidgetPosition);
        if (orNull instanceof AddMoneyItem) {
            V7Gka v7Gka = null;
            if (iGmZk == IGmZk.TO_GIFTVOUCHER && c7Var.tGEOvI2().length() != 0 && (x0Var = c7Var.viewModel) != null && x0Var.xh7Miikf(c7Var.tGEOvI2())) {
                x0 x0Var2 = c7Var.viewModel;
                String strValueOf = String.valueOf(x0Var2 != null ? Integer.valueOf(x0Var2.b1ka9()) : null);
                if (TextUtils.isEmpty(c7Var.enteredEditTextAmount)) {
                    String strIvfTYNl = c.eszJ2B0a.ivfTYNl(strValueOf);
                    if (strIvfTYNl == null) {
                        strIvfTYNl = pJAFbdR.GBF;
                    }
                    c7Var.enteredEditTextAmount = strIvfTYNl;
                }
            }
            ((AddMoneyItem) orNull).a(iGmZk);
            c7Var.sfWalletItemList.set(c7Var.addMoneyWidgetPosition, orNull);
            V7Gka v7Gka2 = c7Var.sfWalletLandingAdapter;
            if (v7Gka2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sfWalletLandingAdapter");
            } else {
                v7Gka = v7Gka2;
            }
            v7Gka.notifyModelChanged(c7Var.addMoneyWidgetPosition);
        }
        return Unit.INSTANCE;
    }

    @Override // com.paytmbank.walletnew.UHllT
    public void b(boolean isDefault) {
        this.isDefaultAmountChanged = isDefault;
    }

    @Override // com.paytmbank.walletnew.UHllT
    public void c(boolean firstTime) {
        this.isFirstTime = firstTime;
    }

    @Override // com.paytmbank.walletnew.UHllT
    public void f(String action) {
        androidx.databinding.JQAVH jqavhHE6Cgm;
        String str = this.kycState;
        x0 x0Var = this.viewModel;
        V5yw5Kcl.rjljd6i(this, "custom_event", action, null, str, (x0Var == null || (jqavhHE6Cgm = x0Var.hE6Cgm()) == null) ? null : (String) jqavhHE6Cgm.get(), GAConstants.SCREEN_NAME_WALLET_INTEROP, GAConstants.EVENT_CATEGORY_WALLET_INTEROP, null, 132, null);
    }

    public static final void o5jRF(AmCta amCta, c7 c7Var, android.view.View view) {
        String str;
        String str2;
        if (StringsKt.equals$default(amCta.getTitleKey(), "am_wallet_settings", false, 2, null)) {
            String title = amCta.getTitle();
            if (title == null) {
                str2 = "";
            } else {
                str2 = title;
            }
            V5yw5Kcl.qLLw0g(c7Var, "custom_event", GAConstants.SETTING_CLICKED, new ArrayList(), c7Var.kycState, str2, GAConstants.WALLET_HOME_SCREEN_NAME, null, 64, null);
        }
        if (StringsKt.equals$default(amCta.getTitleKey(), "am_wallet_help", false, 2, null)) {
            String title2 = amCta.getTitle();
            if (title2 == null) {
                str = "";
            } else {
                str = title2;
            }
            V5yw5Kcl.qLLw0g(c7Var, "custom_event", pJAFbdR.JZqhqcTfh, new ArrayList(), c7Var.kycState, str, GAConstants.WALLET_HOME_SCREEN_NAME, null, 64, null);
        }
        c7Var.e(amCta.getDeeplink());
    }

    @Override // com.paytmbank.walletnew.UHllT
    public void a(boolean isVisible) {
        this.isDynamicBannerVisible = isVisible;
    }

    @Override // com.paytmbank.walletnew.UHllT
    public void b(String amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        this.enteredEditTextAmount = amount;
    }

    @Override // com.paytmbank.walletnew.UHllT
    public void c(String coupon) {
        this.mSelectedCoupon = coupon;
    }

    public final void izL1tQ93(String limitMessage) {
        String str;
        String name;
        if (limitMessage.length() == 0) {
            limitMessage = getString(KOcix7AQ.am_limit_reached_default_message);
            Intrinsics.checkNotNullExpressionValue(limitMessage, "getString(...)");
        }
        p497q7.Lx1jI.gQqCm(requireContext(), limitMessage, true, false);
        String str2 = this.TAG;
        new Bv3FS();
        Method enclosingMethod = Bv3FS.class.getEnclosingMethod();
        if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
            str = "";
        } else {
            str = name;
        }
        HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str2, str, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), AKXHYEfN.hAMNZQzIxpLtR, "WALLET_LANDING", null, 32, null), limitMessage, "");
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        String str;
        androidx.lifecycle.AfGFIA afGFIAUahdTd;
        androidx.lifecycle.AfGFIA afGFIAUahdTd2;
        androidx.lifecycle.AfGFIA afGFIAUahdTd3;
        androidx.lifecycle.AfGFIA afGFIAUahdTd4;
        boolean z10;
        boolean z11;
        boolean z12;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        String string;
        Boolean boolValueOf3;
        String string2;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        super.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        boolean z13 = true;
        Boolean boolPRC4y = null;
        String str2 = "";
        if (arguments == null) {
            str = "";
        } else {
            if (arguments.containsKey(UtilsConstants.IS_OR_OFFER_FLOW_ENABLED)) {
                Bundle arguments2 = getArguments();
                if (arguments2 != null) {
                    boolValueOf5 = Boolean.valueOf(arguments2.getBoolean(UtilsConstants.IS_OR_OFFER_FLOW_ENABLED));
                } else {
                    boolValueOf5 = null;
                }
                Intrinsics.checkNotNull(boolValueOf5);
                this.isOrOfferEnabled = boolValueOf5.booleanValue();
            }
            if (arguments.containsKey(UtilsConstants.IS_MANUAL_PROMO_FLOW_ENABLED)) {
                Bundle arguments3 = getArguments();
                if (arguments3 != null) {
                    boolValueOf4 = Boolean.valueOf(arguments3.getBoolean(UtilsConstants.IS_MANUAL_PROMO_FLOW_ENABLED));
                } else {
                    boolValueOf4 = null;
                }
                Intrinsics.checkNotNull(boolValueOf4);
                this.isManualPromoAppMAnagerEnabled = boolValueOf4.booleanValue();
            }
            str = "take_to_pg_page";
            if (!arguments.containsKey("take_to_pg_page") || (string2 = arguments.getString("take_to_pg_page")) == null || !Latkr.eszJ2B0a.eLbhX59K(string2)) {
                str = "";
            } else {
                this.takeToPgPageItem.a(true);
            }
            if (arguments.containsKey(UtilsConstants.IS_CASA_ACCOUNT_EXIST)) {
                Bundle arguments4 = getArguments();
                if (arguments4 != null) {
                    boolValueOf3 = Boolean.valueOf(arguments4.getBoolean(UtilsConstants.IS_CASA_ACCOUNT_EXIST));
                } else {
                    boolValueOf3 = null;
                }
                Intrinsics.checkNotNull(boolValueOf3);
                this.isCasaAccountExist = boolValueOf3.booleanValue();
            }
            if (arguments.containsKey(UtilsConstants.CASA_ACCOUNT_TYPE)) {
                Bundle arguments5 = getArguments();
                if (arguments5 != null) {
                    string = arguments5.getString(UtilsConstants.CASA_ACCOUNT_TYPE);
                } else {
                    string = null;
                }
                this.casaAccountType = string;
            }
        }
        if (getArguments() != null) {
            Bundle arguments6 = getArguments();
            if (arguments6 != null) {
                boolValueOf = Boolean.valueOf(arguments6.containsKey(UtilsConstants.IS_FROM_THIRD_PARTY_APP));
            } else {
                boolValueOf = null;
            }
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                Bundle arguments7 = getArguments();
                if (arguments7 != null) {
                    boolValueOf2 = Boolean.valueOf(arguments7.getBoolean(UtilsConstants.IS_FROM_THIRD_PARTY_APP));
                } else {
                    boolValueOf2 = null;
                }
                Intrinsics.checkNotNull(boolValueOf2);
                this.isFromThirdPartyApp = boolValueOf2.booleanValue();
            }
        }
        x0 x0Var = this.viewModel;
        if (x0Var != null) {
            x0Var.nuVNgEgU(false);
        }
        x0 x0Var2 = this.viewModel;
        if (x0Var2 != null) {
            x0Var2.hLnhOuCL(this.isOrOfferEnabled);
        }
        x0 x0Var3 = this.viewModel;
        if (x0Var3 != null) {
            x0Var3.nMgzJAb(this.isManualPromoAppMAnagerEnabled);
        }
        mfomz4e(true);
        n3 n3Var = this.binder;
        if (n3Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
            n3Var = null;
        }
        n3Var.f3585h.setDisplayedChild(3);
        this.kycState = com.paytmbank.walletnew.utilitycommon.XbU7b.oZ7qYn();
        boolean zRJZoEBN = p497q7.Lx1jI.rJZoEBN(requireContext());
        this.isInternationalNumber = zRJZoEBN;
        if (zRJZoEBN) {
            str2 = GAConstants.INTERNATIONAL_USER;
        }
        UHllT.MY3jR.eszJ2B0a(this, UtilsConstants.EVENT_TYPE_OPEN_SCREEN, null, CollectionsKt.arrayListOf(str2, GAConstants.STORE_FRONT_PAGE, str), null, 10, null);
        Context context = getContext();
        if (context != null) {
            String strANB31q = p497q7.Lx1jI.aNB31q(requireContext());
            AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
            IAddMoneyListener addMoneyListener = companion.getAddMoneyListener();
            Intrinsics.checkNotNull(strANB31q);
            String stringfromGTM = addMoneyListener.getStringfromGTM(lLImZ.AxgIjPpX, strANB31q);
            if (stringfromGTM.length() > 0 && CJRWalletUtility.INSTANCE.isFeatureCompatibleWithMinVersion(stringfromGTM, strANB31q)) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.isSFPulseImpressionEnabledVersion = z10;
            if (this.takeToPgPageItem.a() && p497q7.Lx1jI.eGN7m5(context)) {
                String stringfromGTM2 = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_TAKE_TO_PG_ENABLED_VERSION, strANB31q);
                B56B0 b56b0 = this.takeToPgPageItem;
                if (stringfromGTM2.length() > 0 && CJRWalletUtility.INSTANCE.isFeatureCompatibleWithMinVersion(stringfromGTM2, strANB31q)) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                b56b0.c(z12);
                if (this.takeToPgPageItem.c()) {
                    yCg4C59z(this, new GrTvJ4t("Please wait", true), 0L, 2, null);
                }
            }
            String stringfromGTM3 = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_ADD_MONEY_NUMBER_CHECK_ENABLED_VERSION, strANB31q);
            if (stringfromGTM3.length() > 0 && CJRWalletUtility.INSTANCE.isFeatureCompatibleWithMinVersion(stringfromGTM3, strANB31q)) {
                z11 = true;
            } else {
                z11 = false;
            }
            this.isNumberCheckEnabled = z11;
            String stringfromGTM4 = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.WALLET_AUTO_ADD_MONEY_CTA_ENABLED, AddMoneyConstants.WALLET_COMPLIANCE_DEFAULT_VERSION);
            if (stringfromGTM4.length() <= 0 || !CJRWalletUtility.INSTANCE.isFeatureCompatibleWithMinVersion(stringfromGTM4, strANB31q)) {
                z13 = false;
            }
            this.isAutoAddMoneyCTAEnabled = z13;
        }
        dxmdhl6();
        vxViW();
        eYV4OT();
        ofGNXQ6U();
        x0 x0Var4 = this.viewModel;
        if (x0Var4 != null) {
            boolPRC4y = x0Var4.pRC4y();
        }
        Intrinsics.checkNotNull(boolPRC4y);
        if (boolPRC4y.booleanValue()) {
            nZA6mbkU();
            bPMWP();
        }
        if (getActivity() != null && (requireActivity() instanceof AddMoneyNewActivity)) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.paytmbank.walletnew.walletlanding.view.AddMoneyNewActivity");
            AddMoneyNewActivity addMoneyNewActivity = (AddMoneyNewActivity) fragmentActivityRequireActivity;
            this.cachedFreezeCode = addMoneyNewActivity.getCachedFreezeCode();
            this.cachedUserState = addMoneyNewActivity.getCachedUserState();
            this.cachedFreezeStatus = addMoneyNewActivity.getCachedFreezeStatus();
            this.cachedKycStatus = addMoneyNewActivity.getCachedKycStatus();
        }
        qD9SsQx();
        cHqesYC();
        rVUZ0kT();
        fqMRXWn();
        k3ZBqHt3();
        if (this.isVpaFeatureEnabled) {
            m8HD8Uh();
        }
        x0 x0Var5 = this.viewModel;
        if (x0Var5 != null) {
            x0Var5.o8XBpFs(getActivity());
        }
        x0 x0Var6 = this.viewModel;
        if (x0Var6 != null) {
            x0Var6.ytuWpJ(false);
        }
        qOG2riO();
        if (com.paytmbank.walletnew.utilitycommon.XbU7b.zPJpxWz()) {
            x0 x0Var7 = this.viewModel;
            if (x0Var7 != null && (afGFIAUahdTd4 = x0Var7.uahdTd()) != null) {
                afGFIAUahdTd4.setValue(IGmZk.TO_GIFTVOUCHER);
                return;
            }
            return;
        }
        if (!oXxpXY() && getContext() != null) {
            String stringfromGTM5 = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.DEFAULT_OPTION_ADD_MONEY);
            if (Intrinsics.areEqual(stringfromGTM5, p497q7.SFMiYa.TO_WALLET_SOURCE)) {
                x0 x0Var8 = this.viewModel;
                if (x0Var8 != null && (afGFIAUahdTd3 = x0Var8.uahdTd()) != null) {
                    afGFIAUahdTd3.setValue(IGmZk.TO_WALLET);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(stringfromGTM5, "TO_GIFTVOUCHER")) {
                x0 x0Var9 = this.viewModel;
                if (x0Var9 != null && (afGFIAUahdTd2 = x0Var9.uahdTd()) != null) {
                    afGFIAUahdTd2.setValue(IGmZk.TO_GIFTVOUCHER);
                    return;
                }
                return;
            }
            x0 x0Var10 = this.viewModel;
            if (x0Var10 != null && (afGFIAUahdTd = x0Var10.uahdTd()) != null) {
                afGFIAUahdTd.setValue(IGmZk.TO_WALLET);
            }
        }
    }

    @Override // com.paytmbank.walletnew.UHllT
    public void a(String promoCode) {
        this.mPromoCode = promoCode;
    }

    public final void a(int visibility) {
        n3 n3Var = this.binder;
        n3 n3Var2 = null;
        if (n3Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
            n3Var = null;
        }
        n3Var.f3587j.animate().alpha(0.0f).setDuration(10L).setListener(new SFMiYa(visibility));
        n3 n3Var3 = this.binder;
        if (n3Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binder");
        } else {
            n3Var2 = n3Var3;
        }
        n3Var2.f3593p.animate().alpha(0.0f).setDuration(10L).setListener(new U080F(visibility));
    }

    @Override // com.paytmbank.walletnew.UHllT
    /* JADX INFO: renamed from: d, reason: from getter */
    public boolean getIsSFPulseImpressionEnabledVersion() {
        return this.isSFPulseImpressionEnabledVersion;
    }

    @Override // com.paytmbank.walletnew.UHllT
    public void e(String deeplink) {
        FragmentActivity activity = getActivity();
        if (activity == null || deeplink == null) {
            return;
        }
        AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().checkDeepLinking(activity, deeplink);
    }

    public final void m8HD8Uh() {
    }

    public static final void eeNMl(DialogInterface dialogInterface, int i10) {
    }
}

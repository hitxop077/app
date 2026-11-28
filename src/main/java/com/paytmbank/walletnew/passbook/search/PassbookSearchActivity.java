package com.paytmbank.walletnew.passbook.search;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.webkit.URLUtil;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.PGzD6265;
import androidx.viewpager.widget.ViewPager;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.ANa7XE;
import com.paytmbank.walletnew.AZpXlk8;
import com.paytmbank.walletnew.AuAu3wwL;
import com.paytmbank.walletnew.BZKpDF;
import com.paytmbank.walletnew.BdD6v;
import com.paytmbank.walletnew.CxQyMX;
import com.paytmbank.walletnew.F2eIDhA8;
import com.paytmbank.walletnew.FgkUs1;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.HQRREN;
import com.paytmbank.walletnew.HTkVBZ3;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.IWl30kg;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.KsLopZ;
import com.paytmbank.walletnew.Kuh1mAB7;
import com.paytmbank.walletnew.LU53BLP;
import com.paytmbank.walletnew.LiQxZ8;
import com.paytmbank.walletnew.LzJQZf;
import com.paytmbank.walletnew.MwFCYRl;
import com.paytmbank.walletnew.NaInibRC;
import com.paytmbank.walletnew.OSWQdga;
import com.paytmbank.walletnew.PIpdEzP;
import com.paytmbank.walletnew.QpOuCt;
import com.paytmbank.walletnew.R4Fn7SA;
import com.paytmbank.walletnew.SKLHgO6;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.VxC6IxVA;
import com.paytmbank.walletnew.Xn3EJLX;
import com.paytmbank.walletnew.XrElQq;
import com.paytmbank.walletnew.Y1YjOjK6;
import com.paytmbank.walletnew.ZT9LCB5;
import com.paytmbank.walletnew.coreModel.PBPGTokenList;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.base.BaseActivity;
import com.paytmbank.walletnew.passbook.beans.PBCJRLedgerV2;
import com.paytmbank.walletnew.passbook.beans.PBCJRTransaction;
import com.paytmbank.walletnew.passbook.search.PassbookSearchActivity;
import com.paytmbank.walletnew.passbook.subWallet.IJRAddMoneyHelperListener;
import com.paytmbank.walletnew.passbook.subWallet.PassbookSubwalletActivity;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.passbook.utility.CustomToggleButton;
import com.paytmbank.walletnew.passbook.utility.PassbookType;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.WalletEncryptedResult;
import com.paytmbank.walletnew.utilitycommon.WalletNetworkDataEncryption;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import com.paytmbank.walletnew.walletforMT.WalletAPIConstant;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.crypto.NoSuchPaddingException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.widgets.CJRHorizontalListView;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.database.PaytmDbTables$EventLogColumns;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000â\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 ¿\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u0010\u0012\f\u0012\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00060\u00042\u00020\u00072\u00020\b:\u0002À\u0002B\u0007¢\u0006\u0004\b\t\u0010\nJ3\u0010\u0013\u001a\u00020\u00122\u000e\u0010\r\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\nJ\u000f\u0010\u001a\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\nJ\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001e\u0010\nJ+\u0010\"\u001a\u00020\u00122\u001a\u0010!\u001a\u0016\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001fj\n\u0012\u0002\b\u0003\u0012\u0002\b\u0003` H\u0002¢\u0006\u0004\b\"\u0010#J!\u0010'\u001a\u00020\u00122\b\u0010!\u001a\u0004\u0018\u00010$2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J!\u0010*\u001a\u00020\u00122\b\u0010!\u001a\u0004\u0018\u00010)2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b*\u0010+J3\u00100\u001a\u00020\u00122\u001a\u0010/\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010-0,j\n\u0012\u0006\u0012\u0004\u0018\u00010-`.2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0012H\u0002¢\u0006\u0004\b2\u0010\nJ\u0017\u00105\u001a\u00020\u00122\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J-\u0010:\u001a\u00020\u00122\b\u00107\u001a\u0004\u0018\u00010\u000e2\b\u00108\u001a\u0004\u0018\u00010\u00102\b\u00109\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b:\u0010;J\u0019\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010<\u001a\u00020\u000eH\u0002¢\u0006\u0004\b>\u0010?J\u0019\u0010@\u001a\u0004\u0018\u00010=2\u0006\u0010<\u001a\u00020\u000eH\u0002¢\u0006\u0004\b@\u0010?J\u000f\u0010A\u001a\u00020\u0012H\u0002¢\u0006\u0004\bA\u0010\nJ\u0017\u0010C\u001a\u00020\u00122\u0006\u0010B\u001a\u00020\u000eH\u0002¢\u0006\u0004\bC\u0010\u001dJ\u000f\u0010D\u001a\u00020\u0012H\u0002¢\u0006\u0004\bD\u0010\nJ\u000f\u0010E\u001a\u00020\u0012H\u0002¢\u0006\u0004\bE\u0010\nJ\u000f\u0010F\u001a\u00020\u0012H\u0002¢\u0006\u0004\bF\u0010\nJ\u0017\u0010G\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u000eH\u0002¢\u0006\u0004\bG\u0010\u001dJ\u0019\u0010J\u001a\u00020\u00122\b\u0010I\u001a\u0004\u0018\u00010HH\u0014¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\u0012H\u0014¢\u0006\u0004\bL\u0010\nJ\u000f\u0010M\u001a\u00020\u0012H\u0014¢\u0006\u0004\bM\u0010\nJ\u0017\u0010P\u001a\u00020\u00122\u0006\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020%H\u0016¢\u0006\u0004\bR\u0010SJ\u001f\u0010U\u001a\u00020\u00122\u000e\u0010T\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H\u0016¢\u0006\u0004\bU\u0010VJ3\u0010Y\u001a\u00020\u00122\b\u0010W\u001a\u0004\u0018\u00010\u000e2\u001a\u0010X\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010-0,j\n\u0012\u0006\u0012\u0004\u0018\u00010-`.¢\u0006\u0004\bY\u0010ZJ\r\u0010[\u001a\u00020\u0012¢\u0006\u0004\b[\u0010\nJ\r\u0010\\\u001a\u00020N¢\u0006\u0004\b\\\u0010]J\u0017\u0010`\u001a\u00020\u00122\u0006\u0010_\u001a\u00020^H\u0016¢\u0006\u0004\b`\u0010aJ\u0017\u0010d\u001a\u00020%2\u0006\u0010c\u001a\u00020bH\u0016¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020\u0012H\u0014¢\u0006\u0004\bf\u0010\nJ\u001d\u0010j\u001a\u00020\u00122\u000e\u0010i\u001a\n\u0018\u00010gj\u0004\u0018\u0001`h¢\u0006\u0004\bj\u0010kJ)\u0010n\u001a\u00020\u00122\u0006\u0010l\u001a\u00020N2\u0006\u0010m\u001a\u00020N2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\bn\u0010oJ\u0017\u0010p\u001a\u00020%2\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\bp\u0010qJ\u0015\u0010s\u001a\u00020\u00122\u0006\u0010r\u001a\u00020N¢\u0006\u0004\bs\u0010QJ\u0015\u0010t\u001a\u00020\u00122\u0006\u0010B\u001a\u00020\u000e¢\u0006\u0004\bt\u0010\u001dJ\u0017\u0010v\u001a\u00020\u00122\u0006\u0010u\u001a\u00020\u000eH\u0016¢\u0006\u0004\bv\u0010\u001dJ\u0017\u0010x\u001a\u00020\u00122\u0006\u0010w\u001a\u00020\u000eH\u0016¢\u0006\u0004\bx\u0010\u001dJ\u000f\u0010y\u001a\u00020\u0012H\u0016¢\u0006\u0004\by\u0010\nJ\u000f\u0010z\u001a\u00020\u0012H\u0016¢\u0006\u0004\bz\u0010\nJ\u000f\u0010{\u001a\u00020\u0012H\u0004¢\u0006\u0004\b{\u0010\nJ\u000f\u0010|\u001a\u00020\u0012H\u0004¢\u0006\u0004\b|\u0010\nJ\u000f\u0010}\u001a\u00020\u0012H\u0016¢\u0006\u0004\b}\u0010\nJ\r\u0010~\u001a\u00020\u0012¢\u0006\u0004\b~\u0010\nJ\u0017\u0010\u007f\u001a\u00020%2\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b\u007f\u0010qJ\u001c\u0010\u0082\u0001\u001a\u00020\u00122\n\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u0001¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u000f\u0010\u0084\u0001\u001a\u00020\u0012¢\u0006\u0005\b\u0084\u0001\u0010\nJ\u000f\u0010\u0085\u0001\u001a\u00020\u0012¢\u0006\u0005\b\u0085\u0001\u0010\nJ\u000f\u0010\u0086\u0001\u001a\u00020\u0012¢\u0006\u0005\b\u0086\u0001\u0010\nJ'\u0010\u008a\u0001\u001a\u00020\u00122\n\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u00012\t\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u000e¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001c\u0010\u008e\u0001\u001a\u00020\u00122\b\u0010\u008d\u0001\u001a\u00030\u008c\u0001H\u0016¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J4\u0010\u0090\u0001\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010-\u0018\u00010,j\f\u0012\u0006\u0012\u0004\u0018\u00010-\u0018\u0001`.2\b\u0010W\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J5\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u000e2\t\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u000e2\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u000e2\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0011\u0010\u0097\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u0097\u0001\u0010\nJ\u001c\u0010\u0099\u0001\u001a\u00020\u00122\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0005\b\u0099\u0001\u0010\u001dJ\u0011\u0010\u009a\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u009a\u0001\u0010\nJ1\u0010\u009c\u0001\u001a\u00020\u00122\b\u00107\u001a\u0004\u0018\u00010\u000e2\b\u00108\u001a\u0004\u0018\u00010\u00102\t\u0010\u009b\u0001\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u001e\u0010 \u0001\u001a\u00020\u00122\n\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u009e\u0001H\u0016¢\u0006\u0006\b \u0001\u0010¡\u0001J\u001e\u0010¢\u0001\u001a\u00020\u00122\n\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u009e\u0001H\u0016¢\u0006\u0006\b¢\u0001\u0010¡\u0001J\u0011\u0010£\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b£\u0001\u0010\nJ\u001b\u0010\u008a\u0001\u001a\u00020\u00122\u0007\u0010¤\u0001\u001a\u00020%H\u0016¢\u0006\u0006\b\u008a\u0001\u0010¥\u0001J\u0011\u0010¦\u0001\u001a\u00020%H\u0016¢\u0006\u0005\b¦\u0001\u0010SJ\u001c\u0010¨\u0001\u001a\u00020\u00122\t\u0010§\u0001\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0005\b¨\u0001\u0010\u001dJ\u001a\u0010©\u0001\u001a\u00020\u00122\t\u0010§\u0001\u001a\u0004\u0018\u00010\u000e¢\u0006\u0005\b©\u0001\u0010\u001dJ>\u0010®\u0001\u001a\u00020\u00122\u0007\u0010ª\u0001\u001a\u00020N2\u000f\u0010«\u0001\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00062\u0010\u0010w\u001a\f\u0018\u00010¬\u0001j\u0005\u0018\u0001`\u00ad\u0001H\u0016¢\u0006\u0006\b®\u0001\u0010¯\u0001R\u001c\u0010³\u0001\u001a\u0005\u0018\u00010°\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001Re\u0010¶\u0001\u001aN\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0018\u0012\u0016\u0012\u0006\u0012\u0004\u0018\u00010-0,j\n\u0012\u0006\u0012\u0004\u0018\u00010-`.\u0018\u00010\u001fj&\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0018\u0012\u0016\u0012\u0006\u0012\u0004\u0018\u00010-0,j\n\u0012\u0006\u0012\u0004\u0018\u00010-`.\u0018\u0001` 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R\u001a\u0010»\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b~\u0010º\u0001R2\u0010\u009f\u0001\u001a\u001c\u0012\u0007\u0012\u0005\u0018\u00010\u009e\u0001\u0018\u00010,j\r\u0012\u0007\u0012\u0005\u0018\u00010\u009e\u0001\u0018\u0001`.8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bD\u0010¼\u0001R\u001c\u0010À\u0001\u001a\u0005\u0018\u00010½\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u001c\u0010Ä\u0001\u001a\u0005\u0018\u00010Á\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R\u0019\u0010Ç\u0001\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u0018\u0010¤\u0001\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bE\u0010È\u0001R\u0019\u0010Ê\u0001\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010È\u0001R\u0019\u0010Ì\u0001\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010È\u0001R\u0019\u0010Î\u0001\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010È\u0001R\u0018\u0010Ï\u0001\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b2\u0010È\u0001R\u001c\u0010Ó\u0001\u001a\u0005\u0018\u00010Ð\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R1\u0010Ô\u0001\u001a\u001a\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u001fj\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u0001` 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010µ\u0001R\u001b\u0010×\u0001\u001a\u0005\u0018\u00010Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bF\u0010Ö\u0001R\u001c\u0010Û\u0001\u001a\u0005\u0018\u00010Ø\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010Ú\u0001R#\u0010à\u0001\u001a\f\u0018\u00010Ü\u0001j\u0005\u0018\u0001`Ý\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0001\u0010ß\u0001R\u001c\u0010â\u0001\u001a\u0005\u0018\u00010Ð\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0001\u0010Ò\u0001R\u001b\u0010å\u0001\u001a\u0005\u0018\u00010ã\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0017\u0010ä\u0001R\u0019\u0010ç\u0001\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bæ\u0001\u0010Æ\u0001R\u0019\u0010é\u0001\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0001\u0010Æ\u0001R\u001c\u0010í\u0001\u001a\u0005\u0018\u00010ê\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0001\u0010ì\u0001R\u001b\u0010î\u0001\u001a\u0005\u0018\u00010Ø\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b5\u0010Ú\u0001R\u001b\u0010ï\u0001\u001a\u0005\u0018\u00010Ø\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bj\u0010Ú\u0001R\u001c\u0010ð\u0001\u001a\u0005\u0018\u00010Ø\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010Ú\u0001R\u001c\u0010ò\u0001\u001a\u0005\u0018\u00010Ø\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0001\u0010Ú\u0001R\u001c\u0010ô\u0001\u001a\u0005\u0018\u00010Ø\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bó\u0001\u0010Ú\u0001R\u001b\u0010õ\u0001\u001a\u0005\u0018\u00010Ø\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0013\u0010Ú\u0001R\u001b\u0010ö\u0001\u001a\u0005\u0018\u00010Ø\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b*\u0010Ú\u0001R\u001c\u0010ø\u0001\u001a\u0005\u0018\u00010Ø\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010Ú\u0001R/\u0010û\u0001\u001a\u0018\u0012\u0005\u0012\u00030ù\u0001\u0018\u00010,j\u000b\u0012\u0005\u0012\u00030ù\u0001\u0018\u0001`.8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bú\u0001\u0010¼\u0001R\u001c\u0010þ\u0001\u001a\u0005\u0018\u00010ù\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bü\u0001\u0010ý\u0001R\u001c\u0010\u0080\u0002\u001a\u0005\u0018\u00010ù\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÿ\u0001\u0010ý\u0001R\u001c\u0010\u0082\u0002\u001a\u0005\u0018\u00010ù\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0002\u0010ý\u0001R\u001c\u0010\u0084\u0002\u001a\u0005\u0018\u00010ù\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0002\u0010ý\u0001R\u001b\u0010\u0085\u0002\u001a\u0005\u0018\u00010ù\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b'\u0010ý\u0001R\u001c\u0010\u0087\u0002\u001a\u0005\u0018\u00010ù\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0002\u0010ý\u0001R\u001b\u0010\u0088\u0002\u001a\u0005\u0018\u00010Ø\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bY\u0010Ú\u0001R\u001b\u0010\u0089\u0002\u001a\u0005\u0018\u00010ù\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b0\u0010ý\u0001R\u001c\u0010\u008b\u0002\u001a\u0005\u0018\u00010ù\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0002\u0010ý\u0001R\u001c\u0010\u008d\u0002\u001a\u0005\u0018\u00010ù\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0002\u0010ý\u0001R\u001b\u0010\u008e\u0002\u001a\u0005\u0018\u00010ù\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\"\u0010ý\u0001R3\u0010\u0090\u0002\u001a\u001c\u0012\u0007\u0012\u0005\u0018\u00010ù\u0001\u0018\u00010,j\r\u0012\u0007\u0012\u0005\u0018\u00010ù\u0001\u0018\u0001`.8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0002\u0010¼\u0001R\u001c\u0010\u0094\u0002\u001a\u0005\u0018\u00010\u0091\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0002\u0010\u0093\u0002R\u0019\u0010\u0096\u0002\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0002\u0010È\u0001R\u0019\u0010\u0098\u0002\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0002\u0010Æ\u0001R\u0017\u0010\u009b\u0002\u001a\u00030\u0099\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b:\u0010\u009a\u0002R\u001b\u0010\u009e\u0002\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0002\u0010\u009d\u0002R\u0019\u0010 \u0002\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0002\u0010È\u0001R\u001c\u0010¤\u0002\u001a\u0005\u0018\u00010¡\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0002\u0010£\u0002R\u0019\u0010¦\u0002\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0002\u0010È\u0001R,\u0010®\u0002\u001a\u0005\u0018\u00010§\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¨\u0002\u0010©\u0002\u001a\u0006\bª\u0002\u0010«\u0002\"\u0006\b¬\u0002\u0010\u00ad\u0002R\u001c\u0010²\u0002\u001a\u0005\u0018\u00010¯\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0002\u0010±\u0002R\u001c\u0010´\u0002\u001a\u0005\u0018\u00010ã\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0002\u0010ä\u0001R+\u0010·\u0002\u001a\u0016\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001fj\n\u0012\u0002\b\u0003\u0012\u0002\b\u0003` 8BX\u0082\u0004¢\u0006\b\u001a\u0006\bµ\u0002\u0010¶\u0002R\u0019\u0010º\u0002\u001a\u0004\u0018\u00010=8BX\u0082\u0004¢\u0006\b\u001a\u0006\b¸\u0002\u0010¹\u0002R\u0019\u0010¼\u0002\u001a\u0004\u0018\u00010=8BX\u0082\u0004¢\u0006\b\u001a\u0006\b»\u0002\u0010¹\u0002R\u0017\u0010¾\u0002\u001a\u00020\u00128BX\u0082\u0004¢\u0006\b\u001a\u0006\b´\u0001\u0010½\u0002¨\u0006Á\u0002"}, d2 = {"Lcom/paytmbank/walletnew/passbook/search/PassbookSearchActivity;", "Lcom/paytmbank/walletnew/passbook/base/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lcom/paytmbank/walletnew/passbook/subWallet/IJRAddMoneyHelperListener;", "Lcom/paytmbank/walletnew/HQRREN;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "Lcom/paytmbank/walletnew/SKLHgO6;", "Lcom/paytmbank/walletnew/BZKpDF;", "<init>", "()V", "Lcom/paytmbank/walletnew/coreModel/PBPGTokenList;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRPGTokenList;", "tokenList", "", "mPostUrl", "Lorg/json/JSONObject;", "mPostJson", "", "tEbMphw", "(Lcom/paytmbank/walletnew/coreModel/PBPGTokenList;Ljava/lang/String;Lorg/json/JSONObject;)V", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "nhkrxQ", "(Landroid/content/Intent;)V", "E", "pShAnnp", "filterName", "v8p4FNN", "(Ljava/lang/String;)V", "h", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "ledger", "utI2b6", "(Ljava/util/LinkedHashMap;)V", "Lcom/paytmbank/walletnew/QpOuCt;", "", "isappendtolist", "xDFeab8G", "(Lcom/paytmbank/walletnew/QpOuCt;Z)V", "Lcom/paytmbank/walletnew/passbook/beans/PBCJRLedgerV2;", "vzUOf", "(Lcom/paytmbank/walletnew/passbook/beans/PBCJRLedgerV2;Z)V", "Ljava/util/ArrayList;", "Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;", "Lkotlin/collections/ArrayList;", "transactionList", "iKLSkMU1", "(Ljava/util/ArrayList;Z)V", "xnFvJEz", "Landroid/view/Menu;", "menu", "c7YX1WU9", "(Landroid/view/Menu;)V", "url", "jsonObject", "walletSsoToken", "pLwVUFgf", "(Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;)V", "textType", "Lorg/json/JSONArray;", "e6J7pX", "(Ljava/lang/String;)Lorg/json/JSONArray;", "t6vEnjR", "jbJcSKo", "keyword", "dJso1", "fdmP9GD", "i2VlO", "ytgMq", "jMJwZ", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "", "visibility", "uYRSwDm", "(I)V", "qLLw0g", "()Z", "dataModel", "onResponse", "(Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;)V", "tab", "tabrowlist", "qfNLGfG", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "nQhc4EwB", "aYNvW", "()I", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "Landroid/view/MenuItem;", TooltipItemAddressModel.TYPE_ITEM, "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onDestroy", "Lcom/paytmbank/walletnew/ANa7XE;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRLedgerResponse;", "ledgerResponse", "unpHX", "(Lcom/paytmbank/walletnew/ANa7XE;)V", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "onActivityResult", "(IILandroid/content/Intent;)V", "onPrepareOptionsMenu", "(Landroid/view/Menu;)Z", "startlimit", "fuOP47Cb", "d2pAT", "appliedPromoCode", "onAddMoneyVerifyResponse", AddMoneyConstants.THIRD_PARTY_ERROR, "onAddMoneyInvalidAmountEntered", "onAddMoneyRequestStart", "onAddMoneyRequestComplete", "d", "u", "onBackPressed", "xINpNt2d", "onCreateOptionsMenu", "Lcom/paytmbank/walletnew/MwFCYRl;", "request", "jac3rpKK", "(Lcom/paytmbank/walletnew/MwFCYRl;)V", "sRtu3PUY", "showSessionTimeoutAlert", "l", "Landroid/content/Context;", "context", "message", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Landroid/content/Context;Ljava/lang/String;)V", "", "title", "setTitle", "(Ljava/lang/CharSequence;)V", "bJd1xA", "(Ljava/lang/String;)Ljava/util/ArrayList;", "fromFormat", "toFormat", PaytmDbTables$EventLogColumns.COLUMN_TIME, "osx7Pl0E", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "vjNfR5j", "date", "c", "n", "PBCJRTransaction", "f6F84m", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;)V", "Lcom/paytmbank/walletnew/Kuh1mAB7;", "notifierList", "kD6QDVn", "(Lcom/paytmbank/walletnew/Kuh1mAB7;)V", "smw6jwGK", "f4bPf", "mIsLoadingMoreTxns", "(Z)V", "mWpOmnr5", "amount", "b", "v5dmPkk", "statusCode", "model", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletNetworkCustomError;", "onErrorResponse", "(ILcom/paytmbank/networkmodule/model/PBNetworkDataModel;Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "Landroidx/viewpager/widget/ViewPager;", "njNibPNp", "Landroidx/viewpager/widget/ViewPager;", "pager", "vo5p9AUA", "Ljava/util/LinkedHashMap;", "transactioncategorymapList", "gmzPK", "Lorg/json/JSONObject;", "zYD7SXW6", "Ljava/lang/String;", "mWalletUrl", "Ljava/util/ArrayList;", "Ljava/util/concurrent/ExecutorService;", "vskcqLTQ", "Ljava/util/concurrent/ExecutorService;", "executorService", "Landroid/app/Dialog;", "pz7TsV", "Landroid/app/Dialog;", "mProgressDialogModalButton", "dNE3s", "I", "mStartLimit", "Z", "zigsCJW", "mReloadBalance", "ca3iT", "mHasRecalledLoadLedger", "bBHqyf", "mShouldPostButtonClick", "mISearchActivity", "Landroid/widget/RelativeLayout;", "cOkM2", "Landroid/widget/RelativeLayout;", "passbookLayout", "transactioncategorymapListOffline", "Landroid/widget/LinearLayout;", "Landroid/widget/LinearLayout;", "passbookSearch", "Lcom/paytmbank/walletnew/passbook/utility/CustomToggleButton;", "lw3QOa", "Lcom/paytmbank/walletnew/passbook/utility/CustomToggleButton;", "mFilterPaytmcashBack", "Lnet/one97/paytm/common/widgets/CJRHorizontalListView;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRHorizontalListView;", "qLTwSRg", "Lnet/one97/paytm/common/widgets/CJRHorizontalListView;", "mListViewFilteredBy", "kEFka3", "mListViewFilterContainer", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "tvNoData", "gzG2nSGx", "mGridUnit", "aunfN", "mWidgetPadding", "Lcom/paytmbank/walletnew/ZT9LCB5;", "lxTJQA", "Lcom/paytmbank/walletnew/ZT9LCB5;", "mFilteredListAdapter", "mFilterSentToBank", "mFilterRefund", "mFilterCashSent", "egwiL", "mFilterPaidForOrder", "hPPIn", "mFilterCashReceived", "mFilterFailed", "mFilterPending", "tsE7SX", "mFilterSuccesfull", "Lcom/paytmbank/walletnew/LU53BLP;", "rNBr2J6", "mFilterList", "gWHlGdCk", "Lcom/paytmbank/walletnew/LU53BLP;", "mFilterPaytmcashBackFilter", "mmRtg", "mFilterSentToBankFilter", "iAc5tE", "mFilterRefundFilter", "jjhZYMmG", "mFilterCashSentFilter", "mFilterPaidForOrderFilter", "kTQyJgB", "mFilterCashReceivedFilter", "mFilterMoneyAdded", "mFilterMoneyAddedFilter", "pl7gz", "mFilterFailedFilter", "dUMDR3", "mFilterPendingFilter", "mFilterSuccesfullFilter", "qIFPdAS", "mSelectedFilterList", "Landroid/widget/Button;", "rIHX3", "Landroid/widget/Button;", "mSearchButton", "rVVCuD", "isAllDataReceived", "jG3Kcwxd", "mSubWalletType", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "mCheckedChangeListener", "x7Pg0Y", "Landroid/view/MenuItem;", "mSearchMenuItem", "lMYBjm1Z", "isSearchNeeded", "Landroidx/appcompat/widget/SearchView;", "fhDfH", "Landroidx/appcompat/widget/SearchView;", "mSearchView", "xKNXp", "mIsSearchIconVisible", "Landroid/app/ProgressDialog;", "w8CBmK", "Landroid/app/ProgressDialog;", "getMProgressDialog", "()Landroid/app/ProgressDialog;", "setMProgressDialog", "(Landroid/app/ProgressDialog;)V", "mProgressDialog", "Landroidx/appcompat/widget/Toolbar;", "yTL1Gt", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "cYUiV", ViewHolderFactory.TYPE_TEXT_HEADER, "cVesuPTl", "()Ljava/util/LinkedHashMap;", "offlinePassbookData", "z8FYmQ", "()Lorg/json/JSONArray;", "txnMsg", "ldrPnFf5", "txnType", "()Lkotlin/Unit;", "walletSSotoken", "v89owQ", "MY3jR", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PassbookSearchActivity extends BaseActivity implements View.OnClickListener, IJRAddMoneyHelperListener, HQRREN, SKLHgO6, BZKpDF {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public int mWidgetPadding;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public boolean mShouldPostButtonClick;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public CustomToggleButton mFilterSentToBank;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public RelativeLayout passbookLayout;

    /* JADX INFO: renamed from: cYUiV, reason: from kotlin metadata */
    public TextView heading;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public boolean mHasRecalledLoadLedger;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public int mStartLimit;

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public LU53BLP mFilterPendingFilter;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public CustomToggleButton mFilterPaidForOrder;

    /* JADX INFO: renamed from: fhDfH, reason: from kotlin metadata */
    public SearchView mSearchView;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public LU53BLP mFilterPaytmcashBackFilter;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public JSONObject mPostJson;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public int mGridUnit;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public CustomToggleButton mFilterCashReceived;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean mIsLoadingMoreTxns;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public LU53BLP mFilterRefundFilter;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public LU53BLP mFilterMoneyAddedFilter;

    /* JADX INFO: renamed from: jG3Kcwxd, reason: from kotlin metadata */
    public int mSubWalletType;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public CustomToggleButton mFilterCashSent;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public LU53BLP mFilterCashSentFilter;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public RelativeLayout mListViewFilterContainer;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public LU53BLP mFilterCashReceivedFilter;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public CustomToggleButton mFilterPaytmcashBack;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public ZT9LCB5 mFilteredListAdapter;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public LU53BLP mFilterSentToBankFilter;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public TextView tvNoData;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public ViewPager pager;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public LU53BLP mFilterFailedFilter;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public Dialog mProgressDialogModalButton;

    /* JADX INFO: renamed from: qIFPdAS, reason: from kotlin metadata */
    public ArrayList mSelectedFilterList;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public CJRHorizontalListView mListViewFilteredBy;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public CustomToggleButton mFilterMoneyAdded;

    /* JADX INFO: renamed from: rIHX3, reason: from kotlin metadata */
    public Button mSearchButton;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public ArrayList mFilterList;

    /* JADX INFO: renamed from: rVVCuD, reason: from kotlin metadata */
    public boolean isAllDataReceived;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public LinkedHashMap transactioncategorymapListOffline;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public CustomToggleButton mFilterFailed;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public CustomToggleButton mFilterSuccesfull;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public CustomToggleButton mFilterRefund;

    /* JADX INFO: renamed from: utI2b6, reason: from kotlin metadata */
    public LU53BLP mFilterSuccesfullFilter;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public LinkedHashMap transactioncategorymapList;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public ExecutorService executorService;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public CustomToggleButton mFilterPending;

    /* JADX INFO: renamed from: w8CBmK, reason: from kotlin metadata */
    public ProgressDialog mProgressDialog;

    /* JADX INFO: renamed from: x7Pg0Y, reason: from kotlin metadata */
    public MenuItem mSearchMenuItem;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public LU53BLP mFilterPaidForOrderFilter;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String mWalletUrl;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public boolean mISearchActivity;

    /* JADX INFO: renamed from: yTL1Gt, reason: from kotlin metadata */
    public Toolbar toolbar;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public LinearLayout passbookSearch;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String mPostUrl;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public boolean mReloadBalance;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public ArrayList notifierList = new ArrayList();

    /* JADX INFO: renamed from: pLwVUFgf, reason: from kotlin metadata */
    public final CompoundButton.OnCheckedChangeListener mCheckedChangeListener = new LNd998w();

    /* JADX INFO: renamed from: lMYBjm1Z, reason: from kotlin metadata */
    public boolean isSearchNeeded = true;

    /* JADX INFO: renamed from: xKNXp, reason: from kotlin metadata */
    public boolean mIsSearchIconVisible = true;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements IWl30kg {
        public AAnYcst() {
        }

        @Override // com.paytmbank.walletnew.IWl30kg
        public void eszJ2B0a(LU53BLP filter) {
            Intrinsics.checkNotNullParameter(filter, "filter");
            View viewFindViewById = PassbookSearchActivity.this.findViewById(filter.zPJpxWz());
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            ((CustomToggleButton) viewFindViewById).setChecked(false);
            ArrayList arrayList = PassbookSearchActivity.this.mSelectedFilterList;
            if (arrayList != null) {
                arrayList.remove(filter);
            }
            TextView textView = PassbookSearchActivity.this.tvNoData;
            if (textView != null) {
                textView.setVisibility(8);
            }
            ArrayList arrayList2 = PassbookSearchActivity.this.mSelectedFilterList;
            if (arrayList2 == null || arrayList2.size() != 0) {
                RelativeLayout relativeLayout = PassbookSearchActivity.this.mListViewFilterContainer;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(0);
                }
            } else {
                RelativeLayout relativeLayout2 = PassbookSearchActivity.this.mListViewFilterContainer;
                if (relativeLayout2 != null) {
                    relativeLayout2.setVisibility(8);
                }
            }
            ZT9LCB5 zt9lcb5 = PassbookSearchActivity.this.mFilteredListAdapter;
            if (zt9lcb5 != null) {
                zt9lcb5.eszJ2B0a(PassbookSearchActivity.this.mSelectedFilterList);
            }
            ViewPager viewPager = PassbookSearchActivity.this.pager;
            if (viewPager == null || viewPager.getVisibility() != 0) {
                return;
            }
            PassbookSearchActivity.this.a(false);
            PassbookSearchActivity.this.fuOP47Cb(0);
            if (PassbookSearchActivity.this.mSelectedFilterList != null) {
                ArrayList arrayList3 = PassbookSearchActivity.this.mSelectedFilterList;
                Intrinsics.checkNotNull(arrayList3);
                if (arrayList3.size() > 0) {
                    PassbookSearchActivity passbookSearchActivity = PassbookSearchActivity.this;
                    SearchView searchView = passbookSearchActivity.mSearchView;
                    passbookSearchActivity.d2pAT(String.valueOf(searchView != null ? searchView.getQuery() : null));
                    return;
                }
            }
            LinearLayout linearLayout = PassbookSearchActivity.this.passbookSearch;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            ViewPager viewPager2 = PassbookSearchActivity.this.pager;
            if (viewPager2 != null) {
                viewPager2.setVisibility(8);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements CompoundButton.OnCheckedChangeListener {
        public LNd998w() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            Intrinsics.checkNotNullParameter(compoundButton, "compoundButton");
            int id2 = compoundButton.getId();
            if (id2 == IN53Wicu.btn_toggle_paytm_cashback) {
                if (z10) {
                    CustomToggleButton customToggleButton = PassbookSearchActivity.this.mFilterPaytmcashBack;
                    if (customToggleButton != null) {
                        customToggleButton.setTextColor(-1);
                    }
                    LU53BLP lu53blp = PassbookSearchActivity.this.mFilterPaytmcashBackFilter;
                    if (lu53blp != null) {
                        lu53blp.zDWsfFRp(true);
                    }
                    ArrayList arrayList = PassbookSearchActivity.this.mSelectedFilterList;
                    if (arrayList != null) {
                        arrayList.add(PassbookSearchActivity.this.mFilterPaytmcashBackFilter);
                    }
                    PassbookSearchActivity passbookSearchActivity = PassbookSearchActivity.this;
                    CustomToggleButton customToggleButton2 = passbookSearchActivity.mFilterPaytmcashBack;
                    passbookSearchActivity.v8p4FNN(String.valueOf(customToggleButton2 != null ? customToggleButton2.getText() : null));
                    CustomToggleButton customToggleButton3 = PassbookSearchActivity.this.mFilterPaytmcashBack;
                    if (customToggleButton3 != null) {
                        LU53BLP lu53blp2 = PassbookSearchActivity.this.mFilterPaytmcashBackFilter;
                        customToggleButton3.setTextOn((lu53blp2 != null ? lu53blp2.dUI84() : null));
                    }
                } else {
                    CustomToggleButton customToggleButton4 = PassbookSearchActivity.this.mFilterPaytmcashBack;
                    if (customToggleButton4 != null) {
                        customToggleButton4.setTextColor(SFMiYa.QR_KEY_BLACK);
                    }
                    LU53BLP lu53blp3 = PassbookSearchActivity.this.mFilterPaytmcashBackFilter;
                    if (lu53blp3 != null) {
                        lu53blp3.zDWsfFRp(false);
                    }
                    ArrayList arrayList2 = PassbookSearchActivity.this.mSelectedFilterList;
                    if (arrayList2 != null) {
                        arrayList2.remove(PassbookSearchActivity.this.mFilterPaytmcashBackFilter);
                    }
                    CustomToggleButton customToggleButton5 = PassbookSearchActivity.this.mFilterPaytmcashBack;
                    if (customToggleButton5 != null) {
                        LU53BLP lu53blp4 = PassbookSearchActivity.this.mFilterPaytmcashBackFilter;
                        customToggleButton5.setTextOff((lu53blp4 != null ? lu53blp4.dUI84() : null));
                    }
                }
                ArrayList arrayList3 = PassbookSearchActivity.this.mSelectedFilterList;
                if (arrayList3 == null || arrayList3.size() != 0) {
                    Button button = PassbookSearchActivity.this.mSearchButton;
                    if (button != null) {
                        button.setVisibility(0);
                    }
                    RelativeLayout relativeLayout = PassbookSearchActivity.this.mListViewFilterContainer;
                    if (relativeLayout != null) {
                        relativeLayout.setVisibility(0);
                    }
                } else {
                    Button button2 = PassbookSearchActivity.this.mSearchButton;
                    if (button2 != null) {
                        button2.setVisibility(8);
                    }
                    RelativeLayout relativeLayout2 = PassbookSearchActivity.this.mListViewFilterContainer;
                    if (relativeLayout2 != null) {
                        relativeLayout2.setVisibility(8);
                    }
                }
                ZT9LCB5 zt9lcb5 = PassbookSearchActivity.this.mFilteredListAdapter;
                if (zt9lcb5 != null) {
                    zt9lcb5.eszJ2B0a(PassbookSearchActivity.this.mSelectedFilterList);
                }
            } else if (id2 == IN53Wicu.btn_toggle_paytm_sent_to_bank) {
                if (z10) {
                    CustomToggleButton customToggleButton6 = PassbookSearchActivity.this.mFilterSentToBank;
                    if (customToggleButton6 != null) {
                        customToggleButton6.setTextColor(-1);
                    }
                    LU53BLP lu53blp5 = PassbookSearchActivity.this.mFilterSentToBankFilter;
                    if (lu53blp5 != null) {
                        lu53blp5.zDWsfFRp(true);
                    }
                    ArrayList arrayList4 = PassbookSearchActivity.this.mSelectedFilterList;
                    if (arrayList4 != null) {
                        arrayList4.add(PassbookSearchActivity.this.mFilterSentToBankFilter);
                    }
                    PassbookSearchActivity passbookSearchActivity2 = PassbookSearchActivity.this;
                    CustomToggleButton customToggleButton7 = passbookSearchActivity2.mFilterSentToBank;
                    passbookSearchActivity2.v8p4FNN(String.valueOf(customToggleButton7 != null ? customToggleButton7.getText() : null));
                    CustomToggleButton customToggleButton8 = PassbookSearchActivity.this.mFilterSentToBank;
                    if (customToggleButton8 != null) {
                        LU53BLP lu53blp6 = PassbookSearchActivity.this.mFilterSentToBankFilter;
                        customToggleButton8.setTextOn((lu53blp6 != null ? lu53blp6.dUI84() : null));
                    }
                } else {
                    CustomToggleButton customToggleButton9 = PassbookSearchActivity.this.mFilterSentToBank;
                    if (customToggleButton9 != null) {
                        customToggleButton9.setTextColor(SFMiYa.QR_KEY_BLACK);
                    }
                    LU53BLP lu53blp7 = PassbookSearchActivity.this.mFilterSentToBankFilter;
                    if (lu53blp7 != null) {
                        lu53blp7.zDWsfFRp(false);
                    }
                    ArrayList arrayList5 = PassbookSearchActivity.this.mSelectedFilterList;
                    if (arrayList5 != null) {
                        arrayList5.remove(PassbookSearchActivity.this.mFilterSentToBankFilter);
                    }
                    CustomToggleButton customToggleButton10 = PassbookSearchActivity.this.mFilterSentToBank;
                    if (customToggleButton10 != null) {
                        LU53BLP lu53blp8 = PassbookSearchActivity.this.mFilterSentToBankFilter;
                        customToggleButton10.setTextOff((lu53blp8 != null ? lu53blp8.dUI84() : null));
                    }
                }
                ArrayList arrayList6 = PassbookSearchActivity.this.mSelectedFilterList;
                if (arrayList6 == null || arrayList6.size() != 0) {
                    Button button3 = PassbookSearchActivity.this.mSearchButton;
                    if (button3 != null) {
                        button3.setVisibility(0);
                    }
                    RelativeLayout relativeLayout3 = PassbookSearchActivity.this.mListViewFilterContainer;
                    if (relativeLayout3 != null) {
                        relativeLayout3.setVisibility(0);
                    }
                } else {
                    Button button4 = PassbookSearchActivity.this.mSearchButton;
                    if (button4 != null) {
                        button4.setVisibility(8);
                    }
                    RelativeLayout relativeLayout4 = PassbookSearchActivity.this.mListViewFilterContainer;
                    if (relativeLayout4 != null) {
                        relativeLayout4.setVisibility(8);
                    }
                }
                ZT9LCB5 zt9lcb6 = PassbookSearchActivity.this.mFilteredListAdapter;
                if (zt9lcb6 != null) {
                    zt9lcb6.eszJ2B0a(PassbookSearchActivity.this.mSelectedFilterList);
                }
            } else if (id2 == IN53Wicu.btn_toggle_refund) {
                if (z10) {
                    CustomToggleButton customToggleButton11 = PassbookSearchActivity.this.mFilterRefund;
                    if (customToggleButton11 != null) {
                        customToggleButton11.setTextColor(-1);
                    }
                    LU53BLP lu53blp9 = PassbookSearchActivity.this.mFilterRefundFilter;
                    if (lu53blp9 != null) {
                        lu53blp9.zDWsfFRp(true);
                    }
                    ArrayList arrayList7 = PassbookSearchActivity.this.mSelectedFilterList;
                    if (arrayList7 != null) {
                        arrayList7.add(PassbookSearchActivity.this.mFilterRefundFilter);
                    }
                    PassbookSearchActivity passbookSearchActivity3 = PassbookSearchActivity.this;
                    CustomToggleButton customToggleButton12 = passbookSearchActivity3.mFilterRefund;
                    passbookSearchActivity3.v8p4FNN(String.valueOf(customToggleButton12 != null ? customToggleButton12.getText() : null));
                    CustomToggleButton customToggleButton13 = PassbookSearchActivity.this.mFilterRefund;
                    if (customToggleButton13 != null) {
                        LU53BLP lu53blp10 = PassbookSearchActivity.this.mFilterRefundFilter;
                        customToggleButton13.setTextOn((lu53blp10 != null ? lu53blp10.dUI84() : null));
                    }
                } else {
                    CustomToggleButton customToggleButton14 = PassbookSearchActivity.this.mFilterRefund;
                    if (customToggleButton14 != null) {
                        customToggleButton14.setTextColor(SFMiYa.QR_KEY_BLACK);
                    }
                    LU53BLP lu53blp11 = PassbookSearchActivity.this.mFilterRefundFilter;
                    if (lu53blp11 != null) {
                        lu53blp11.zDWsfFRp(false);
                    }
                    ArrayList arrayList8 = PassbookSearchActivity.this.mSelectedFilterList;
                    if (arrayList8 != null) {
                        arrayList8.remove(PassbookSearchActivity.this.mFilterRefundFilter);
                    }
                    CustomToggleButton customToggleButton15 = PassbookSearchActivity.this.mFilterRefund;
                    if (customToggleButton15 != null) {
                        LU53BLP lu53blp12 = PassbookSearchActivity.this.mFilterRefundFilter;
                        customToggleButton15.setTextOff((lu53blp12 != null ? lu53blp12.dUI84() : null));
                    }
                }
                ArrayList arrayList9 = PassbookSearchActivity.this.mSelectedFilterList;
                if (arrayList9 == null || arrayList9.size() != 0) {
                    Button button5 = PassbookSearchActivity.this.mSearchButton;
                    if (button5 != null) {
                        button5.setVisibility(0);
                    }
                    RelativeLayout relativeLayout5 = PassbookSearchActivity.this.mListViewFilterContainer;
                    if (relativeLayout5 != null) {
                        relativeLayout5.setVisibility(0);
                    }
                } else {
                    Button button6 = PassbookSearchActivity.this.mSearchButton;
                    if (button6 != null) {
                        button6.setVisibility(8);
                    }
                    RelativeLayout relativeLayout6 = PassbookSearchActivity.this.mListViewFilterContainer;
                    if (relativeLayout6 != null) {
                        relativeLayout6.setVisibility(8);
                    }
                }
                ZT9LCB5 zt9lcb7 = PassbookSearchActivity.this.mFilteredListAdapter;
                if (zt9lcb7 != null) {
                    zt9lcb7.eszJ2B0a(PassbookSearchActivity.this.mSelectedFilterList);
                }
            } else if (id2 == IN53Wicu.btn_toggle_paytm_cash_sent) {
                if (z10) {
                    CustomToggleButton customToggleButton16 = PassbookSearchActivity.this.mFilterCashSent;
                    if (customToggleButton16 != null) {
                        customToggleButton16.setTextColor(-1);
                    }
                    LU53BLP lu53blp13 = PassbookSearchActivity.this.mFilterCashSentFilter;
                    if (lu53blp13 != null) {
                        lu53blp13.zDWsfFRp(true);
                    }
                    ArrayList arrayList10 = PassbookSearchActivity.this.mSelectedFilterList;
                    if (arrayList10 != null) {
                        arrayList10.add(PassbookSearchActivity.this.mFilterCashSentFilter);
                    }
                    PassbookSearchActivity passbookSearchActivity4 = PassbookSearchActivity.this;
                    CustomToggleButton customToggleButton17 = passbookSearchActivity4.mFilterCashSent;
                    passbookSearchActivity4.v8p4FNN(String.valueOf(customToggleButton17 != null ? customToggleButton17.getText() : null));
                    CustomToggleButton customToggleButton18 = PassbookSearchActivity.this.mFilterCashSent;
                    if (customToggleButton18 != null) {
                        LU53BLP lu53blp14 = PassbookSearchActivity.this.mFilterCashSentFilter;
                        customToggleButton18.setTextOn((lu53blp14 != null ? lu53blp14.dUI84() : null));
                    }
                } else {
                    CustomToggleButton customToggleButton19 = PassbookSearchActivity.this.mFilterCashSent;
                    if (customToggleButton19 != null) {
                        customToggleButton19.setTextColor(SFMiYa.QR_KEY_BLACK);
                    }
                    LU53BLP lu53blp15 = PassbookSearchActivity.this.mFilterCashSentFilter;
                    if (lu53blp15 != null) {
                        lu53blp15.zDWsfFRp(false);
                    }
                    ArrayList arrayList11 = PassbookSearchActivity.this.mSelectedFilterList;
                    if (arrayList11 != null) {
                        arrayList11.remove(PassbookSearchActivity.this.mFilterCashSentFilter);
                    }
                    CustomToggleButton customToggleButton20 = PassbookSearchActivity.this.mFilterCashSent;
                    if (customToggleButton20 != null) {
                        LU53BLP lu53blp16 = PassbookSearchActivity.this.mFilterCashSentFilter;
                        customToggleButton20.setTextOff((lu53blp16 != null ? lu53blp16.dUI84() : null));
                    }
                }
                ArrayList arrayList12 = PassbookSearchActivity.this.mSelectedFilterList;
                if (arrayList12 == null || arrayList12.size() != 0) {
                    Button button7 = PassbookSearchActivity.this.mSearchButton;
                    if (button7 != null) {
                        button7.setVisibility(0);
                    }
                    RelativeLayout relativeLayout7 = PassbookSearchActivity.this.mListViewFilterContainer;
                    if (relativeLayout7 != null) {
                        relativeLayout7.setVisibility(0);
                    }
                } else {
                    Button button8 = PassbookSearchActivity.this.mSearchButton;
                    if (button8 != null) {
                        button8.setVisibility(8);
                    }
                    RelativeLayout relativeLayout8 = PassbookSearchActivity.this.mListViewFilterContainer;
                    if (relativeLayout8 != null) {
                        relativeLayout8.setVisibility(8);
                    }
                }
                ZT9LCB5 zt9lcb8 = PassbookSearchActivity.this.mFilteredListAdapter;
                if (zt9lcb8 != null) {
                    zt9lcb8.eszJ2B0a(PassbookSearchActivity.this.mSelectedFilterList);
                }
            } else if (id2 == IN53Wicu.btn_toggle_paytm_paid_for_order) {
                if (z10) {
                    CustomToggleButton customToggleButton21 = PassbookSearchActivity.this.mFilterPaidForOrder;
                    if (customToggleButton21 != null) {
                        customToggleButton21.setTextColor(-1);
                    }
                    LU53BLP lu53blp17 = PassbookSearchActivity.this.mFilterPaidForOrderFilter;
                    if (lu53blp17 != null) {
                        lu53blp17.zDWsfFRp(true);
                    }
                    ArrayList arrayList13 = PassbookSearchActivity.this.mSelectedFilterList;
                    if (arrayList13 != null) {
                        arrayList13.add(PassbookSearchActivity.this.mFilterPaidForOrderFilter);
                    }
                    PassbookSearchActivity passbookSearchActivity5 = PassbookSearchActivity.this;
                    CustomToggleButton customToggleButton22 = passbookSearchActivity5.mFilterPaidForOrder;
                    passbookSearchActivity5.v8p4FNN(String.valueOf(customToggleButton22 != null ? customToggleButton22.getText() : null));
                    CustomToggleButton customToggleButton23 = PassbookSearchActivity.this.mFilterPaidForOrder;
                    if (customToggleButton23 != null) {
                        LU53BLP lu53blp18 = PassbookSearchActivity.this.mFilterPaidForOrderFilter;
                        customToggleButton23.setTextOn((lu53blp18 != null ? lu53blp18.dUI84() : null));
                    }
                } else {
                    CustomToggleButton customToggleButton24 = PassbookSearchActivity.this.mFilterPaidForOrder;
                    if (customToggleButton24 != null) {
                        customToggleButton24.setTextColor(SFMiYa.QR_KEY_BLACK);
                    }
                    LU53BLP lu53blp19 = PassbookSearchActivity.this.mFilterPaidForOrderFilter;
                    if (lu53blp19 != null) {
                        lu53blp19.zDWsfFRp(false);
                    }
                    ArrayList arrayList14 = PassbookSearchActivity.this.mSelectedFilterList;
                    if (arrayList14 != null) {
                        arrayList14.remove(PassbookSearchActivity.this.mFilterPaidForOrderFilter);
                    }
                    CustomToggleButton customToggleButton25 = PassbookSearchActivity.this.mFilterPaidForOrder;
                    if (customToggleButton25 != null) {
                        LU53BLP lu53blp20 = PassbookSearchActivity.this.mFilterPaidForOrderFilter;
                        customToggleButton25.setTextOff((lu53blp20 != null ? lu53blp20.dUI84() : null));
                    }
                }
                ArrayList arrayList15 = PassbookSearchActivity.this.mSelectedFilterList;
                if (arrayList15 == null || arrayList15.size() != 0) {
                    Button button9 = PassbookSearchActivity.this.mSearchButton;
                    if (button9 != null) {
                        button9.setVisibility(0);
                    }
                    RelativeLayout relativeLayout9 = PassbookSearchActivity.this.mListViewFilterContainer;
                    if (relativeLayout9 != null) {
                        relativeLayout9.setVisibility(0);
                    }
                } else {
                    Button button10 = PassbookSearchActivity.this.mSearchButton;
                    if (button10 != null) {
                        button10.setVisibility(8);
                    }
                    RelativeLayout relativeLayout10 = PassbookSearchActivity.this.mListViewFilterContainer;
                    if (relativeLayout10 != null) {
                        relativeLayout10.setVisibility(8);
                    }
                }
                ZT9LCB5 zt9lcb9 = PassbookSearchActivity.this.mFilteredListAdapter;
                if (zt9lcb9 != null) {
                    zt9lcb9.eszJ2B0a(PassbookSearchActivity.this.mSelectedFilterList);
                }
            } else if (id2 == IN53Wicu.btn_toggle_paytm_cash_received) {
                if (z10) {
                    CustomToggleButton customToggleButton26 = PassbookSearchActivity.this.mFilterCashReceived;
                    if (customToggleButton26 != null) {
                        customToggleButton26.setTextColor(-1);
                    }
                    LU53BLP lu53blp21 = PassbookSearchActivity.this.mFilterCashReceivedFilter;
                    if (lu53blp21 != null) {
                        lu53blp21.zDWsfFRp(true);
                    }
                    ArrayList arrayList16 = PassbookSearchActivity.this.mSelectedFilterList;
                    if (arrayList16 != null) {
                        arrayList16.add(PassbookSearchActivity.this.mFilterCashReceivedFilter);
                    }
                    PassbookSearchActivity passbookSearchActivity6 = PassbookSearchActivity.this;
                    CustomToggleButton customToggleButton27 = passbookSearchActivity6.mFilterCashReceived;
                    passbookSearchActivity6.v8p4FNN(String.valueOf(customToggleButton27 != null ? customToggleButton27.getText() : null));
                    CustomToggleButton customToggleButton28 = PassbookSearchActivity.this.mFilterCashReceived;
                    if (customToggleButton28 != null) {
                        LU53BLP lu53blp22 = PassbookSearchActivity.this.mFilterCashReceivedFilter;
                        customToggleButton28.setTextOn((lu53blp22 != null ? lu53blp22.dUI84() : null));
                    }
                } else {
                    CustomToggleButton customToggleButton29 = PassbookSearchActivity.this.mFilterCashReceived;
                    if (customToggleButton29 != null) {
                        customToggleButton29.setTextColor(SFMiYa.QR_KEY_BLACK);
                    }
                    LU53BLP lu53blp23 = PassbookSearchActivity.this.mFilterCashReceivedFilter;
                    if (lu53blp23 != null) {
                        lu53blp23.zDWsfFRp(false);
                    }
                    ArrayList arrayList17 = PassbookSearchActivity.this.mSelectedFilterList;
                    if (arrayList17 != null) {
                        arrayList17.remove(PassbookSearchActivity.this.mFilterCashReceivedFilter);
                    }
                    CustomToggleButton customToggleButton30 = PassbookSearchActivity.this.mFilterCashReceived;
                    if (customToggleButton30 != null) {
                        LU53BLP lu53blp24 = PassbookSearchActivity.this.mFilterCashReceivedFilter;
                        customToggleButton30.setTextOff((lu53blp24 != null ? lu53blp24.dUI84() : null));
                    }
                }
                ArrayList arrayList18 = PassbookSearchActivity.this.mSelectedFilterList;
                if (arrayList18 == null || arrayList18.size() != 0) {
                    Button button11 = PassbookSearchActivity.this.mSearchButton;
                    if (button11 != null) {
                        button11.setVisibility(0);
                    }
                    RelativeLayout relativeLayout11 = PassbookSearchActivity.this.mListViewFilterContainer;
                    if (relativeLayout11 != null) {
                        relativeLayout11.setVisibility(0);
                    }
                } else {
                    Button button12 = PassbookSearchActivity.this.mSearchButton;
                    if (button12 != null) {
                        button12.setVisibility(8);
                    }
                    RelativeLayout relativeLayout12 = PassbookSearchActivity.this.mListViewFilterContainer;
                    if (relativeLayout12 != null) {
                        relativeLayout12.setVisibility(8);
                    }
                }
                ZT9LCB5 zt9lcb10 = PassbookSearchActivity.this.mFilteredListAdapter;
                if (zt9lcb10 != null) {
                    zt9lcb10.eszJ2B0a(PassbookSearchActivity.this.mSelectedFilterList);
                }
            } else if (id2 == IN53Wicu.btn_toggle_money_added) {
                if (z10) {
                    CustomToggleButton customToggleButton31 = PassbookSearchActivity.this.mFilterMoneyAdded;
                    if (customToggleButton31 != null) {
                        customToggleButton31.setTextColor(-1);
                    }
                    LU53BLP lu53blp25 = PassbookSearchActivity.this.mFilterMoneyAddedFilter;
                    if (lu53blp25 != null) {
                        lu53blp25.zDWsfFRp(true);
                    }
                    ArrayList arrayList19 = PassbookSearchActivity.this.mSelectedFilterList;
                    if (arrayList19 != null) {
                        arrayList19.add(PassbookSearchActivity.this.mFilterMoneyAddedFilter);
                    }
                    PassbookSearchActivity passbookSearchActivity7 = PassbookSearchActivity.this;
                    CustomToggleButton customToggleButton32 = passbookSearchActivity7.mFilterMoneyAdded;
                    passbookSearchActivity7.v8p4FNN(String.valueOf(customToggleButton32 != null ? customToggleButton32.getText() : null));
                    CustomToggleButton customToggleButton33 = PassbookSearchActivity.this.mFilterMoneyAdded;
                    if (customToggleButton33 != null) {
                        LU53BLP lu53blp26 = PassbookSearchActivity.this.mFilterMoneyAddedFilter;
                        customToggleButton33.setTextOn((lu53blp26 != null ? lu53blp26.dUI84() : null));
                    }
                } else {
                    CustomToggleButton customToggleButton34 = PassbookSearchActivity.this.mFilterMoneyAdded;
                    if (customToggleButton34 != null) {
                        customToggleButton34.setTextColor(SFMiYa.QR_KEY_BLACK);
                    }
                    LU53BLP lu53blp27 = PassbookSearchActivity.this.mFilterMoneyAddedFilter;
                    if (lu53blp27 != null) {
                        lu53blp27.zDWsfFRp(false);
                    }
                    ArrayList arrayList20 = PassbookSearchActivity.this.mSelectedFilterList;
                    if (arrayList20 != null) {
                        arrayList20.remove(PassbookSearchActivity.this.mFilterMoneyAddedFilter);
                    }
                    CustomToggleButton customToggleButton35 = PassbookSearchActivity.this.mFilterMoneyAdded;
                    if (customToggleButton35 != null) {
                        LU53BLP lu53blp28 = PassbookSearchActivity.this.mFilterMoneyAddedFilter;
                        customToggleButton35.setTextOff((lu53blp28 != null ? lu53blp28.dUI84() : null));
                    }
                }
                ArrayList arrayList21 = PassbookSearchActivity.this.mSelectedFilterList;
                if (arrayList21 == null || arrayList21.size() != 0) {
                    Button button13 = PassbookSearchActivity.this.mSearchButton;
                    if (button13 != null) {
                        button13.setVisibility(0);
                    }
                    RelativeLayout relativeLayout13 = PassbookSearchActivity.this.mListViewFilterContainer;
                    if (relativeLayout13 != null) {
                        relativeLayout13.setVisibility(0);
                    }
                } else {
                    Button button14 = PassbookSearchActivity.this.mSearchButton;
                    if (button14 != null) {
                        button14.setVisibility(8);
                    }
                    RelativeLayout relativeLayout14 = PassbookSearchActivity.this.mListViewFilterContainer;
                    if (relativeLayout14 != null) {
                        relativeLayout14.setVisibility(8);
                    }
                }
                ZT9LCB5 zt9lcb11 = PassbookSearchActivity.this.mFilteredListAdapter;
                if (zt9lcb11 != null) {
                    zt9lcb11.eszJ2B0a(PassbookSearchActivity.this.mSelectedFilterList);
                }
            } else if (id2 == IN53Wicu.btn_toggle_failed) {
                if (z10) {
                    CustomToggleButton customToggleButton36 = PassbookSearchActivity.this.mFilterFailed;
                    if (customToggleButton36 != null) {
                        customToggleButton36.setTextColor(-1);
                    }
                    LU53BLP lu53blp29 = PassbookSearchActivity.this.mFilterFailedFilter;
                    if (lu53blp29 != null) {
                        lu53blp29.zDWsfFRp(true);
                    }
                    ArrayList arrayList22 = PassbookSearchActivity.this.mSelectedFilterList;
                    if (arrayList22 != null) {
                        arrayList22.add(PassbookSearchActivity.this.mFilterFailedFilter);
                    }
                    PassbookSearchActivity passbookSearchActivity8 = PassbookSearchActivity.this;
                    CustomToggleButton customToggleButton37 = passbookSearchActivity8.mFilterFailed;
                    passbookSearchActivity8.v8p4FNN(String.valueOf(customToggleButton37 != null ? customToggleButton37.getText() : null));
                    CustomToggleButton customToggleButton38 = PassbookSearchActivity.this.mFilterFailed;
                    if (customToggleButton38 != null) {
                        LU53BLP lu53blp30 = PassbookSearchActivity.this.mFilterFailedFilter;
                        customToggleButton38.setTextOn((lu53blp30 != null ? lu53blp30.dUI84() : null));
                    }
                } else {
                    CustomToggleButton customToggleButton39 = PassbookSearchActivity.this.mFilterFailed;
                    if (customToggleButton39 != null) {
                        customToggleButton39.setTextColor(SFMiYa.QR_KEY_BLACK);
                    }
                    LU53BLP lu53blp31 = PassbookSearchActivity.this.mFilterFailedFilter;
                    if (lu53blp31 != null) {
                        lu53blp31.zDWsfFRp(false);
                    }
                    ArrayList arrayList23 = PassbookSearchActivity.this.mSelectedFilterList;
                    if (arrayList23 != null) {
                        arrayList23.remove(PassbookSearchActivity.this.mFilterFailedFilter);
                    }
                    CustomToggleButton customToggleButton40 = PassbookSearchActivity.this.mFilterFailed;
                    if (customToggleButton40 != null) {
                        LU53BLP lu53blp32 = PassbookSearchActivity.this.mFilterFailedFilter;
                        customToggleButton40.setTextOff((lu53blp32 != null ? lu53blp32.dUI84() : null));
                    }
                }
                ArrayList arrayList24 = PassbookSearchActivity.this.mSelectedFilterList;
                if (arrayList24 == null || arrayList24.size() != 0) {
                    Button button15 = PassbookSearchActivity.this.mSearchButton;
                    if (button15 != null) {
                        button15.setVisibility(0);
                    }
                    RelativeLayout relativeLayout15 = PassbookSearchActivity.this.mListViewFilterContainer;
                    if (relativeLayout15 != null) {
                        relativeLayout15.setVisibility(0);
                    }
                } else {
                    Button button16 = PassbookSearchActivity.this.mSearchButton;
                    if (button16 != null) {
                        button16.setVisibility(8);
                    }
                    RelativeLayout relativeLayout16 = PassbookSearchActivity.this.mListViewFilterContainer;
                    if (relativeLayout16 != null) {
                        relativeLayout16.setVisibility(8);
                    }
                }
                ZT9LCB5 zt9lcb12 = PassbookSearchActivity.this.mFilteredListAdapter;
                if (zt9lcb12 != null) {
                    zt9lcb12.eszJ2B0a(PassbookSearchActivity.this.mSelectedFilterList);
                }
            } else if (id2 == IN53Wicu.btn_toggle_paytm_pending) {
                if (z10) {
                    CustomToggleButton customToggleButton41 = PassbookSearchActivity.this.mFilterPending;
                    if (customToggleButton41 != null) {
                        customToggleButton41.setTextColor(-1);
                    }
                    LU53BLP lu53blp33 = PassbookSearchActivity.this.mFilterPendingFilter;
                    if (lu53blp33 != null) {
                        lu53blp33.zDWsfFRp(true);
                    }
                    ArrayList arrayList25 = PassbookSearchActivity.this.mSelectedFilterList;
                    if (arrayList25 != null) {
                        arrayList25.add(PassbookSearchActivity.this.mFilterPendingFilter);
                    }
                    PassbookSearchActivity passbookSearchActivity9 = PassbookSearchActivity.this;
                    CustomToggleButton customToggleButton42 = passbookSearchActivity9.mFilterPending;
                    passbookSearchActivity9.v8p4FNN(String.valueOf(customToggleButton42 != null ? customToggleButton42.getText() : null));
                    CustomToggleButton customToggleButton43 = PassbookSearchActivity.this.mFilterPending;
                    if (customToggleButton43 != null) {
                        LU53BLP lu53blp34 = PassbookSearchActivity.this.mFilterPendingFilter;
                        customToggleButton43.setTextOn((lu53blp34 != null ? lu53blp34.dUI84() : null));
                    }
                } else {
                    CustomToggleButton customToggleButton44 = PassbookSearchActivity.this.mFilterPending;
                    if (customToggleButton44 != null) {
                        customToggleButton44.setTextColor(SFMiYa.QR_KEY_BLACK);
                    }
                    LU53BLP lu53blp35 = PassbookSearchActivity.this.mFilterPendingFilter;
                    if (lu53blp35 != null) {
                        lu53blp35.zDWsfFRp(false);
                    }
                    ArrayList arrayList26 = PassbookSearchActivity.this.mSelectedFilterList;
                    if (arrayList26 != null) {
                        arrayList26.remove(PassbookSearchActivity.this.mFilterPendingFilter);
                    }
                    CustomToggleButton customToggleButton45 = PassbookSearchActivity.this.mFilterPending;
                    if (customToggleButton45 != null) {
                        LU53BLP lu53blp36 = PassbookSearchActivity.this.mFilterPendingFilter;
                        customToggleButton45.setTextOff((lu53blp36 != null ? lu53blp36.dUI84() : null));
                    }
                }
                ArrayList arrayList27 = PassbookSearchActivity.this.mSelectedFilterList;
                if (arrayList27 == null || arrayList27.size() != 0) {
                    Button button17 = PassbookSearchActivity.this.mSearchButton;
                    if (button17 != null) {
                        button17.setVisibility(0);
                    }
                    RelativeLayout relativeLayout17 = PassbookSearchActivity.this.mListViewFilterContainer;
                    if (relativeLayout17 != null) {
                        relativeLayout17.setVisibility(0);
                    }
                } else {
                    Button button18 = PassbookSearchActivity.this.mSearchButton;
                    if (button18 != null) {
                        button18.setVisibility(8);
                    }
                    RelativeLayout relativeLayout18 = PassbookSearchActivity.this.mListViewFilterContainer;
                    if (relativeLayout18 != null) {
                        relativeLayout18.setVisibility(8);
                    }
                }
                ZT9LCB5 zt9lcb13 = PassbookSearchActivity.this.mFilteredListAdapter;
                if (zt9lcb13 != null) {
                    zt9lcb13.eszJ2B0a(PassbookSearchActivity.this.mSelectedFilterList);
                }
            } else if (id2 == IN53Wicu.btn_toggle_paytm_succesful) {
                if (z10) {
                    CustomToggleButton customToggleButton46 = PassbookSearchActivity.this.mFilterSuccesfull;
                    if (customToggleButton46 != null) {
                        customToggleButton46.setTextColor(-1);
                    }
                    LU53BLP lu53blp37 = PassbookSearchActivity.this.mFilterSuccesfullFilter;
                    if (lu53blp37 != null) {
                        lu53blp37.zDWsfFRp(true);
                    }
                    ArrayList arrayList28 = PassbookSearchActivity.this.mSelectedFilterList;
                    if (arrayList28 != null) {
                        arrayList28.add(PassbookSearchActivity.this.mFilterSuccesfullFilter);
                    }
                    PassbookSearchActivity passbookSearchActivity10 = PassbookSearchActivity.this;
                    CustomToggleButton customToggleButton47 = passbookSearchActivity10.mFilterSuccesfull;
                    passbookSearchActivity10.v8p4FNN(String.valueOf(customToggleButton47 != null ? customToggleButton47.getText() : null));
                    CustomToggleButton customToggleButton48 = PassbookSearchActivity.this.mFilterSuccesfull;
                    if (customToggleButton48 != null) {
                        LU53BLP lu53blp38 = PassbookSearchActivity.this.mFilterSuccesfullFilter;
                        customToggleButton48.setTextOn((lu53blp38 != null ? lu53blp38.dUI84() : null));
                    }
                } else {
                    CustomToggleButton customToggleButton49 = PassbookSearchActivity.this.mFilterSuccesfull;
                    if (customToggleButton49 != null) {
                        customToggleButton49.setTextColor(SFMiYa.QR_KEY_BLACK);
                    }
                    LU53BLP lu53blp39 = PassbookSearchActivity.this.mFilterSuccesfullFilter;
                    if (lu53blp39 != null) {
                        lu53blp39.zDWsfFRp(false);
                    }
                    ArrayList arrayList29 = PassbookSearchActivity.this.mSelectedFilterList;
                    if (arrayList29 != null) {
                        arrayList29.remove(PassbookSearchActivity.this.mFilterSuccesfullFilter);
                    }
                    CustomToggleButton customToggleButton50 = PassbookSearchActivity.this.mFilterSuccesfull;
                    if (customToggleButton50 != null) {
                        LU53BLP lu53blp40 = PassbookSearchActivity.this.mFilterSuccesfullFilter;
                        customToggleButton50.setTextOff((lu53blp40 != null ? lu53blp40.dUI84() : null));
                    }
                }
                ArrayList arrayList30 = PassbookSearchActivity.this.mSelectedFilterList;
                if (arrayList30 == null || arrayList30.size() != 0) {
                    Button button19 = PassbookSearchActivity.this.mSearchButton;
                    if (button19 != null) {
                        button19.setVisibility(0);
                    }
                    RelativeLayout relativeLayout19 = PassbookSearchActivity.this.mListViewFilterContainer;
                    if (relativeLayout19 != null) {
                        relativeLayout19.setVisibility(0);
                    }
                } else {
                    Button button20 = PassbookSearchActivity.this.mSearchButton;
                    if (button20 != null) {
                        button20.setVisibility(8);
                    }
                    RelativeLayout relativeLayout20 = PassbookSearchActivity.this.mListViewFilterContainer;
                    if (relativeLayout20 != null) {
                        relativeLayout20.setVisibility(8);
                    }
                }
                ZT9LCB5 zt9lcb14 = PassbookSearchActivity.this.mFilteredListAdapter;
                if (zt9lcb14 != null) {
                    zt9lcb14.eszJ2B0a(PassbookSearchActivity.this.mSelectedFilterList);
                }
            }
            PassbookSearchActivity.this.isAllDataReceived = false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements DialogInterface.OnClickListener {
        public final /* synthetic */ MwFCYRl vo5p9AUA;

        public N1vNRFSd(MwFCYRl mwFCYRl) {
            this.vo5p9AUA = mwFCYRl;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int i10) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            dialog.cancel();
            if (Lx1jI.eGN7m5(PassbookSearchActivity.this)) {
                HTkVBZ3.eszJ2B0a(PassbookSearchActivity.this.getApplicationContext()).aXYSYCVY(this.vo5p9AUA);
            } else {
                PassbookSearchActivity.this.jac3rpKK(this.vo5p9AUA);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements SearchView.VVpVRy {
        public final /* synthetic */ Menu aXYSYCVY;

        public RFQ3AA8(Menu menu) {
            this.aXYSYCVY = menu;
        }

        @Override // androidx.appcompat.widget.SearchView.VVpVRy
        public boolean aXYSYCVY(String query) {
            Intrinsics.checkNotNullParameter(query, "query");
            SearchView searchView = PassbookSearchActivity.this.mSearchView;
            if (searchView != null) {
                searchView.clearFocus();
            }
            Menu menu = this.aXYSYCVY;
            if (menu != null) {
                menu.findItem(IN53Wicu.action_passbook_search).collapseActionView();
                SearchView searchView2 = PassbookSearchActivity.this.mSearchView;
                if (searchView2 != null) {
                    searchView2.setIconifiedByDefault(true);
                }
                SearchView searchView3 = PassbookSearchActivity.this.mSearchView;
                if (searchView3 != null) {
                    searchView3.setIconified(true);
                }
                SearchView searchView4 = PassbookSearchActivity.this.mSearchView;
                if (searchView4 != null) {
                    searchView4.setQuery(query, false);
                }
            }
            PassbookSearchActivity.this.fuOP47Cb(0);
            PassbookSearchActivity.this.d2pAT(query);
            return true;
        }

        @Override // androidx.appcompat.widget.SearchView.VVpVRy
        public boolean eszJ2B0a(String newText) {
            Intrinsics.checkNotNullParameter(newText, "newText");
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements PBNetworkCommonApiListener {
        public XbU7b() {
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            PassbookSearchActivity.this.onErrorResponse(i10, pBNetworkDataModel, pBNetworkCustomError);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            PassbookSearchActivity.this.ytgMq();
            PassbookSearchActivity.this.uYRSwDm(8);
            PassbookSearchActivity.this.u();
            PassbookSearchActivity.this.sRtu3PUY();
            PassbookSearchActivity passbookSearchActivity = PassbookSearchActivity.this;
            passbookSearchActivity.tEbMphw((PBPGTokenList) pBNetworkDataModel, passbookSearchActivity.mPostUrl, PassbookSearchActivity.this.mPostJson);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\\\u0012X\u0012V\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u0001`\u0006\u0018\u00010\u0002j*\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u0001`\u0006\u0018\u0001`\u00070\u0001¨\u0006\b"}, d2 = {"com/paytmbank/walletnew/passbook/search/PassbookSearchActivity$e", "Lcom/google/gson/reflect/TypeToken;", "Ljava/util/LinkedHashMap;", "", "Ljava/util/ArrayList;", "Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;", "Lkotlin/collections/ArrayList;", "Lkotlin/collections/LinkedHashMap;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e extends TypeToken<LinkedHashMap<String, ArrayList<PBCJRTransaction>>> {
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\\\u0012X\u0012V\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u0001`\u0006\u0018\u00010\u0002j*\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u0001`\u0006\u0018\u0001`\u00070\u0001¨\u0006\b"}, d2 = {"com/paytmbank/walletnew/passbook/search/PassbookSearchActivity$f", "Lcom/google/gson/reflect/TypeToken;", "Ljava/util/LinkedHashMap;", "", "Ljava/util/ArrayList;", "Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;", "Lkotlin/collections/ArrayList;", "Lkotlin/collections/LinkedHashMap;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f extends TypeToken<LinkedHashMap<String, ArrayList<PBCJRTransaction>>> {
    }

    public static final void dUMDR3(ArrayList arrayList, boolean z10, PassbookSearchActivity passbookSearchActivity) {
        String mTxnType;
        String mNarration;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            PBCJRTransaction pBCJRTransaction = (PBCJRTransaction) it2.next();
            if (pBCJRTransaction == null || (mTxnType = pBCJRTransaction.getMTxnType()) == null) {
                mTxnType = "";
            }
            if (StringsKt.equals(mTxnType, "CR", true)) {
                if (pBCJRTransaction == null || TextUtils.isEmpty(pBCJRTransaction.getMNarration()) || (mNarration = pBCJRTransaction.getMNarration()) == null || !StringsKt.contains$default((CharSequence) mNarration, (CharSequence) CJRConstants.ADDED, false, 2, (Object) null)) {
                    arrayList3.add(pBCJRTransaction);
                } else {
                    arrayList4.add(pBCJRTransaction);
                }
            } else if (StringsKt.equals(mTxnType, "DR", true)) {
                arrayList2.add(pBCJRTransaction);
            }
        }
        if (!z10) {
            passbookSearchActivity.nQhc4EwB();
        }
        passbookSearchActivity.qfNLGfG("DR", arrayList2);
        passbookSearchActivity.qfNLGfG("CR", arrayList3);
        passbookSearchActivity.qfNLGfG(CJRConstants.CREDIT_ADDED, arrayList4);
        passbookSearchActivity.qfNLGfG("all", arrayList);
        ArrayList arrayList5 = passbookSearchActivity.notifierList;
        if (arrayList5 != null) {
            Intrinsics.checkNotNull(arrayList5);
            Iterator it3 = arrayList5.iterator();
            Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
            while (it3.hasNext()) {
                Kuh1mAB7 kuh1mAB7 = (Kuh1mAB7) it3.next();
                if (kuh1mAB7 != null) {
                    kuh1mAB7.v();
                }
            }
        }
    }

    public static final void jLPNJQ(String str) {
        PassbookHelper.getImplListener().getAddMoneyMethod(str);
    }

    public static final void rVVCuD(PassbookSearchActivity passbookSearchActivity, View view) {
        passbookSearchActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tEbMphw(PBPGTokenList tokenList, String mPostUrl, JSONObject mPostJson) {
        if (tokenList == null) {
            showSessionTimeoutAlert();
            return;
        }
        String strEszJ2B0a = KsLopZ.eszJ2B0a.eszJ2B0a(tokenList);
        Lx1jI.cSLNcU("PVN", "walletSSOToken :: " + strEszJ2B0a);
        if (TextUtils.isEmpty(strEszJ2B0a)) {
            showSessionTimeoutAlert();
        } else if (this.mShouldPostButtonClick) {
            this.mShouldPostButtonClick = false;
            pLwVUFgf(mPostUrl, mPostJson, strEszJ2B0a);
        }
    }

    public static final void tsE7SX(PassbookSearchActivity passbookSearchActivity, View view) {
        passbookSearchActivity.pShAnnp();
    }

    public final void a(Context context, String message) {
        if (context != null || isFinishing()) {
            ProgressDialog progressDialog = this.mProgressDialog;
            if (progressDialog == null || !progressDialog.isShowing()) {
                ProgressDialog progressDialog2 = new ProgressDialog(context);
                this.mProgressDialog = progressDialog2;
                try {
                    progressDialog2.setProgressStyle(0);
                    ProgressDialog progressDialog3 = this.mProgressDialog;
                    if (progressDialog3 != null) {
                        progressDialog3.setMessage(message);
                    }
                    ProgressDialog progressDialog4 = this.mProgressDialog;
                    if (progressDialog4 != null) {
                        progressDialog4.setCancelable(false);
                    }
                    ProgressDialog progressDialog5 = this.mProgressDialog;
                    if (progressDialog5 != null) {
                        progressDialog5.setCanceledOnTouchOutside(false);
                    }
                    ProgressDialog progressDialog6 = this.mProgressDialog;
                    if (progressDialog6 != null) {
                        progressDialog6.show();
                    }
                } catch (IllegalArgumentException | Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: aYNvW, reason: from getter */
    public final int getMStartLimit() {
        return this.mStartLimit;
    }

    @Override // com.paytmbank.walletnew.BZKpDF
    public void b(String amount) {
        try {
            HashMap map = new HashMap();
            map.put("vertical_name", "WALLET");
            LzJQZf.aXYSYCVY("wallet_passbook_add_more_clicked", map, getApplicationContext());
        } catch (Exception unused) {
        }
        v5dmPkk(amount);
    }

    @Override // com.paytmbank.walletnew.BZKpDF
    public ArrayList bJd1xA(String tab) {
        LinkedHashMap linkedHashMap = this.transactioncategorymapList;
        if (linkedHashMap != null) {
            Intrinsics.checkNotNull(linkedHashMap);
            return (ArrayList) linkedHashMap.get(tab);
        }
        if (Lx1jI.eGN7m5(this)) {
            return null;
        }
        if (this.transactioncategorymapListOffline == null) {
            this.transactioncategorymapListOffline = cVesuPTl();
        }
        LinkedHashMap linkedHashMap2 = this.transactioncategorymapListOffline;
        if (linkedHashMap2 == null) {
            return null;
        }
        Intrinsics.checkNotNull(linkedHashMap2);
        return (ArrayList) linkedHashMap2.get(tab);
    }

    public final void c7YX1WU9(Menu menu) {
        SearchView searchView = this.mSearchView;
        if (searchView != null) {
            searchView.setQueryHint(getString(KOcix7AQ.wallet_passbook_search_hint_passbook));
        }
        SearchView searchView2 = this.mSearchView;
        if (searchView2 != null) {
            searchView2.setQuery("", false);
        }
        SearchView searchView3 = this.mSearchView;
        if (searchView3 != null) {
            searchView3.setOnQueryTextListener(new RFQ3AA8(menu));
        }
    }

    public final LinkedHashMap cVesuPTl() {
        Object objFromJson = new Gson().fromJson(AZpXlk8.eszJ2B0a.zDWsfFRp(getApplicationContext(), "passbook_offline", "", true), new e().getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (LinkedHashMap) objFromJson;
    }

    public final void d() {
        try {
            if (this.mProgressDialogModalButton == null) {
                this.mProgressDialogModalButton = XrElQq.rtsRj.yTRok27e(this);
            }
            Dialog dialog = this.mProgressDialogModalButton;
            if (dialog != null) {
                Intrinsics.checkNotNull(dialog);
                if (dialog.isShowing()) {
                    return;
                }
                Dialog dialog2 = this.mProgressDialogModalButton;
                Intrinsics.checkNotNull(dialog2);
                dialog2.show();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x006f A[Catch: JSONException -> 0x00c8, TRY_LEAVE, TryCatch #0 {JSONException -> 0x00c8, blocks: (B:3:0x0020, B:6:0x0042, B:7:0x0049, B:10:0x0051, B:12:0x0057, B:14:0x0064, B:27:0x00aa, B:15:0x006f, B:18:0x0077, B:20:0x0084, B:21:0x008c, B:23:0x0092, B:25:0x009f, B:26:0x00a7), top: B:41:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0077 A[Catch: JSONException -> 0x00c8, TRY_ENTER, TryCatch #0 {JSONException -> 0x00c8, blocks: (B:3:0x0020, B:6:0x0042, B:7:0x0049, B:10:0x0051, B:12:0x0057, B:14:0x0064, B:27:0x00aa, B:15:0x006f, B:18:0x0077, B:20:0x0084, B:21:0x008c, B:23:0x0092, B:25:0x009f, B:26:0x00a7), top: B:41:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0084 A[Catch: JSONException -> 0x00c8, TryCatch #0 {JSONException -> 0x00c8, blocks: (B:3:0x0020, B:6:0x0042, B:7:0x0049, B:10:0x0051, B:12:0x0057, B:14:0x0064, B:27:0x00aa, B:15:0x006f, B:18:0x0077, B:20:0x0084, B:21:0x008c, B:23:0x0092, B:25:0x009f, B:26:0x00a7), top: B:41:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x008c A[Catch: JSONException -> 0x00c8, TryCatch #0 {JSONException -> 0x00c8, blocks: (B:3:0x0020, B:6:0x0042, B:7:0x0049, B:10:0x0051, B:12:0x0057, B:14:0x0064, B:27:0x00aa, B:15:0x006f, B:18:0x0077, B:20:0x0084, B:21:0x008c, B:23:0x0092, B:25:0x009f, B:26:0x00a7), top: B:41:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0092 A[Catch: JSONException -> 0x00c8, TryCatch #0 {JSONException -> 0x00c8, blocks: (B:3:0x0020, B:6:0x0042, B:7:0x0049, B:10:0x0051, B:12:0x0057, B:14:0x0064, B:27:0x00aa, B:15:0x006f, B:18:0x0077, B:20:0x0084, B:21:0x008c, B:23:0x0092, B:25:0x009f, B:26:0x00a7), top: B:41:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x009f A[Catch: JSONException -> 0x00c8, TryCatch #0 {JSONException -> 0x00c8, blocks: (B:3:0x0020, B:6:0x0042, B:7:0x0049, B:10:0x0051, B:12:0x0057, B:14:0x0064, B:27:0x00aa, B:15:0x006f, B:18:0x0077, B:20:0x0084, B:21:0x008c, B:23:0x0092, B:25:0x009f, B:26:0x00a7), top: B:41:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00a7 A[Catch: JSONException -> 0x00c8, TryCatch #0 {JSONException -> 0x00c8, blocks: (B:3:0x0020, B:6:0x0042, B:7:0x0049, B:10:0x0051, B:12:0x0057, B:14:0x0064, B:27:0x00aa, B:15:0x006f, B:18:0x0077, B:20:0x0084, B:21:0x008c, B:23:0x0092, B:25:0x009f, B:26:0x00a7), top: B:41:0x0020 }] */
    public final void d2pAT(String keyword) {
        String strRjljd6i;
        JSONArray jSONArrayZ8FYmQ;
        JSONArray jSONArrayT6vEnjR;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        dJso1(keyword);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Calendar calendar = Calendar.getInstance();
        try {
            jSONObject2.put("lastLimit", 30);
            jSONObject2.put("startLimit", getMStartLimit());
            jSONObject2.put("payerName", "");
            jSONObject2.put("payeeName", "");
            if (ldrPnFf5() != null) {
                jSONObject2.put("txnType", ldrPnFf5());
            }
            if (!TextUtils.isEmpty(keyword) && e6J7pX(keyword) != null) {
                JSONArray jSONArrayE6J7pX = e6J7pX(keyword);
                Intrinsics.checkNotNull(jSONArrayE6J7pX);
                if (jSONArrayE6J7pX.length() > 0) {
                    jSONObject2.put("txnType", e6J7pX(keyword));
                    jSONObject2.put("all", "");
                } else if (t6vEnjR(keyword) != null) {
                    jSONArrayT6vEnjR = t6vEnjR(keyword);
                    Intrinsics.checkNotNull(jSONArrayT6vEnjR);
                    if (jSONArrayT6vEnjR.length() > 0) {
                        jSONObject2.put("txnMessage", t6vEnjR(keyword));
                    } else if (z8FYmQ() != null) {
                        jSONArrayZ8FYmQ = z8FYmQ();
                        Intrinsics.checkNotNull(jSONArrayZ8FYmQ);
                        if (jSONArrayZ8FYmQ.length() > 0) {
                            jSONObject2.put("txnMessage", z8FYmQ());
                        } else {
                            jSONObject2.put("all", keyword);
                        }
                    } else {
                        jSONObject2.put("all", keyword);
                    }
                } else if (z8FYmQ() != null) {
                    jSONArrayZ8FYmQ = z8FYmQ();
                    Intrinsics.checkNotNull(jSONArrayZ8FYmQ);
                    if (jSONArrayZ8FYmQ.length() > 0) {
                        jSONObject2.put("txnMessage", z8FYmQ());
                    } else {
                        jSONObject2.put("all", keyword);
                    }
                } else {
                    jSONObject2.put("all", keyword);
                }
            } else if (t6vEnjR(keyword) != null) {
                jSONArrayT6vEnjR = t6vEnjR(keyword);
                Intrinsics.checkNotNull(jSONArrayT6vEnjR);
                if (jSONArrayT6vEnjR.length() > 0) {
                    jSONObject2.put("txnMessage", t6vEnjR(keyword));
                } else if (z8FYmQ() != null) {
                    jSONArrayZ8FYmQ = z8FYmQ();
                    Intrinsics.checkNotNull(jSONArrayZ8FYmQ);
                    if (jSONArrayZ8FYmQ.length() > 0) {
                        jSONObject2.put("txnMessage", z8FYmQ());
                    } else {
                        jSONObject2.put("all", keyword);
                    }
                } else {
                    jSONObject2.put("all", keyword);
                }
            } else if (z8FYmQ() != null) {
                jSONArrayZ8FYmQ = z8FYmQ();
                Intrinsics.checkNotNull(jSONArrayZ8FYmQ);
                if (jSONArrayZ8FYmQ.length() > 0) {
                    jSONObject2.put("txnMessage", z8FYmQ());
                } else {
                    jSONObject2.put("all", keyword);
                }
            } else {
                jSONObject2.put("all", keyword);
            }
            jSONObject2.put("From", "2014-01-01 00:00:00");
            jSONObject2.put("to", simpleDateFormat.format(calendar.getTime()));
            jSONObject2.put("accountNumber", "");
            jSONObject.put("request", jSONObject2);
        } catch (JSONException unused) {
        }
        String stringFromGTM = PassbookHelper.getImplListener().getStringFromGTM("PaytmCashLedgerSearchAPI");
        if (stringFromGTM != null) {
            HashMap map = new HashMap();
            map.put("Content-Type", "application/json");
            String bankSSOToken = PassbookHelper.getImplListener().getBankSSOToken();
            if (bankSSOToken != null && (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) != null) {
                map.put("ssotoken", strRjljd6i);
                map.put("Accept-Encoding", "gzip");
                if (!Lx1jI.eGN7m5(this)) {
                    uYRSwDm(8);
                    jac3rpKK(new MwFCYRl(stringFromGTM, this, this, new QpOuCt(), null, map, jSONObject.toString(), PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.SILENT, PassbookSearchActivity.class.getName()));
                    return;
                }
                Lx1jI.cSLNcU("PVN", "loadLedgerList() URL :: " + stringFromGTM);
                Lx1jI.cSLNcU("PVN", "loadLedgerList() json :: " + jSONObject);
                Lx1jI.cSLNcU("PVN", "loadLedgerList() json :: " + map);
                uYRSwDm(0);
                a(this, getResources().getString(KOcix7AQ.wallet_passbook_please_wait_progress_msg));
                HTkVBZ3.eszJ2B0a(getApplicationContext()).aXYSYCVY(new MwFCYRl(stringFromGTM, this, this, new QpOuCt(), null, map, jSONObject.toString(), PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.SILENT, PassbookSearchActivity.class.getName()));
            }
        }
    }

    public final void dJso1(String keyword) {
        try {
            HashMap map = new HashMap();
            map.put("screenName", PassbookSubwalletActivity.SCREEN_PASSBOOK);
            map.put("wallet_passbook_search_keyword", keyword);
            map.put("vertical_name", "WALLET");
            LzJQZf.aXYSYCVY("wallet_passbook_search_performed", map, this);
        } catch (Exception unused) {
        }
    }

    public final JSONArray e6J7pX(String textType) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.mFilterList;
        if (arrayList2 != null) {
            Intrinsics.checkNotNull(arrayList2);
            Iterator it2 = arrayList2.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                LU53BLP lu53blp = (LU53BLP) next;
                if (StringsKt.equals(lu53blp.dUI84(), textType, true)) {
                    Iterator it3 = lu53blp.rjljd6i().iterator();
                    Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                    while (it3.hasNext()) {
                        arrayList.add((Integer) it3.next());
                    }
                    break;
                }
            }
        }
        try {
            return new JSONArray(new Gson().toJson(arrayList));
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // com.paytmbank.walletnew.BZKpDF
    public void f4bPf() {
        if (this.isAllDataReceived) {
            SearchView searchView = this.mSearchView;
            d2pAT(String.valueOf(searchView != null ? searchView.getQuery() : null));
        }
    }

    @Override // com.paytmbank.walletnew.BZKpDF
    public void f6F84m(String url, JSONObject jsonObject, PBCJRTransaction PBCJRTransaction) {
        this.mPostUrl = url;
        this.mPostJson = jsonObject;
        this.mShouldPostButtonClick = true;
        d();
        vo5p9AUA();
    }

    public final void fdmP9GD() throws JSONException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String strAXYSYCVY;
        String strRjljd6i;
        String keyHex;
        ArrayList arrayList;
        String ivHex;
        String keyHex2;
        String ivHex2;
        String str = "";
        RelativeLayout relativeLayout = this.passbookLayout;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        uYRSwDm(0);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        String strQ1ORKN = NaInibRC.rjljd6i().q1ORKN();
        if (strQ1ORKN == null || (strAXYSYCVY = Lx1jI.aXYSYCVY(this, strQ1ORKN)) == null || !URLUtil.isValidUrl(strAXYSYCVY)) {
            return;
        }
        try {
            jSONObject2.put("userGuid", "");
            jSONObject2.put("startLimit", getMStartLimit());
            jSONObject2.put("lastLimit", 100);
            jSONObject.put("request", jSONObject2);
        } catch (JSONException unused) {
        }
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        String bankSSOToken = PassbookHelper.getImplListener().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            return;
        }
        map.put("ssotoken", strRjljd6i);
        map.put("Accept-Encoding", "gzip");
        WalletNetworkDataEncryption walletNetworkDataEncryption = WalletNetworkDataEncryption.INSTANCE;
        WalletEncryptedResult walletEncryptedResultAesEncrypt = walletNetworkDataEncryption.aesEncrypt(jSONObject2, true);
        jSONObject.put("request", walletEncryptedResultAesEncrypt != null ? walletEncryptedResultAesEncrypt.getPayload() : null);
        try {
            WalletAPIConstant walletAPIConstant = WalletAPIConstant.INSTANCE;
            String x_key = walletAPIConstant.getX_KEY();
            if (walletEncryptedResultAesEncrypt == null || (keyHex2 = walletEncryptedResultAesEncrypt.getKeyHex()) == null) {
                keyHex2 = "";
            }
            String strEncryptRSA = walletNetworkDataEncryption.encryptRSA(keyHex2);
            if (strEncryptRSA == null) {
                strEncryptRSA = "";
            }
            map.put(x_key, strEncryptRSA);
            String init_vector = walletAPIConstant.getINIT_VECTOR();
            if (walletEncryptedResultAesEncrypt == null || (ivHex2 = walletEncryptedResultAesEncrypt.getIvHex()) == null) {
                ivHex2 = "";
            }
            String strEncryptRSA2 = walletNetworkDataEncryption.encryptRSA(ivHex2);
            if (strEncryptRSA2 == null) {
                strEncryptRSA2 = "";
            }
            map.put(init_vector, strEncryptRSA2);
        } catch (Exception unused2) {
        }
        Lx1jI.cSLNcU("PVN", "----->URL :: " + strAXYSYCVY);
        Lx1jI.cSLNcU("PVN", "----->JSON :: " + jSONObject);
        PBCJRLedgerV2 pBCJRLedgerV2 = new PBCJRLedgerV2();
        if (walletEncryptedResultAesEncrypt == null || (keyHex = walletEncryptedResultAesEncrypt.getKeyHex()) == null) {
            keyHex = "";
        }
        pBCJRLedgerV2.setKey(keyHex);
        if (walletEncryptedResultAesEncrypt != null && (ivHex = walletEncryptedResultAesEncrypt.getIvHex()) != null) {
            str = ivHex;
        }
        pBCJRLedgerV2.setIv(str);
        if (Lx1jI.eGN7m5(this)) {
            Lx1jI.cSLNcU("PVN", "loadPassbookEntries() json :: " + jSONObject);
            HTkVBZ3.eszJ2B0a(getApplicationContext()).aXYSYCVY(new MwFCYRl(strAXYSYCVY, this, this, pBCJRLedgerV2, null, map, jSONObject.toString(), PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.SILENT, PassbookSearchActivity.class.getName()));
            uYRSwDm(0);
            return;
        }
        uYRSwDm(8);
        LinkedHashMap linkedHashMapCVesuPTl = cVesuPTl();
        this.transactioncategorymapListOffline = linkedHashMapCVesuPTl;
        if (linkedHashMapCVesuPTl != null) {
            Intrinsics.checkNotNull(linkedHashMapCVesuPTl);
            arrayList = (ArrayList) linkedHashMapCVesuPTl.get("all");
        } else {
            arrayList = new ArrayList();
        }
        if (arrayList == null || arrayList.size() <= 0) {
            jac3rpKK(new MwFCYRl(strAXYSYCVY, this, this, pBCJRLedgerV2, null, map, jSONObject.toString(), PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.SILENT, PassbookSearchActivity.class.getName()));
            return;
        }
        ArrayList arrayList2 = this.notifierList;
        if (arrayList2 != null) {
            Intrinsics.checkNotNull(arrayList2);
            Iterator it2 = arrayList2.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Kuh1mAB7 kuh1mAB7 = (Kuh1mAB7) it2.next();
                if (kuh1mAB7 != null) {
                    kuh1mAB7.v();
                }
            }
        }
    }

    public final void fuOP47Cb(int startlimit) {
        this.mStartLimit = startlimit;
    }

    public final void h() {
        String strRjljd6i;
        uYRSwDm(0);
        try {
            String stringFromGTM = PassbookHelper.getImplListener().getStringFromGTM(SDKConstants.CTA_ID_CHECK_BALANCE);
            this.mWalletUrl = stringFromGTM;
            if (stringFromGTM != null && URLUtil.isValidUrl(stringFromGTM)) {
                this.mWalletUrl = Lx1jI.aXYSYCVY(this, this.mWalletUrl);
                HashMap map = new HashMap();
                String bankSSOToken = PassbookHelper.getImplListener().getBankSSOToken();
                if (bankSSOToken != null && (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) != null) {
                    map.put("ssotoken", strRjljd6i);
                    map.put("Accept-Encoding", "gzip");
                    Lx1jI.cSLNcU("PVN", "SSO Token :: " + map.get("ssotoken"));
                    if (Lx1jI.eGN7m5(this)) {
                        HTkVBZ3.eszJ2B0a(getApplicationContext()).aXYSYCVY(new MwFCYRl(this.mWalletUrl, this, this, new FgkUs1(), null, map, null, PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.SILENT, PassbookSearchActivity.class.getName()));
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void i2VlO() {
        String strAXYSYCVY;
        String strRjljd6i;
        ArrayList arrayList;
        RelativeLayout relativeLayout = this.passbookLayout;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        uYRSwDm(0);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("userGuid", "");
            jSONObject2.put("startLimit", getMStartLimit());
            jSONObject2.put("lastLimit", 100);
            jSONObject.put("request", jSONObject2);
        } catch (JSONException unused) {
        }
        String strQLLw0g = NaInibRC.rjljd6i().qLLw0g();
        if (strQLLw0g != null && (strAXYSYCVY = Lx1jI.aXYSYCVY(this, strQLLw0g)) != null && URLUtil.isValidUrl(strAXYSYCVY)) {
            Lx1jI.cSLNcU("PVN", "----->URL :: " + strAXYSYCVY);
            Lx1jI.cSLNcU("PVN", "----->JSON :: " + jSONObject);
            HashMap map = new HashMap();
            map.put("Content-Type", "application/json");
            String bankSSOToken = PassbookHelper.getImplListener().getBankSSOToken();
            if (bankSSOToken != null && (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) != null) {
                map.put("ssotoken", strRjljd6i);
                map.put("Accept-Encoding", "gzip");
                if (Lx1jI.eGN7m5(this)) {
                    Lx1jI.cSLNcU("PVN", "loadPassbookEntries() json :: " + jSONObject);
                    HTkVBZ3.eszJ2B0a(getApplicationContext()).aXYSYCVY(new MwFCYRl(strAXYSYCVY, this, this, new QpOuCt(), null, map, jSONObject.toString(), PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.SILENT, PassbookSearchActivity.class.getName()));
                    uYRSwDm(0);
                    return;
                }
                uYRSwDm(8);
                LinkedHashMap linkedHashMapCVesuPTl = cVesuPTl();
                this.transactioncategorymapListOffline = linkedHashMapCVesuPTl;
                if (linkedHashMapCVesuPTl != null) {
                    Intrinsics.checkNotNull(linkedHashMapCVesuPTl);
                    arrayList = (ArrayList) linkedHashMapCVesuPTl.get("all");
                } else {
                    arrayList = new ArrayList();
                }
                if (arrayList == null || arrayList.size() <= 0) {
                    jac3rpKK(new MwFCYRl(strAXYSYCVY, this, this, new QpOuCt(), null, map, jSONObject.toString(), PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.SILENT, PassbookSearchActivity.class.getName()));
                    return;
                }
                ArrayList arrayList2 = this.notifierList;
                if (arrayList2 != null) {
                    Intrinsics.checkNotNull(arrayList2);
                    Iterator it2 = arrayList2.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        Kuh1mAB7 kuh1mAB7 = (Kuh1mAB7) it2.next();
                        if (kuh1mAB7 != null) {
                            kuh1mAB7.v();
                        }
                    }
                }
            }
        }
    }

    public final void iKLSkMU1(final ArrayList transactionList, final boolean isappendtolist) {
        if (transactionList != null) {
            if (transactionList.size() > 0 || getMStartLimit() > 0) {
                TextView textView = this.tvNoData;
                if (textView != null) {
                    textView.setVisibility(8);
                }
            } else {
                TextView textView2 = this.tvNoData;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
            }
            this.isAllDataReceived = transactionList.size() > 0;
            fuOP47Cb(getMStartLimit() + 100);
            Lx1jI.cSLNcU("PVN", "onResponse() :: PBCJRLedger" + transactionList.size());
            Thread thread = new Thread(new Runnable() { // from class: e9.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    PassbookSearchActivity.dUMDR3(transactionList, isappendtolist, this);
                }
            });
            if (this.executorService == null) {
                this.executorService = Executors.newFixedThreadPool(1);
            }
            ExecutorService executorService = this.executorService;
            if (executorService != null) {
                executorService.submit(thread);
            }
        }
    }

    public final void jMJwZ(String filterName) {
        String str;
        String str2;
        String str3;
        int i10 = this.mSubWalletType;
        if (i10 == -1) {
            return;
        }
        if (i10 == PassbookType.TOLL.getValue()) {
            str2 = "fastag_wallet_passbook_search_by_keyword_clicked";
            str3 = "/passbook/fastag-wallet/search";
            str = "fastag_wallet_passbook_search_transaction_filter_clicked";
        } else {
            str = null;
            str2 = null;
            str3 = null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(filterName);
        F2eIDhA8.ivfTYNl(this, str, str2, arrayList, null, str3);
    }

    public final void jac3rpKK(MwFCYRl request) {
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(this);
        mY3jR.setTitle(getResources().getString(KOcix7AQ.wallet_passbook_no_connection));
        mY3jR.osx7Pl0E(getResources().getString(KOcix7AQ.wallet_passbook_no_internet));
        mY3jR.qLLw0g(getResources().getString(KOcix7AQ.wallet_passbook_network_retry_yes), new N1vNRFSd(request));
        mY3jR.uYRSwDm();
    }

    public final void jbJcSKo() {
        this.pager = null;
        this.transactioncategorymapList = null;
        this.notifierList = null;
        this.executorService = null;
        System.gc();
    }

    @Override // com.paytmbank.walletnew.BZKpDF
    public void kD6QDVn(Kuh1mAB7 notifierList) {
        ArrayList arrayList = this.notifierList;
        if (arrayList != null) {
            arrayList.add(notifierList);
        }
    }

    public final void l() {
        try {
            Object systemService = getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            View currentFocus = getCurrentFocus();
            inputMethodManager.hideSoftInputFromWindow(currentFocus != null ? currentFocus.getWindowToken() : null, 0);
        } catch (Exception unused) {
        }
    }

    public final JSONArray ldrPnFf5() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.mSelectedFilterList;
        if (arrayList2 != null) {
            Intrinsics.checkNotNull(arrayList2);
            Iterator it2 = arrayList2.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                LU53BLP lu53blp = (LU53BLP) it2.next();
                if (Intrinsics.areEqual(lu53blp != null ? lu53blp.ivfTYNl() : null, "transaction")) {
                    ArrayList arrayListRjljd6i = lu53blp.rjljd6i();
                    Intrinsics.checkNotNullExpressionValue(arrayListRjljd6i, "getTxnCode(...)");
                    Iterator it3 = arrayListRjljd6i.iterator();
                    Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                    while (it3.hasNext()) {
                        Object next = it3.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        arrayList.add(Integer.valueOf(((Number) next).intValue()));
                    }
                }
            }
        }
        try {
            return new JSONArray(new Gson().toJson(arrayList));
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // com.paytmbank.walletnew.BZKpDF
    public boolean mWpOmnr5() {
        return true;
    }

    @Override // com.paytmbank.walletnew.BZKpDF
    public void n() throws JSONException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        fuOP47Cb(0);
        vjNfR5j();
        h();
    }

    public final void nQhc4EwB() {
        LinkedHashMap linkedHashMap = this.transactioncategorymapList;
        if (linkedHashMap != null) {
            Intrinsics.checkNotNull(linkedHashMap);
            linkedHashMap.clear();
            LinkedHashMap linkedHashMap2 = this.transactioncategorymapList;
            Intrinsics.checkNotNull(linkedHashMap2);
            utI2b6(linkedHashMap2);
        }
    }

    public final void nhkrxQ(Intent intent) {
        RelativeLayout relativeLayout;
        ViewPager viewPager;
        xINpNt2d();
        this.mISearchActivity = intent.getBooleanExtra("issearch", false);
        fuOP47Cb(0);
        this.passbookLayout = (RelativeLayout) findViewById(IN53Wicu.passbook_layout);
        this.passbookSearch = (LinearLayout) findViewById(IN53Wicu.passbook_search);
        this.pager = (ViewPager) findViewById(IN53Wicu.passbook_wallet_viewpager);
        try {
            HashMap map = new HashMap();
            map.put("wallet_screen_type", CJRConstants.GTM_EVENT_NEW_PASSBOOK_SCREEN);
            map.put("vertical_name", "WALLET");
            LzJQZf.aXYSYCVY("wallet_screen_loaded", map, getApplicationContext());
        } catch (Exception unused) {
        }
        E();
        if (!isFinishing() && (viewPager = this.pager) != null) {
            viewPager.setAdapter(new Xn3EJLX(getSupportFragmentManager(), CxQyMX.eszJ2B0a().aXYSYCVY(getResources().getStringArray(OSWQdga.wallet_passbook_search_tabs)), this));
        }
        ViewPager viewPager2 = this.pager;
        if (viewPager2 != null) {
            viewPager2.setVisibility(8);
        }
        ArrayList arrayList = this.mSelectedFilterList;
        if (arrayList != null) {
            Intrinsics.checkNotNull(arrayList);
            if (arrayList.size() > 0 && (relativeLayout = this.mListViewFilterContainer) != null) {
                relativeLayout.setVisibility(0);
            }
        }
        LinearLayout linearLayout = this.passbookSearch;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        RelativeLayout relativeLayout2 = this.passbookLayout;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
        SearchView searchView = this.mSearchView;
        if (searchView != null) {
            searchView.setIconified(false);
            SearchView searchView2 = this.mSearchView;
            if (searchView2 != null) {
                searchView2.clearFocus();
            }
        }
        if (intent.hasExtra("title")) {
            String stringExtra = getIntent().getStringExtra("title");
            if (stringExtra != null) {
                setTitle(stringExtra);
            }
        } else {
            String string = getString(KOcix7AQ.wallet_passbook_top_menu_passbook);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            setTitle(string);
        }
        this.mSubWalletType = intent.getIntExtra("sub_wallet_type", -1);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent intent) throws JSONException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        super.onActivityResult(requestCode, resultCode, intent);
        if ((requestCode == 3 || requestCode == 1234) && resultCode == -1) {
            xnFvJEz();
        }
    }

    @Override // com.paytmbank.walletnew.passbook.subWallet.IJRAddMoneyHelperListener
    public void onAddMoneyInvalidAmountEntered(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (TextUtils.isEmpty(error) || isFinishing()) {
            return;
        }
        Lx1jI.vX83xAS8(this, getString(KOcix7AQ.wallet_passbook_error), error);
    }

    @Override // com.paytmbank.walletnew.passbook.subWallet.IJRAddMoneyHelperListener
    public void onAddMoneyVerifyResponse(String appliedPromoCode) {
        Intrinsics.checkNotNullParameter(appliedPromoCode, "appliedPromoCode");
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        boolean z10;
        RelativeLayout relativeLayout;
        ArrayList arrayList = this.notifierList;
        boolean z11 = true;
        if (arrayList != null) {
            Intrinsics.checkNotNull(arrayList);
            if (arrayList.size() > 0) {
                ArrayList arrayList2 = this.notifierList;
                Intrinsics.checkNotNull(arrayList2);
                Iterator it2 = arrayList2.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                loop0: while (true) {
                    z10 = false;
                    while (true) {
                        if (!it2.hasNext()) {
                            break loop0;
                        }
                        Kuh1mAB7 kuh1mAB7 = (Kuh1mAB7) it2.next();
                        Intrinsics.checkNotNull(kuh1mAB7);
                        if (kuh1mAB7.idA9qq() || z10) {
                            z10 = true;
                        }
                    }
                }
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        ViewPager viewPager = this.pager;
        if (viewPager == null || viewPager.getVisibility() != 0) {
            z11 = z10;
        } else {
            ArrayList arrayList3 = this.mSelectedFilterList;
            if (arrayList3 != null) {
                Intrinsics.checkNotNull(arrayList3);
                if (arrayList3.size() > 0 && (relativeLayout = this.mListViewFilterContainer) != null) {
                    relativeLayout.setVisibility(0);
                }
            }
            LinearLayout linearLayout = this.passbookSearch;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            ViewPager viewPager2 = this.pager;
            if (viewPager2 != null) {
                viewPager2.setVisibility(8);
            }
            TextView textView = this.tvNoData;
            if (textView != null) {
                textView.setVisibility(8);
            }
        }
        if (z11) {
            return;
        }
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        if (v10.getId() == IN53Wicu.btn_search) {
            fuOP47Cb(0);
            SearchView searchView = this.mSearchView;
            d2pAT(String.valueOf(searchView != null ? searchView.getQuery() : null));
        }
    }

    @Override // com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        R4Fn7SA.eszJ2B0a.aXYSYCVY(this, fc6oya3h.RFQ3AA8.eLbhX59K(this, GOEop.app_theme_color), true);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        setContentView(UpCEL.wallet_pass_activity_module_passbook_search);
        this.executorService = Executors.newFixedThreadPool(1);
        nhkrxQ(intent);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        MenuInflater menuInflater = getMenuInflater();
        Intrinsics.checkNotNullExpressionValue(menuInflater, "getMenuInflater(...)");
        menuInflater.inflate(BdD6v.wallet_pass_passbookmenu, menu);
        MenuItem menuItemFindItem = menu.findItem(IN53Wicu.action_passbook_search);
        this.mSearchMenuItem = menuItemFindItem;
        View viewAXYSYCVY = PGzD6265.aXYSYCVY(menuItemFindItem);
        SearchView searchView = viewAXYSYCVY instanceof SearchView ? (SearchView) viewAXYSYCVY : null;
        this.mSearchView = searchView;
        if (searchView != null) {
            searchView.setQueryHint(getResources().getString(KOcix7AQ.wallet_passbook_search));
        }
        MenuItem menuItem = this.mSearchMenuItem;
        if (menuItem != null) {
            menuItem.setShowAsAction(2);
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        jbJcSKo();
    }

    @Override // com.paytmbank.walletnew.SKLHgO6
    public void onErrorResponse(int statusCode, PBNetworkDataModel model, PBNetworkCustomError error) {
        sRtu3PUY();
        LiQxZ8.eszJ2B0a.eLbhX59K(this, error, PassbookSearchActivity.class.getSimpleName());
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        RelativeLayout relativeLayout;
        Intrinsics.checkNotNullParameter(item, "item");
        int itemId = item.getItemId();
        if (itemId != IN53Wicu.home) {
            if (itemId == IN53Wicu.action_passbook_search) {
                return true;
            }
            return super.onOptionsItemSelected(item);
        }
        ViewPager viewPager = this.pager;
        if (viewPager == null || viewPager.getVisibility() != 0) {
            onBackPressed();
        } else {
            ArrayList arrayList = this.mSelectedFilterList;
            if (arrayList != null) {
                Integer numValueOf = Integer.valueOf(arrayList.size());
                Intrinsics.checkNotNull(numValueOf);
                if (numValueOf.intValue() > 0 && (relativeLayout = this.mListViewFilterContainer) != null) {
                    relativeLayout.setVisibility(0);
                }
            }
            LinearLayout linearLayout = this.passbookSearch;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            ViewPager viewPager2 = this.pager;
            if (viewPager2 != null) {
                viewPager2.setVisibility(8);
            }
            TextView textView = this.tvNoData;
            if (textView != null) {
                textView.setVisibility(8);
            }
        }
        return true;
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        c7YX1WU9(menu);
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        PassbookHelper.getImplListener().initializeAddMoneyHelper();
        PassbookHelper.getImplListener().getOnAttachToFragment(this, this);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        PassbookHelper.getImplListener().getOnDetachFromFragment();
        super.onStop();
    }

    @Override // com.paytmbank.walletnew.BZKpDF
    public String osx7Pl0E(String fromFormat, String toFormat, String time) {
        try {
            return new SimpleDateFormat(toFormat).format(new SimpleDateFormat(fromFormat, Locale.ENGLISH).parse(time));
        } catch (Exception unused) {
            return "";
        }
    }

    public final void pLwVUFgf(String url, JSONObject jsonObject, String walletSsoToken) {
        String strAXYSYCVY = Lx1jI.aXYSYCVY(this, url);
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("ssotoken", walletSsoToken);
        map.put("Accept-Encoding", "gzip");
        String string = jsonObject != null ? jsonObject.toString() : null;
        Lx1jI.cSLNcU("PVN", "----> URL ::" + strAXYSYCVY);
        Lx1jI.cSLNcU("PVN", "----> JSON ::" + string);
        if (URLUtil.isValidUrl(strAXYSYCVY)) {
            if (Lx1jI.eGN7m5(this)) {
                uYRSwDm(0);
                HTkVBZ3.eszJ2B0a(this).aXYSYCVY(new MwFCYRl(strAXYSYCVY, this, this, new ANa7XE(), null, map, string, PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.SILENT, PassbookSearchActivity.class.getName()));
            } else {
                uYRSwDm(4);
                jac3rpKK(new MwFCYRl(strAXYSYCVY, this, this, new ANa7XE(), null, map, string, PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.SILENT, PassbookSearchActivity.class.getName()));
            }
        }
    }

    public final void pShAnnp() {
        CustomToggleButton customToggleButton = this.mFilterPaytmcashBack;
        if (customToggleButton != null) {
            customToggleButton.setChecked(false);
        }
        CustomToggleButton customToggleButton2 = this.mFilterPaytmcashBack;
        if (customToggleButton2 != null) {
            customToggleButton2.setText(getString(KOcix7AQ.wallet_passbook_paytm_cashback));
        }
        CustomToggleButton customToggleButton3 = this.mFilterSentToBank;
        if (customToggleButton3 != null) {
            customToggleButton3.setChecked(false);
        }
        CustomToggleButton customToggleButton4 = this.mFilterSentToBank;
        if (customToggleButton4 != null) {
            customToggleButton4.setText(getString(KOcix7AQ.wallet_passbook_sent_to_bank));
        }
        CustomToggleButton customToggleButton5 = this.mFilterRefund;
        if (customToggleButton5 != null) {
            customToggleButton5.setChecked(false);
        }
        CustomToggleButton customToggleButton6 = this.mFilterRefund;
        if (customToggleButton6 != null) {
            customToggleButton6.setText(getString(KOcix7AQ.wallet_passbook_refund));
        }
        CustomToggleButton customToggleButton7 = this.mFilterCashSent;
        if (customToggleButton7 != null) {
            customToggleButton7.setChecked(false);
        }
        CustomToggleButton customToggleButton8 = this.mFilterCashSent;
        if (customToggleButton8 != null) {
            customToggleButton8.setText(getString(KOcix7AQ.wallet_passbook_paytm_cash_sent));
        }
        CustomToggleButton customToggleButton9 = this.mFilterPaidForOrder;
        if (customToggleButton9 != null) {
            customToggleButton9.setChecked(false);
        }
        CustomToggleButton customToggleButton10 = this.mFilterPaidForOrder;
        if (customToggleButton10 != null) {
            customToggleButton10.setText(getString(KOcix7AQ.wallet_passbook_paid_for_orders));
        }
        CustomToggleButton customToggleButton11 = this.mFilterCashReceived;
        if (customToggleButton11 != null) {
            customToggleButton11.setChecked(false);
        }
        CustomToggleButton customToggleButton12 = this.mFilterCashReceived;
        if (customToggleButton12 != null) {
            customToggleButton12.setText(getString(KOcix7AQ.wallet_passbook_paytm_cash_received));
        }
        CustomToggleButton customToggleButton13 = this.mFilterMoneyAdded;
        if (customToggleButton13 != null) {
            customToggleButton13.setChecked(false);
        }
        CustomToggleButton customToggleButton14 = this.mFilterMoneyAdded;
        if (customToggleButton14 != null) {
            customToggleButton14.setText(getString(KOcix7AQ.wallet_passbook_money_added));
        }
        CustomToggleButton customToggleButton15 = this.mFilterFailed;
        if (customToggleButton15 != null) {
            customToggleButton15.setChecked(false);
        }
        CustomToggleButton customToggleButton16 = this.mFilterFailed;
        if (customToggleButton16 != null) {
            customToggleButton16.setText(getString(KOcix7AQ.wallet_passbook_failed_transaction));
        }
        CustomToggleButton customToggleButton17 = this.mFilterPending;
        if (customToggleButton17 != null) {
            customToggleButton17.setChecked(false);
        }
        CustomToggleButton customToggleButton18 = this.mFilterPending;
        if (customToggleButton18 != null) {
            customToggleButton18.setText(getString(KOcix7AQ.wallet_passbook_pending));
        }
        CustomToggleButton customToggleButton19 = this.mFilterSuccesfull;
        if (customToggleButton19 != null) {
            customToggleButton19.setChecked(false);
        }
        CustomToggleButton customToggleButton20 = this.mFilterSuccesfull;
        if (customToggleButton20 != null) {
            customToggleButton20.setText(getString(KOcix7AQ.wallet_passbook_successfull));
        }
        TextView textView = this.tvNoData;
        if (textView != null) {
            textView.setVisibility(8);
        }
        this.isAllDataReceived = false;
        ViewPager viewPager = this.pager;
        if (viewPager == null || viewPager.getVisibility() != 0) {
            return;
        }
        SearchView searchView = this.mSearchView;
        if (String.valueOf(searchView != null ? searchView.getQuery() : null).length() > 0) {
            fuOP47Cb(0);
            SearchView searchView2 = this.mSearchView;
            d2pAT(String.valueOf(searchView2 != null ? searchView2.getQuery() : null));
            return;
        }
        LinearLayout linearLayout = this.passbookSearch;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        ViewPager viewPager2 = this.pager;
        if (viewPager2 != null) {
            viewPager2.setVisibility(8);
        }
    }

    @Override // com.paytmbank.walletnew.BZKpDF
    public boolean qLLw0g() {
        return true;
    }

    public final void qfNLGfG(String tab, ArrayList tabrowlist) {
        Intrinsics.checkNotNullParameter(tabrowlist, "tabrowlist");
        if (isFinishing()) {
            return;
        }
        if (this.transactioncategorymapList == null) {
            this.transactioncategorymapList = new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = this.transactioncategorymapList;
        Intrinsics.checkNotNull(linkedHashMap);
        ArrayList arrayList = (ArrayList) linkedHashMap.get(tab);
        if (arrayList != null) {
            tabrowlist.addAll(0, arrayList);
        }
        LinkedHashMap linkedHashMap2 = this.transactioncategorymapList;
        Intrinsics.checkNotNull(linkedHashMap2);
        linkedHashMap2.put(tab, tabrowlist);
        LinkedHashMap linkedHashMap3 = this.transactioncategorymapList;
        Intrinsics.checkNotNull(linkedHashMap3);
        utI2b6(linkedHashMap3);
    }

    public final void sRtu3PUY() {
        ProgressDialog progressDialog = this.mProgressDialog;
        if (progressDialog == null || !progressDialog.isShowing() || isFinishing()) {
            return;
        }
        ProgressDialog progressDialog2 = this.mProgressDialog;
        if (progressDialog2 != null) {
            progressDialog2.dismiss();
        }
        this.mProgressDialog = null;
    }

    @Override // android.app.Activity
    public void setTitle(CharSequence title) {
        Intrinsics.checkNotNullParameter(title, "title");
        TextView textView = this.heading;
        if (textView != null) {
            textView.setText(title);
        }
    }

    public final void showSessionTimeoutAlert() {
        LiQxZ8.eszJ2B0a.aXYSYCVY(this, PassbookSearchActivity.class.getName(), null, new PBNetworkCustomError(), false, true);
    }

    @Override // com.paytmbank.walletnew.BZKpDF
    public void smw6jwGK(Kuh1mAB7 notifierList) {
        ArrayList arrayList = this.notifierList;
        if (arrayList != null) {
            arrayList.remove(notifierList);
        }
    }

    public final JSONArray t6vEnjR(String textType) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.mFilterList;
        if (arrayList2 != null) {
            Intrinsics.checkNotNull(arrayList2);
            Iterator it2 = arrayList2.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                LU53BLP lu53blp = (LU53BLP) next;
                if (StringsKt.equals(lu53blp.dUI84(), textType, true)) {
                    arrayList.add(lu53blp.eszJ2B0a());
                    break;
                }
            }
        }
        try {
            return new JSONArray(new Gson().toJson(arrayList));
        } catch (JSONException unused) {
            return null;
        }
    }

    public final void u() {
        try {
            Dialog dialog = this.mProgressDialogModalButton;
            if (dialog != null) {
                Intrinsics.checkNotNull(dialog);
                if (dialog.isShowing()) {
                    Dialog dialog2 = this.mProgressDialogModalButton;
                    Intrinsics.checkNotNull(dialog2);
                    dialog2.dismiss();
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void unpHX(ANa7XE ledgerResponse) {
        if (ledgerResponse != null) {
            Lx1jI.vX83xAS8(this, null, ledgerResponse.a());
        }
    }

    public final void utI2b6(LinkedHashMap ledger) {
        String json = new Gson().toJson(ledger, new f().getType());
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        AZpXlk8.eszJ2B0a.zPJpxWz(getApplicationContext(), "passbook_offline", json, true);
    }

    public final void v5dmPkk(String amount) {
        new PIpdEzP(this, amount, new Y1YjOjK6() { // from class: e9.LNd998w
            @Override // com.paytmbank.walletnew.Y1YjOjK6
            public final void a(String str) {
                PassbookSearchActivity.jLPNJQ(str);
            }
        }).show();
    }

    public final void v8p4FNN(String filterName) {
        jMJwZ(filterName);
        try {
            HashMap map = new HashMap();
            map.put("new_wallet_screen_type", CJRConstants.GTM_EVENT_NEW_PASSBOOK_SCREEN);
            map.put("new_wallet_passbook_filter_name", filterName);
            map.put("vertical_name", "WALLET");
            LzJQZf.aXYSYCVY("new_wallet_passbook_filter_selected", map, this);
        } catch (Exception unused) {
        }
    }

    @Override // com.paytmbank.walletnew.BZKpDF
    public void vjNfR5j() throws JSONException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (AuAu3wwL.eszJ2B0a.eszJ2B0a(this)) {
            fdmP9GD();
        } else {
            i2VlO();
        }
    }

    public final Unit vo5p9AUA() {
        if (TextUtils.isEmpty(AZpXlk8.eszJ2B0a.zDWsfFRp(getApplicationContext(), "sso_token=", "", true))) {
            sRtu3PUY();
            showSessionTimeoutAlert();
        } else {
            PassbookHelper.getImplListener().getWalletTokenFromJarvis(this, new XbU7b(), PBCommonNetworkCall.VerticalId.PB_WALLET);
        }
        return Unit.INSTANCE;
    }

    public final void vzUOf(PBCJRLedgerV2 ledger, boolean isappendtolist) {
        ArrayList<PBCJRTransaction> arrayList;
        if (ledger == null || (arrayList = ledger.getTransactionList()) == null) {
            arrayList = new ArrayList<>();
        }
        iKLSkMU1(arrayList, isappendtolist);
    }

    public final void xDFeab8G(QpOuCt ledger, boolean isappendtolist) {
        ArrayList arrayListB;
        if (ledger == null || (arrayListB = ledger.b()) == null) {
            return;
        }
        iKLSkMU1(arrayListB, isappendtolist);
    }

    public final void xINpNt2d() {
        Toolbar toolbar = (Toolbar) findViewById(IN53Wicu.toolbar);
        this.toolbar = toolbar;
        if (toolbar != null) {
            toolbar.setTitle(KOcix7AQ.wallet_passbook_top_menu_passbook);
        }
        setSupportActionBar(this.toolbar);
        Toolbar toolbar2 = this.toolbar;
        if (toolbar2 != null) {
            toolbar2.setNavigationIcon(VxC6IxVA.pb_wallet_arrow_with_tail_left);
        }
        Toolbar toolbar3 = this.toolbar;
        this.heading = toolbar3 != null ? (TextView) toolbar3.findViewById(IN53Wicu.toolbar_title) : null;
        Toolbar toolbar4 = this.toolbar;
        if (toolbar4 != null) {
            toolbar4.setNavigationOnClickListener(new View.OnClickListener() { // from class: e9.RFQ3AA8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PassbookSearchActivity.rVVCuD(this.njNibPNp, view);
                }
            });
        }
    }

    public final void xnFvJEz() throws JSONException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        fuOP47Cb(0);
        vjNfR5j();
        h();
    }

    public final void ytgMq() {
        try {
            SearchView searchView = this.mSearchView;
            if (searchView != null) {
                searchView.clearFocus();
            }
            l();
        } catch (Exception unused) {
        }
    }

    public final JSONArray z8FYmQ() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.mSelectedFilterList;
        if (arrayList2 != null) {
            Intrinsics.checkNotNull(arrayList2);
            Iterator it2 = arrayList2.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                LU53BLP lu53blp = (LU53BLP) it2.next();
                if (Intrinsics.areEqual(lu53blp != null ? lu53blp.ivfTYNl() : null, "status")) {
                    arrayList.add(lu53blp.eszJ2B0a());
                }
            }
        }
        try {
            return new JSONArray(new Gson().toJson(arrayList));
        } catch (JSONException unused) {
            return null;
        }
    }

    public final void E() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayListRjljd6i;
        ArrayList arrayListRjljd6i2;
        ArrayList arrayListRjljd6i3;
        ArrayList arrayList5;
        ArrayList arrayListRjljd6i4;
        ArrayList arrayList6;
        ArrayList arrayListRjljd6i5;
        ArrayList arrayList7;
        ArrayList arrayListRjljd6i6;
        ArrayList arrayList8;
        ArrayList arrayListRjljd6i7;
        ArrayList arrayListRjljd6i8;
        ArrayList arrayList9;
        ArrayList arrayListRjljd6i9;
        ArrayList arrayList10;
        ArrayList arrayListRjljd6i10;
        TextView textView = (TextView) findViewById(IN53Wicu.tvNoData);
        this.tvNoData = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        this.mListViewFilteredBy = (CJRHorizontalListView) findViewById(IN53Wicu.list_filter_by);
        this.mListViewFilterContainer = (RelativeLayout) findViewById(IN53Wicu.list_filter_container);
        View viewFindViewById = findViewById(IN53Wicu.lyt_close_filter);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById;
        this.mGridUnit = Lx1jI.yRR2N(this);
        CJRHorizontalListView cJRHorizontalListView = this.mListViewFilteredBy;
        if (cJRHorizontalListView != null) {
            int i10 = this.mWidgetPadding;
            cJRHorizontalListView.setPadding(i10, i10, i10, i10);
        }
        CJRHorizontalListView cJRHorizontalListView2 = this.mListViewFilteredBy;
        if (cJRHorizontalListView2 != null) {
            cJRHorizontalListView2.setDividerWidth(this.mWidgetPadding);
        }
        this.mWidgetPadding = this.mGridUnit / 2;
        Button button = (Button) findViewById(IN53Wicu.btn_search);
        this.mSearchButton = button;
        if (button != null) {
            button.setVisibility(8);
        }
        Button button2 = this.mSearchButton;
        if (button2 != null) {
            button2.setOnClickListener(this);
        }
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: e9.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PassbookSearchActivity.tsE7SX(this.njNibPNp, view);
            }
        });
        this.mFilterList = new ArrayList();
        this.mSelectedFilterList = new ArrayList();
        int i11 = IN53Wicu.btn_toggle_paytm_cashback;
        this.mFilterPaytmcashBack = (CustomToggleButton) findViewById(i11);
        LU53BLP lu53blp = new LU53BLP();
        this.mFilterPaytmcashBackFilter = lu53blp;
        lu53blp.aXYSYCVY(i11);
        LU53BLP lu53blp2 = this.mFilterPaytmcashBackFilter;
        if (lu53blp2 != null) {
            lu53blp2.oZ7qYn(getString(KOcix7AQ.wallet_passbook_paytm_cashback));
        }
        CustomToggleButton customToggleButton = this.mFilterPaytmcashBack;
        if (customToggleButton != null) {
            customToggleButton.setText(getString(KOcix7AQ.wallet_passbook_paytm_cashback));
        }
        LU53BLP lu53blp3 = this.mFilterPaytmcashBackFilter;
        if (lu53blp3 != null) {
            lu53blp3.osx7Pl0E("transaction");
        }
        LU53BLP lu53blp4 = this.mFilterPaytmcashBackFilter;
        if (lu53blp4 != null && (arrayListRjljd6i10 = lu53blp4.rjljd6i()) != null) {
            arrayListRjljd6i10.add(Integer.valueOf(Integer.parseInt("7")));
        }
        LU53BLP lu53blp5 = this.mFilterPaytmcashBackFilter;
        if (lu53blp5 != null) {
            lu53blp5.zDWsfFRp(false);
        }
        LU53BLP lu53blp6 = this.mFilterPaytmcashBackFilter;
        if (lu53blp6 != null && (arrayList10 = this.mFilterList) != null) {
            Intrinsics.checkNotNull(lu53blp6);
            arrayList10.add(lu53blp6);
        }
        CustomToggleButton customToggleButton2 = this.mFilterPaytmcashBack;
        if (customToggleButton2 != null) {
            customToggleButton2.setOnCheckedChangeListener(this.mCheckedChangeListener);
        }
        int i12 = IN53Wicu.btn_toggle_paytm_sent_to_bank;
        this.mFilterSentToBank = (CustomToggleButton) findViewById(i12);
        LU53BLP lu53blp7 = new LU53BLP();
        this.mFilterSentToBankFilter = lu53blp7;
        lu53blp7.aXYSYCVY(i12);
        LU53BLP lu53blp8 = this.mFilterSentToBankFilter;
        if (lu53blp8 != null) {
            lu53blp8.oZ7qYn(getString(KOcix7AQ.wallet_passbook_sent_to_bank));
        }
        CustomToggleButton customToggleButton3 = this.mFilterSentToBank;
        if (customToggleButton3 != null) {
            customToggleButton3.setText(getString(KOcix7AQ.wallet_passbook_sent_to_bank));
        }
        LU53BLP lu53blp9 = this.mFilterSentToBankFilter;
        if (lu53blp9 != null) {
            lu53blp9.osx7Pl0E("transaction");
        }
        LU53BLP lu53blp10 = this.mFilterSentToBankFilter;
        if (lu53blp10 != null && (arrayListRjljd6i9 = lu53blp10.rjljd6i()) != null) {
            arrayListRjljd6i9.add(Integer.valueOf(Integer.parseInt("29")));
        }
        LU53BLP lu53blp11 = this.mFilterSentToBankFilter;
        if (lu53blp11 != null) {
            lu53blp11.zDWsfFRp(false);
        }
        LU53BLP lu53blp12 = this.mFilterSentToBankFilter;
        if (lu53blp12 != null && (arrayList9 = this.mFilterList) != null) {
            Intrinsics.checkNotNull(lu53blp12);
            arrayList9.add(lu53blp12);
        }
        CustomToggleButton customToggleButton4 = this.mFilterSentToBank;
        if (customToggleButton4 != null) {
            customToggleButton4.setOnCheckedChangeListener(this.mCheckedChangeListener);
        }
        int i13 = IN53Wicu.btn_toggle_refund;
        CustomToggleButton customToggleButton5 = (CustomToggleButton) findViewById(i13);
        this.mFilterRefund = customToggleButton5;
        if (customToggleButton5 != null) {
            customToggleButton5.setOnCheckedChangeListener(this.mCheckedChangeListener);
        }
        LU53BLP lu53blp13 = new LU53BLP();
        this.mFilterRefundFilter = lu53blp13;
        lu53blp13.aXYSYCVY(i13);
        LU53BLP lu53blp14 = this.mFilterRefundFilter;
        if (lu53blp14 != null) {
            lu53blp14.oZ7qYn(getString(KOcix7AQ.wallet_passbook_refund));
        }
        CustomToggleButton customToggleButton6 = this.mFilterRefund;
        if (customToggleButton6 != null) {
            customToggleButton6.setText(getString(KOcix7AQ.wallet_passbook_refund));
        }
        LU53BLP lu53blp15 = this.mFilterRefundFilter;
        if (lu53blp15 != null) {
            lu53blp15.osx7Pl0E("transaction");
        }
        LU53BLP lu53blp16 = this.mFilterRefundFilter;
        if (lu53blp16 != null && (arrayListRjljd6i8 = lu53blp16.rjljd6i()) != null) {
            arrayListRjljd6i8.add(Integer.valueOf(Integer.parseInt("2")));
        }
        LU53BLP lu53blp17 = this.mFilterRefundFilter;
        if (lu53blp17 != null && (arrayListRjljd6i7 = lu53blp17.rjljd6i()) != null) {
            arrayListRjljd6i7.add(Integer.valueOf(Integer.parseInt("3")));
        }
        LU53BLP lu53blp18 = this.mFilterRefundFilter;
        if (lu53blp18 != null) {
            lu53blp18.zDWsfFRp(false);
        }
        LU53BLP lu53blp19 = this.mFilterRefundFilter;
        if (lu53blp19 != null && (arrayList8 = this.mFilterList) != null) {
            Intrinsics.checkNotNull(lu53blp19);
            arrayList8.add(lu53blp19);
        }
        int i14 = IN53Wicu.btn_toggle_paytm_cash_sent;
        CustomToggleButton customToggleButton7 = (CustomToggleButton) findViewById(i14);
        this.mFilterCashSent = customToggleButton7;
        if (customToggleButton7 != null) {
            customToggleButton7.setOnCheckedChangeListener(this.mCheckedChangeListener);
        }
        LU53BLP lu53blp20 = new LU53BLP();
        this.mFilterCashSentFilter = lu53blp20;
        lu53blp20.aXYSYCVY(i14);
        LU53BLP lu53blp21 = this.mFilterCashSentFilter;
        if (lu53blp21 != null) {
            lu53blp21.oZ7qYn(getString(KOcix7AQ.wallet_passbook_paytm_cash_sent));
        }
        CustomToggleButton customToggleButton8 = this.mFilterCashSent;
        if (customToggleButton8 != null) {
            customToggleButton8.setText(getString(KOcix7AQ.wallet_passbook_paytm_cash_sent));
        }
        LU53BLP lu53blp22 = this.mFilterCashSentFilter;
        if (lu53blp22 != null) {
            lu53blp22.osx7Pl0E("transaction");
        }
        LU53BLP lu53blp23 = this.mFilterCashSentFilter;
        if (lu53blp23 != null && (arrayListRjljd6i6 = lu53blp23.rjljd6i()) != null) {
            arrayListRjljd6i6.add(Integer.valueOf(Integer.parseInt("5")));
        }
        LU53BLP lu53blp24 = this.mFilterCashSentFilter;
        if (lu53blp24 != null) {
            lu53blp24.zDWsfFRp(false);
        }
        LU53BLP lu53blp25 = this.mFilterCashSentFilter;
        if (lu53blp25 != null && (arrayList7 = this.mFilterList) != null) {
            Intrinsics.checkNotNull(lu53blp25);
            arrayList7.add(lu53blp25);
        }
        int i15 = IN53Wicu.btn_toggle_paytm_paid_for_order;
        CustomToggleButton customToggleButton9 = (CustomToggleButton) findViewById(i15);
        this.mFilterPaidForOrder = customToggleButton9;
        if (customToggleButton9 != null) {
            customToggleButton9.setOnCheckedChangeListener(this.mCheckedChangeListener);
        }
        LU53BLP lu53blp26 = new LU53BLP();
        this.mFilterPaidForOrderFilter = lu53blp26;
        lu53blp26.aXYSYCVY(i15);
        LU53BLP lu53blp27 = this.mFilterPaidForOrderFilter;
        if (lu53blp27 != null) {
            lu53blp27.oZ7qYn(getString(KOcix7AQ.wallet_passbook_paid_for_orders));
        }
        CustomToggleButton customToggleButton10 = this.mFilterPaidForOrder;
        if (customToggleButton10 != null) {
            customToggleButton10.setText(getString(KOcix7AQ.wallet_passbook_paid_for_orders));
        }
        LU53BLP lu53blp28 = this.mFilterPaidForOrderFilter;
        if (lu53blp28 != null) {
            lu53blp28.osx7Pl0E("transaction");
        }
        LU53BLP lu53blp29 = this.mFilterPaidForOrderFilter;
        if (lu53blp29 != null && (arrayListRjljd6i5 = lu53blp29.rjljd6i()) != null) {
            arrayListRjljd6i5.add(Integer.valueOf(Integer.parseInt("1")));
        }
        LU53BLP lu53blp30 = this.mFilterPaidForOrderFilter;
        if (lu53blp30 != null) {
            lu53blp30.zDWsfFRp(false);
        }
        LU53BLP lu53blp31 = this.mFilterPaidForOrderFilter;
        if (lu53blp31 != null && (arrayList6 = this.mFilterList) != null) {
            Intrinsics.checkNotNull(lu53blp31);
            arrayList6.add(lu53blp31);
        }
        int i16 = IN53Wicu.btn_toggle_paytm_cash_received;
        CustomToggleButton customToggleButton11 = (CustomToggleButton) findViewById(i16);
        this.mFilterCashReceived = customToggleButton11;
        if (customToggleButton11 != null) {
            customToggleButton11.setOnCheckedChangeListener(this.mCheckedChangeListener);
        }
        LU53BLP lu53blp32 = new LU53BLP();
        this.mFilterCashReceivedFilter = lu53blp32;
        lu53blp32.aXYSYCVY(i16);
        LU53BLP lu53blp33 = this.mFilterCashReceivedFilter;
        if (lu53blp33 != null) {
            lu53blp33.oZ7qYn(getString(KOcix7AQ.wallet_passbook_paytm_cash_received));
        }
        CustomToggleButton customToggleButton12 = this.mFilterCashReceived;
        if (customToggleButton12 != null) {
            customToggleButton12.setText(getString(KOcix7AQ.wallet_passbook_paytm_cash_received));
        }
        LU53BLP lu53blp34 = this.mFilterCashReceivedFilter;
        if (lu53blp34 != null) {
            lu53blp34.osx7Pl0E("transaction");
        }
        LU53BLP lu53blp35 = this.mFilterCashReceivedFilter;
        if (lu53blp35 != null && (arrayListRjljd6i4 = lu53blp35.rjljd6i()) != null) {
            arrayListRjljd6i4.add(Integer.valueOf(Integer.parseInt(fsCaRAQgJwKsm.ber)));
        }
        LU53BLP lu53blp36 = this.mFilterCashReceivedFilter;
        if (lu53blp36 != null) {
            lu53blp36.zDWsfFRp(false);
        }
        LU53BLP lu53blp37 = this.mFilterCashReceivedFilter;
        if (lu53blp37 != null && (arrayList5 = this.mFilterList) != null) {
            Intrinsics.checkNotNull(lu53blp37);
            arrayList5.add(lu53blp37);
        }
        int i17 = IN53Wicu.btn_toggle_money_added;
        CustomToggleButton customToggleButton13 = (CustomToggleButton) findViewById(i17);
        this.mFilterMoneyAdded = customToggleButton13;
        if (customToggleButton13 != null) {
            customToggleButton13.setOnCheckedChangeListener(this.mCheckedChangeListener);
        }
        LU53BLP lu53blp38 = new LU53BLP();
        this.mFilterMoneyAddedFilter = lu53blp38;
        lu53blp38.aXYSYCVY(i17);
        LU53BLP lu53blp39 = this.mFilterMoneyAddedFilter;
        if (lu53blp39 != null) {
            lu53blp39.oZ7qYn(getString(KOcix7AQ.wallet_passbook_money_added));
        }
        CustomToggleButton customToggleButton14 = this.mFilterMoneyAdded;
        if (customToggleButton14 != null) {
            customToggleButton14.setText(getString(KOcix7AQ.wallet_passbook_money_added));
        }
        LU53BLP lu53blp40 = this.mFilterMoneyAddedFilter;
        if (lu53blp40 != null) {
            lu53blp40.osx7Pl0E("transaction");
        }
        LU53BLP lu53blp41 = this.mFilterMoneyAddedFilter;
        if (lu53blp41 != null && (arrayListRjljd6i3 = lu53blp41.rjljd6i()) != null) {
            arrayListRjljd6i3.add(Integer.valueOf(Integer.parseInt("4")));
        }
        LU53BLP lu53blp42 = this.mFilterMoneyAddedFilter;
        if (lu53blp42 != null && (arrayListRjljd6i2 = lu53blp42.rjljd6i()) != null) {
            arrayListRjljd6i2.add(Integer.valueOf(Integer.parseInt(SFMiYa.ORDER_ITEM_STATUS_SUCCESSFUL)));
        }
        LU53BLP lu53blp43 = this.mFilterMoneyAddedFilter;
        if (lu53blp43 != null && (arrayListRjljd6i = lu53blp43.rjljd6i()) != null) {
            arrayListRjljd6i.add(Integer.valueOf(Integer.parseInt("36")));
        }
        LU53BLP lu53blp44 = this.mFilterMoneyAddedFilter;
        if (lu53blp44 != null) {
            lu53blp44.zDWsfFRp(false);
        }
        LU53BLP lu53blp45 = this.mFilterMoneyAddedFilter;
        if (lu53blp45 != null && (arrayList4 = this.mFilterList) != null) {
            Intrinsics.checkNotNull(lu53blp45);
            arrayList4.add(lu53blp45);
        }
        int i18 = IN53Wicu.btn_toggle_failed;
        CustomToggleButton customToggleButton15 = (CustomToggleButton) findViewById(i18);
        this.mFilterFailed = customToggleButton15;
        if (customToggleButton15 != null) {
            customToggleButton15.setOnCheckedChangeListener(this.mCheckedChangeListener);
        }
        LU53BLP lu53blp46 = new LU53BLP();
        this.mFilterFailedFilter = lu53blp46;
        lu53blp46.aXYSYCVY(i18);
        LU53BLP lu53blp47 = this.mFilterFailedFilter;
        if (lu53blp47 != null) {
            lu53blp47.oZ7qYn(getString(KOcix7AQ.wallet_passbook_failed_transaction));
        }
        CustomToggleButton customToggleButton16 = this.mFilterFailed;
        if (customToggleButton16 != null) {
            customToggleButton16.setText(getString(KOcix7AQ.wallet_passbook_failed_transaction));
        }
        LU53BLP lu53blp48 = this.mFilterFailedFilter;
        if (lu53blp48 != null) {
            lu53blp48.osx7Pl0E("status");
        }
        LU53BLP lu53blp49 = this.mFilterFailedFilter;
        if (lu53blp49 != null) {
            lu53blp49.eLbhX59K("FAILURE");
        }
        LU53BLP lu53blp50 = this.mFilterFailedFilter;
        if (lu53blp50 != null) {
            lu53blp50.zDWsfFRp(false);
        }
        LU53BLP lu53blp51 = this.mFilterFailedFilter;
        if (lu53blp51 != null && (arrayList3 = this.mFilterList) != null) {
            Intrinsics.checkNotNull(lu53blp51);
            arrayList3.add(lu53blp51);
        }
        int i19 = IN53Wicu.btn_toggle_paytm_pending;
        CustomToggleButton customToggleButton17 = (CustomToggleButton) findViewById(i19);
        this.mFilterPending = customToggleButton17;
        if (customToggleButton17 != null) {
            customToggleButton17.setOnCheckedChangeListener(this.mCheckedChangeListener);
        }
        LU53BLP lu53blp52 = new LU53BLP();
        this.mFilterPendingFilter = lu53blp52;
        lu53blp52.aXYSYCVY(i19);
        LU53BLP lu53blp53 = this.mFilterPendingFilter;
        if (lu53blp53 != null) {
            lu53blp53.oZ7qYn(getString(KOcix7AQ.wallet_passbook_pending));
        }
        CustomToggleButton customToggleButton18 = this.mFilterPending;
        if (customToggleButton18 != null) {
            customToggleButton18.setText(getString(KOcix7AQ.wallet_passbook_pending));
        }
        LU53BLP lu53blp54 = this.mFilterPendingFilter;
        if (lu53blp54 != null) {
            lu53blp54.osx7Pl0E("status");
        }
        LU53BLP lu53blp55 = this.mFilterPendingFilter;
        if (lu53blp55 != null) {
            lu53blp55.eLbhX59K("PENDING");
        }
        LU53BLP lu53blp56 = this.mFilterPendingFilter;
        if (lu53blp56 != null) {
            lu53blp56.zDWsfFRp(false);
        }
        LU53BLP lu53blp57 = this.mFilterPendingFilter;
        if (lu53blp57 != null && (arrayList2 = this.mFilterList) != null) {
            Intrinsics.checkNotNull(lu53blp57);
            arrayList2.add(lu53blp57);
        }
        int i20 = IN53Wicu.btn_toggle_paytm_succesful;
        CustomToggleButton customToggleButton19 = (CustomToggleButton) findViewById(i20);
        this.mFilterSuccesfull = customToggleButton19;
        if (customToggleButton19 != null) {
            customToggleButton19.setOnCheckedChangeListener(this.mCheckedChangeListener);
        }
        LU53BLP lu53blp58 = new LU53BLP();
        this.mFilterSuccesfullFilter = lu53blp58;
        lu53blp58.aXYSYCVY(i20);
        LU53BLP lu53blp59 = this.mFilterSuccesfullFilter;
        if (lu53blp59 != null) {
            lu53blp59.oZ7qYn(getString(KOcix7AQ.wallet_passbook_successfull));
        }
        CustomToggleButton customToggleButton20 = this.mFilterSuccesfull;
        if (customToggleButton20 != null) {
            customToggleButton20.setText(getString(KOcix7AQ.wallet_passbook_successfull));
        }
        LU53BLP lu53blp60 = this.mFilterSuccesfullFilter;
        if (lu53blp60 != null) {
            lu53blp60.osx7Pl0E("status");
        }
        LU53BLP lu53blp61 = this.mFilterSuccesfullFilter;
        if (lu53blp61 != null) {
            lu53blp61.eLbhX59K("SUCCESS");
        }
        LU53BLP lu53blp62 = this.mFilterSuccesfullFilter;
        if (lu53blp62 != null) {
            lu53blp62.zDWsfFRp(false);
        }
        LU53BLP lu53blp63 = this.mFilterSuccesfullFilter;
        if (lu53blp63 != null && (arrayList = this.mFilterList) != null) {
            Intrinsics.checkNotNull(lu53blp63);
            arrayList.add(lu53blp63);
        }
        ArrayList arrayList11 = this.mSelectedFilterList;
        if (arrayList11 == null || arrayList11.size() != 0) {
            RelativeLayout relativeLayout2 = this.mListViewFilterContainer;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(0);
            }
        } else {
            RelativeLayout relativeLayout3 = this.mListViewFilterContainer;
            if (relativeLayout3 != null) {
                relativeLayout3.setVisibility(8);
            }
        }
        ZT9LCB5 zt9lcb5 = new ZT9LCB5(this, this.mSelectedFilterList, new AAnYcst());
        this.mFilteredListAdapter = zt9lcb5;
        CJRHorizontalListView cJRHorizontalListView3 = this.mListViewFilteredBy;
        if (cJRHorizontalListView3 != null) {
            cJRHorizontalListView3.setAdapter((ListAdapter) zt9lcb5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0050  */
    @Override // com.paytmbank.walletnew.HQRREN
    public void onResponse(PBNetworkDataModel dataModel) {
        RelativeLayout relativeLayout;
        if (isFinishing()) {
            return;
        }
        ytgMq();
        uYRSwDm(8);
        u();
        sRtu3PUY();
        if (dataModel instanceof QpOuCt) {
            Lx1jI.cSLNcU("PVN", "onResponse() :: PBPBCJRLedger");
            uYRSwDm(8);
            TextView textView = this.tvNoData;
            if (textView != null) {
                textView.setVisibility(8);
            }
            RelativeLayout relativeLayout2 = this.passbookLayout;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(0);
            }
            QpOuCt qpOuCt = (QpOuCt) dataModel;
            this.mHasRecalledLoadLedger = false;
            ArrayList arrayList = this.mSelectedFilterList;
            if (arrayList != null) {
                Intrinsics.checkNotNull(arrayList);
                if (arrayList.size() > 0) {
                    RelativeLayout relativeLayout3 = this.mListViewFilterContainer;
                    if (relativeLayout3 != null) {
                        relativeLayout3.setVisibility(0);
                    }
                } else {
                    relativeLayout = this.mListViewFilterContainer;
                    if (relativeLayout != null) {
                        relativeLayout.setVisibility(8);
                    }
                }
            } else {
                relativeLayout = this.mListViewFilterContainer;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(8);
                }
            }
            LinearLayout linearLayout = this.passbookSearch;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            ViewPager viewPager = this.pager;
            if (viewPager != null) {
                viewPager.setVisibility(0);
            }
            boolean z10 = this.mIsLoadingMoreTxns;
            if (!z10) {
                xDFeab8G(qpOuCt, z10);
                return;
            } else {
                xDFeab8G(qpOuCt, z10);
                this.mIsLoadingMoreTxns = false;
                return;
            }
        }
        if (!(dataModel instanceof PBCJRLedgerV2)) {
            if (dataModel instanceof ANa7XE) {
                ANa7XE aNa7XE = (ANa7XE) dataModel;
                if (this.mReloadBalance) {
                    this.mReloadBalance = false;
                    h();
                }
                unpHX(aNa7XE);
                return;
            }
            return;
        }
        Lx1jI.cSLNcU("PVN", "onResponse() :: PBCJRLedgerV2");
        uYRSwDm(8);
        TextView textView2 = this.tvNoData;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        RelativeLayout relativeLayout4 = this.passbookLayout;
        if (relativeLayout4 != null) {
            relativeLayout4.setVisibility(0);
        }
        PBCJRLedgerV2 pBCJRLedgerV2 = (PBCJRLedgerV2) dataModel;
        this.mHasRecalledLoadLedger = false;
        ArrayList arrayList2 = this.mSelectedFilterList;
        Intrinsics.checkNotNull(arrayList2);
        if (arrayList2.size() > 0) {
            RelativeLayout relativeLayout5 = this.mListViewFilterContainer;
            if (relativeLayout5 != null) {
                relativeLayout5.setVisibility(0);
            }
        } else {
            RelativeLayout relativeLayout6 = this.mListViewFilterContainer;
            if (relativeLayout6 != null) {
                relativeLayout6.setVisibility(8);
            }
        }
        LinearLayout linearLayout2 = this.passbookSearch;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        ViewPager viewPager2 = this.pager;
        if (viewPager2 != null) {
            viewPager2.setVisibility(0);
        }
        boolean z11 = this.mIsLoadingMoreTxns;
        if (!z11) {
            vzUOf(pBCJRLedgerV2, z11);
        } else {
            vzUOf(pBCJRLedgerV2, z11);
            this.mIsLoadingMoreTxns = false;
        }
    }

    @Override // com.paytmbank.walletnew.BZKpDF
    public void a(boolean mIsLoadingMoreTxns) {
        this.mIsLoadingMoreTxns = mIsLoadingMoreTxns;
    }

    @Override // com.paytmbank.walletnew.passbook.subWallet.IJRAddMoneyHelperListener
    public void onAddMoneyRequestComplete() {
    }

    @Override // com.paytmbank.walletnew.passbook.subWallet.IJRAddMoneyHelperListener
    public void onAddMoneyRequestStart() {
    }

    @Override // com.paytmbank.walletnew.BZKpDF
    public void c(String date) {
    }

    @Override // com.paytmbank.walletnew.BZKpDF
    public void uYRSwDm(int visibility) {
    }
}

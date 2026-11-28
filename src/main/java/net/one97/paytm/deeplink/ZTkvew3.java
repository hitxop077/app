package net.one97.paytm.deeplink;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentManager;
import com.google.android.exoplayer2.WRf.SMGb;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.entity.passbook.PTLUthQueryBuilder;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.PassbookImplProvider;
import net.one97.paytm.passbook.consolidatedtags.presentation.views.UserTagSummaryActivity;
import net.one97.paytm.passbook.consolidatedtags.presentation.views.UserTagSummaryV2Activity;
import net.one97.paytm.passbook.hideunhidetxn.ui.AuthScreen;
import net.one97.paytm.passbook.ptl.domain.PTLQueryHandler;
import net.one97.paytm.passbook.search.activity.SearchTransactionHistory;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.passbook.tagsummary.presentation.views.TagsSummaryActivity;
import net.one97.paytm.passbook.uthdetails.TransactionDetailsV2Activity;
import net.one97.paytm.passbook.v2.home.ui.PassbookHomeActivityV2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class ZTkvew3 {
    public static final ZTkvew3 eszJ2B0a = new ZTkvew3();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final MY3jR eszJ2B0a = new MY3jR();

        public static final String aXYSYCVY(String str, String str2, String str3) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str4 = String.format("paytmmp://cash_wallet?featuretype=cash_ledger&tab=ica&accountNumber=%s&balance=%s&totalBalance=%s", Arrays.copyOf(new Object[]{str, str2, str3}, 3));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            return str4;
        }

        public static final String eLbhX59K(String str, String str2, String str3) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str4 = String.format("paytmmp://cash_wallet?featuretype=cash_ledger&tab=savings&accountNumber=%s&balance=%s&totalBalance=%s", Arrays.copyOf(new Object[]{str, str2, str3}, 3));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            return str4;
        }

        public static final String eszJ2B0a(String txnId) {
            Intrinsics.checkNotNullParameter(txnId, "txnId");
            return "paytmmp://transaction_detail?id=" + txnId + "&system=wallet";
        }
    }

    public static final boolean eszJ2B0a(String str, String str2) {
        if (StringsKt.equals("cash_wallet", str, true)) {
            return StringsKt.equals("cash_ledger", str2, true) || StringsKt.equals("passbook", str2, true);
        }
        return false;
    }

    public static /* synthetic */ Intent zDWsfFRp(ZTkvew3 zTkvew3, Context context, String str, Bundle bundle, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            bundle = null;
        }
        return zTkvew3.eLbhX59K(context, str, bundle);
    }

    public final boolean aXYSYCVY(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        return eszJ2B0a(deepLinkData.getUrlType(), deepLinkData.getMFeatureType());
    }

    public final boolean dUI84(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (StringsKt.equals(AddMoneyDeepLinkConstant.FEATURE_TYPE_RESET, deepLinkData.getMFeatureType(), true)) {
            return false;
        }
        return aXYSYCVY(deepLinkData);
    }

    public final Intent eLbhX59K(Context context, String str, Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        if (bundle != null && (string = bundle.getString("deeplinkQuery")) != null) {
            str = string;
        }
        boolean z10 = bundle != null ? bundle.getBoolean(SearchTransactionHistory.EXTRA_SELECTION_ENABLED, false) : false;
        String string2 = bundle != null ? bundle.getString(SearchTransactionHistory.EXTRA_PAGE_TITLE) : null;
        boolean z11 = bundle != null ? bundle.getBoolean(SearchTransactionHistory.EXTRA_SHOW_SEARCH, true) : true;
        Intent intent = new Intent();
        intent.setClass(context, SearchTransactionHistory.class);
        intent.putExtra("deeplinkQuery", str);
        intent.putExtra(SearchTransactionHistory.EXTRA_SELECTION_ENABLED, z10);
        intent.putExtra(SearchTransactionHistory.EXTRA_PAGE_TITLE, string2);
        intent.putExtra(SearchTransactionHistory.EXTRA_SHOW_SEARCH, z11);
        return intent;
    }

    public final kotlinx.coroutines.flow.HicDZW ivfTYNl(CJRCommonNetworkCall.VerticalId verticalId, PTLUthQueryBuilder query) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(query, "query");
        return PTLQueryHandler.eszJ2B0a.uYRSwDm(verticalId, query);
    }

    public final void oZ7qYn(Intent intent) {
        intent.setFlags(335544320);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final JmXmcSi osx7Pl0E(Context context, DeepLinkData deepLinkData) {
        String queryParameter;
        Long longOrNull;
        List<String> listSplit;
        String queryParameter2;
        String queryParameter3;
        Intrinsics.checkNotNullParameter(context, "context");
        str = null;
        String str = null;
        if ((deepLinkData != null ? deepLinkData.getMDeepLinkUri() : null) == null) {
            return new JmXmcSi.MY3jR("Deeplink uri is null");
        }
        PassbookImplProvider.INSTANCE.eszJ2B0a();
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        String queryParameter4 = mDeepLinkUri != null ? mDeepLinkUri.getQueryParameter("tab") : null;
        if (StringsKt.equals("upi", queryParameter4, true) && (context instanceof PaytmActivity)) {
            Uri mDeepLinkUri2 = deepLinkData.getMDeepLinkUri();
            String queryParameter5 = mDeepLinkUri2 != null ? mDeepLinkUri2.getQueryParameter(p524r4.HicDZW.KEY_ACC_REF_ID) : null;
            if (queryParameter5 == null || queryParameter5.length() == 0) {
                return new JmXmcSi.MY3jR("AcRefId is missing");
            }
            Yh.XbU7b.Companion mY3jR = Yh.XbU7b.INSTANCE;
            FragmentManager supportFragmentManager = ((PaytmActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            Uri mDeepLinkUri3 = deepLinkData.getMDeepLinkUri();
            String str2 = (mDeepLinkUri3 == null || (queryParameter3 = mDeepLinkUri3.getQueryParameter(p524r4.HicDZW.KEY_ACC_REF_ID)) == null) ? "" : queryParameter3;
            Uri mDeepLinkUri4 = deepLinkData.getMDeepLinkUri();
            boolean booleanQueryParameter = mDeepLinkUri4 != null ? mDeepLinkUri4.getBooleanQueryParameter(SDKConstants.CTA_ID_CHECK_BALANCE, false) : false;
            Uri mDeepLinkUri5 = deepLinkData.getMDeepLinkUri();
            boolean booleanQueryParameter2 = mDeepLinkUri5 != null ? mDeepLinkUri5.getBooleanQueryParameter("isUpiCCPassbook", false) : false;
            Uri mDeepLinkUri6 = deepLinkData.getMDeepLinkUri();
            mY3jR.eszJ2B0a(supportFragmentManager, str2, booleanQueryParameter, booleanQueryParameter2, mDeepLinkUri6 != null ? mDeepLinkUri6.getQueryParameter("screenName") : null);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        Uri mDeepLinkUri7 = deepLinkData.getMDeepLinkUri();
        if (StringsKt.equals("hidden_txns", mDeepLinkUri7 != null ? mDeepLinkUri7.getQueryParameter("tab") : null, false)) {
            Uri mDeepLinkUri8 = deepLinkData.getMDeepLinkUri();
            String query = mDeepLinkUri8 != null ? mDeepLinkUri8.getQuery() : null;
            Intent intent = new Intent();
            intent.setClass(context, AuthScreen.class);
            intent.putExtra("deeplinkQuery", query);
            oZ7qYn(intent);
            context.startActivity(intent);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals(SMGb.mQlLFiSqooNe, deepLinkData.getMFeatureType(), true) && StringsKt.equals("payment_history", queryParameter4, true)) {
            Uri mDeepLinkUri9 = deepLinkData.getMDeepLinkUri();
            String queryParameter6 = mDeepLinkUri9 != null ? mDeepLinkUri9.getQueryParameter("id") : null;
            Uri mDeepLinkUri10 = deepLinkData.getMDeepLinkUri();
            String queryParameter7 = mDeepLinkUri10 != null ? mDeepLinkUri10.getQueryParameter(TxnTagBottomSheetV3.STREAM_SOURCE) : null;
            Uri mDeepLinkUri11 = deepLinkData.getMDeepLinkUri();
            Long longOrNull2 = (mDeepLinkUri11 == null || (queryParameter2 = mDeepLinkUri11.getQueryParameter("txnDate")) == null) ? null : StringsKt.toLongOrNull(queryParameter2);
            Uri mDeepLinkUri12 = deepLinkData.getMDeepLinkUri();
            String queryParameter8 = mDeepLinkUri12 != null ? mDeepLinkUri12.getQueryParameter("openSource") : null;
            Uri mDeepLinkUri13 = deepLinkData.getMDeepLinkUri();
            String queryParameter9 = mDeepLinkUri13 != null ? mDeepLinkUri13.getQueryParameter("accType") : null;
            Uri mDeepLinkUri14 = deepLinkData.getMDeepLinkUri();
            String queryParameter10 = mDeepLinkUri14 != null ? mDeepLinkUri14.getQueryParameter("accNum") : null;
            Uri mDeepLinkUri15 = deepLinkData.getMDeepLinkUri();
            Boolean boolValueOf = mDeepLinkUri15 != null ? Boolean.valueOf(mDeepLinkUri15.getBooleanQueryParameter("openTag", false)) : null;
            Uri mDeepLinkUri16 = deepLinkData.getMDeepLinkUri();
            boolean booleanQueryParameter3 = mDeepLinkUri16 != null ? mDeepLinkUri16.getBooleanQueryParameter("openInBottomSheet", false) : false;
            Intent intent2 = new Intent();
            if (TextUtils.isEmpty(queryParameter6) || TextUtils.isEmpty(queryParameter7)) {
                return new JmXmcSi.MY3jR("Transaction Id or Stream Source is missing");
            }
            intent2.putExtra("txnId", queryParameter6);
            intent2.putExtra(CJRConstants.EXTRA_STREAM_SOURCE, queryParameter7);
            intent2.putExtra("openSource", queryParameter8);
            intent2.putExtra("txnDate", longOrNull2);
            intent2.putExtra(CJRConstants.PASS_ACCT_TYPE, queryParameter9);
            intent2.putExtra("ACCOUNT_NUMBER", queryParameter10);
            intent2.putExtra("openInBottomSheet", booleanQueryParameter3);
            if (booleanQueryParameter3) {
                net.one97.paytm.passbook.uthdetails.ZKBAd zKBAdEszJ2B0a = net.one97.paytm.passbook.uthdetails.ZKBAd.INSTANCE.eszJ2B0a(intent2);
                FragmentManager supportFragmentManager2 = ((PaytmActivity) context).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
                zKBAdEszJ2B0a.show(supportFragmentManager2, "");
            } else {
                Uri mDeepLinkUri17 = deepLinkData.getMDeepLinkUri();
                boolean booleanQueryParameter4 = mDeepLinkUri17 != null ? mDeepLinkUri17.getBooleanQueryParameter("isSingleInstance", false) : false;
                intent2.putExtra("openTag", boolValueOf);
                intent2.setClass(context, TransactionDetailsV2Activity.class);
                if (booleanQueryParameter4) {
                    oZ7qYn(intent2);
                }
                context.startActivity(intent2);
            }
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals("passbook_search_filter", queryParameter4, true)) {
            String mDeepLinkUrl = deepLinkData.getMDeepLinkUrl();
            if (mDeepLinkUrl != null && (listSplit = new Regex("\\?").split(mDeepLinkUrl, 0)) != null) {
                str = (String) CollectionsKt.getOrNull(listSplit, 1);
            }
            Intent intentZDWsfFRp = zDWsfFRp(this, context, str, null, 4, null);
            oZ7qYn(intentZDWsfFRp);
            context.startActivity(intentZDWsfFRp);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals("user_tags_summary", queryParameter4, true)) {
            Uri mDeepLinkUri18 = deepLinkData.getMDeepLinkUri();
            String queryParameter11 = mDeepLinkUri18 != null ? mDeepLinkUri18.getQueryParameter("source") : null;
            Uri mDeepLinkUri19 = deepLinkData.getMDeepLinkUri();
            String queryParameter12 = mDeepLinkUri19 != null ? mDeepLinkUri19.getQueryParameter("month_year") : null;
            Class<?> cls = new Bh.MY3jR(new Ch.MY3jR()).aXYSYCVY("SpendAnalyticsRevampV2") ? UserTagSummaryV2Activity.class : UserTagSummaryActivity.class;
            Intent intent3 = new Intent();
            intent3.setClass(context, cls);
            intent3.putExtra("source", queryParameter11);
            if (queryParameter12 != null && queryParameter12.length() != 0) {
                try {
                    Intrinsics.checkNotNull(intent3.putExtra("selectedMonth", p497q7.Lx1jI.elpzZmY(queryParameter12, "MM-yyyy")));
                } catch (Exception e10) {
                    Ac.HicDZW.zDWsfFRp(e10);
                }
            }
            context.startActivity(intent3);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (!StringsKt.equals("tags_summary_details", queryParameter4, true)) {
            Intent intent4 = new Intent();
            intent4.setClass(context, PassbookHomeActivityV2.class);
            oZ7qYn(intent4);
            Uri mDeepLinkUri20 = deepLinkData.getMDeepLinkUri();
            String queryParameter13 = mDeepLinkUri20 != null ? mDeepLinkUri20.getQueryParameter("isAccountSectionExpanded") : null;
            Uri mDeepLinkUri21 = deepLinkData.getMDeepLinkUri();
            String queryParameter14 = mDeepLinkUri21 != null ? mDeepLinkUri21.getQueryParameter("tooltip_enabled_feature") : null;
            intent4.putExtra(CJRConstants.EXTRA_MODULE_IS_ACCOUNT_SECTION_EXPANDED, queryParameter13);
            if (queryParameter14 != null && queryParameter14.length() != 0) {
                intent4.putExtra("tooltip_enabled_feature", queryParameter14);
            }
            context.startActivity(intent4);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        Uri mDeepLinkUri22 = deepLinkData.getMDeepLinkUri();
        String queryParameter15 = mDeepLinkUri22 != null ? mDeepLinkUri22.getQueryParameter(TagsSummaryActivity.EXTRA_TAG_NAME) : null;
        long jLongValue = (mDeepLinkUri22 == null || (queryParameter = mDeepLinkUri22.getQueryParameter("txnDate")) == null || (longOrNull = StringsKt.toLongOrNull(queryParameter)) == null) ? -1L : longOrNull.longValue();
        String queryParameter16 = mDeepLinkUri22 != null ? mDeepLinkUri22.getQueryParameter("source") : null;
        if (queryParameter15 == null || queryParameter15.length() == 0) {
            return new JmXmcSi.MY3jR("Tag name is missing");
        }
        Intent intent5 = new Intent();
        intent5.setClass(context, TagsSummaryActivity.class);
        intent5.putExtra(TagsSummaryActivity.EXTRA_TAG_NAME, queryParameter15);
        intent5.putExtra("txnDate", jLongValue);
        intent5.putExtra("source", queryParameter16);
        context.startActivity(intent5);
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }
}

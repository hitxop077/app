package com.paytmbank.walletnew.walletaddmoney.newdesign.view;

import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.UvR31Td;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.N1vNRFSd;
import com.google.android.gms.location.LocationRequest;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytm.utility.permission.JQAVH;
import com.paytm.utility.permission.VVpVRy;
import com.paytmbank.walletnew.AZpXlk8;
import com.paytmbank.walletnew.ArqY6z;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.HNBJzW;
import com.paytmbank.walletnew.HNBJzW.AAnYcst;
import com.paytmbank.walletnew.HNBJzW.MY3jR;
import com.paytmbank.walletnew.HNBJzW.RFQ3AA8;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.MkXy0K3;
import com.paytmbank.walletnew.PNhZ1c;
import com.paytmbank.walletnew.R4Fn7SA;
import com.paytmbank.walletnew.SIr4G1u;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.ZzUok5;
import com.paytmbank.walletnew.passbook.base.BaseActivity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.NearbyPoints;
import com.paytmbank.walletnew.walletaddmoney.newdesign.view.NearByAddMoneyActivity;
import fc6oya3h.RFQ3AA8;
import g2e9ul.XbU7b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Vector;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.utils.SFConstants;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0013\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 «\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\u0004¬\u0001«\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\tJ\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u000fJ\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\tJ\u000f\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\tJ\u000f\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\tJ#\u0010 \u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010\tJ\u001f\u0010&\u001a\u00020\n2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\nH\u0002¢\u0006\u0004\b(\u0010\tJ\u0017\u0010+\u001a\u00020\n2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010/\u001a\u00020\n2\b\u0010.\u001a\u0004\u0018\u00010-H\u0014¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\f¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\n2\b\u00104\u001a\u0004\u0018\u000103¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u00020\n2\b\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\n2\u0006\u0010;\u001a\u000203H\u0016¢\u0006\u0004\b<\u00106J\u0017\u0010=\u001a\u00020\n2\b\u00104\u001a\u0004\u0018\u000103¢\u0006\u0004\b=\u00106J)\u0010C\u001a\u00020\n2\u0012\u0010A\u001a\u000e\u0012\b\u0012\u00060?R\u00020@\u0018\u00010>2\u0006\u0010B\u001a\u000207¢\u0006\u0004\bC\u0010DJ\u001f\u0010E\u001a\f\u0012\b\u0012\u00060?R\u00020@0>2\u0006\u0010B\u001a\u000207¢\u0006\u0004\bE\u0010FJ\u0015\u0010G\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\bG\u0010\u0013J\u000f\u0010H\u001a\u00020\nH\u0016¢\u0006\u0004\bH\u0010\tJ\u000f\u0010I\u001a\u00020\nH\u0014¢\u0006\u0004\bI\u0010\tJ\u000f\u0010J\u001a\u00020\nH\u0014¢\u0006\u0004\bJ\u0010\tJ\u000f\u0010K\u001a\u00020\nH\u0014¢\u0006\u0004\bK\u0010\tJ\u000f\u0010L\u001a\u00020\nH\u0014¢\u0006\u0004\bL\u0010\tJ\u0019\u0010N\u001a\u00020\n2\b\u0010M\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\bN\u00100J\u0017\u0010Q\u001a\u00020\n2\u0006\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bQ\u0010RJ\u0017\u0010U\u001a\u00020\n2\u0006\u0010T\u001a\u00020SH\u0016¢\u0006\u0004\bU\u0010VJ\u0017\u0010Y\u001a\u00020\n2\u0006\u0010X\u001a\u00020WH\u0016¢\u0006\u0004\bY\u0010ZJ\r\u0010[\u001a\u00020\n¢\u0006\u0004\b[\u0010\tJ\u0017\u0010]\u001a\u00020\n2\u0006\u0010\\\u001a\u00020\fH\u0016¢\u0006\u0004\b]\u0010\u000fJ\u0011\u0010^\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b^\u0010\u0019J\u0017\u0010a\u001a\u00020\n2\u0006\u0010`\u001a\u00020_H\u0016¢\u0006\u0004\ba\u0010bJ\u0017\u0010c\u001a\u00020\n2\u0006\u0010`\u001a\u00020_H\u0016¢\u0006\u0004\bc\u0010bJ\u0017\u0010e\u001a\u00020\n2\b\u0010d\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\be\u0010fJ\r\u0010g\u001a\u00020\n¢\u0006\u0004\bg\u0010\tJ\u0015\u0010i\u001a\u00020\n2\u0006\u0010`\u001a\u00020h¢\u0006\u0004\bi\u0010jJ\u0015\u0010k\u001a\u00020\n2\u0006\u0010`\u001a\u00020h¢\u0006\u0004\bk\u0010jJ\u0015\u0010m\u001a\u00020\n2\u0006\u0010l\u001a\u00020O¢\u0006\u0004\bm\u0010RJ\u000f\u0010o\u001a\u0004\u0018\u00010n¢\u0006\u0004\bo\u0010pJ\u0017\u0010q\u001a\u00020\n2\b\u00104\u001a\u0004\u0018\u000103¢\u0006\u0004\bq\u00106J\u0015\u0010r\u001a\n\u0012\u0004\u0012\u00020?\u0018\u00010>¢\u0006\u0004\br\u0010sR\u0018\u0010u\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0018\u0010w\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0018\u0010y\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010xR\u0018\u0010z\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010xR\u0018\u0010|\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0019\u0010\u007f\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u001b\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001b\u0010\u0083\u0001\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001c\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001c\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001b\u0010\u008b\u0001\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001b\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0017\u0010\u008f\u0001\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u008e\u0001R2\u0010\u0091\u0001\u001a\u001b\u0012\u0004\u0012\u000207\u0012\u000e\u0012\f\u0012\b\u0012\u00060?R\u00020@0>\u0018\u00010\u0090\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001c\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0093\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001b\u0010\u0096\u0001\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0019\u0010\u0098\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0017\u0010\u009a\u0001\u001a\u00020\f8\u0002X\u0082D¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u0099\u0001R\u0019\u0010\u009b\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0099\u0001R\u0019\u0010\u009c\u0001\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001c\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u009e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u001a\u0010¡\u0001\u001a\u0005\u0018\u00010\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010\u0087\u0001R\u001f\u0010¢\u0001\u001a\n\u0012\u0004\u0012\u00020?\u0018\u00010>8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u0019\u0010¤\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010\u0099\u0001R'\u0010¥\u0001\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¥\u0001\u0010\u0099\u0001\u001a\u0005\b¥\u0001\u00102\"\u0005\b¦\u0001\u0010\u000fR\u001e\u0010¨\u0001\u001a\t\u0012\u0004\u0012\u00020_0§\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u001e\u0010ª\u0001\u001a\t\u0012\u0004\u0012\u00020h0§\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0001\u0010©\u0001¨\u0006\u00ad\u0001"}, d2 = {"Lcom/paytmbank/walletnew/walletaddmoney/newdesign/view/NearByAddMoneyActivity;", "Lcom/paytmbank/walletnew/passbook/base/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lcom/google/android/gms/common/api/N1vNRFSd$AAnYcst;", "Lcom/google/android/gms/common/api/N1vNRFSd$RFQ3AA8;", "Lg2e9ul/N1vNRFSd;", "Lcom/paytmbank/walletnew/ArqY6z$RFQ3AA8;", "Lcom/paytmbank/walletnew/SIr4G1u;", "<init>", "()V", "", "initview", "", "doShow", "showNoLocationBanner", "(Z)V", "Landroidx/fragment/app/Fragment;", "newFragment", "addFragments", "(Landroidx/fragment/app/Fragment;)V", "requestPermissions", "isGranted", "sendPulseEventForLocationPermission", "", "getCurrentLatlang", "()[D", "initGoogleApiClient", "getCurrentLocation", "createLocationRequest", "Landroid/widget/TextView;", SFAsyncDataSourceManager.DESTINATION_HEADER, "currentLocation", "updateLocationHeader", "(Landroid/widget/TextView;[D)V", "refreshPage", "", SDKConstants.LATITUDE, "lng", "saveToPastLocation", "(DD)V", "populatePastLocation", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "bottomSheetDialog", "updateMsgPrefrence", "(Lcom/google/android/material/bottomsheet/BottomSheetDialog;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "showErrorMessage", "()Z", "Landroid/view/View;", SFConstants.VIEW, "openLocationSetting", "(Landroid/view/View;)V", "", "title", "initToolBar", "(Ljava/lang/String;)V", "v", "onClick", "onLocationSearchClick", "Ljava/util/ArrayList;", "", "Lcom/paytmbank/walletnew/LVoHSi;", "response", "tabname", "setTabsPaytmPartnerList", "(Ljava/util/ArrayList;Ljava/lang/String;)V", "getCurrenttabCurrentData", "(Ljava/lang/String;)Ljava/util/ArrayList;", "replaceFragments", "onBackPressed", "onResume", "onStart", "onStop", "onDestroy", ScanNPayPaymentsConstants.KEY_BUNDLE, "onConnected", "", "i", "onConnectionSuspended", "(I)V", "Lcom/google/android/gms/common/ConnectionResult;", "connectionResult", "onConnectionFailed", "(Lcom/google/android/gms/common/ConnectionResult;)V", "Landroid/location/Location;", "location", "onLocationChanged", "(Landroid/location/Location;)V", "clearTabData", "bool", "isPlayStoreLaunched", "getLastSelectedLocation", "Lcom/paytmbank/walletnew/PNhZ1c;", "notifier", "registerNewLocationNotifier", "(Lcom/paytmbank/walletnew/PNhZ1c;)V", "unRegisterLocationNotifier", "newLocation", "notifyAllNewlocationChanged", "([D)V", "showCallServiceNotAvailableMsg", "Lcom/paytmbank/walletnew/walletaddmoney/newdesign/view/NearByAddMoneyActivity$MY3jR;", "registerNewLocationchangeNotifier", "(Lcom/paytmbank/walletnew/walletaddmoney/newdesign/view/NearByAddMoneyActivity$MY3jR;)V", "unregisterNewLocationChangeNotifier", "visibility", "setErrorLayoutVisisbility", "Landroid/location/LocationManager;", "getLocationmanager", "()Landroid/location/LocationManager;", "handleBackpressed", "getCategoryDetailList", "()Ljava/util/ArrayList;", "Landroidx/appcompat/widget/Toolbar;", "mToolbar", "Landroidx/appcompat/widget/Toolbar;", "mHeadingLocation", "Landroid/widget/TextView;", "mTvTurnOnLocation", "mTvToolbarTitle", "Landroid/widget/LinearLayout;", "mErrorLayout", "Landroid/widget/LinearLayout;", "Landroid/widget/ImageView;", "mBackButton", "Landroid/widget/ImageView;", "mCurrentFragment", "Landroidx/fragment/app/Fragment;", "mNoLocationBanner", "Landroid/view/View;", "Lcom/google/android/gms/common/api/N1vNRFSd;", "mGoogleApiClient", "Lcom/google/android/gms/common/api/N1vNRFSd;", "Lcom/google/android/gms/location/LocationRequest;", "mLocationRequest", "Lcom/google/android/gms/location/LocationRequest;", "mLastLocation", "Landroid/location/Location;", "mCurrentLocation", "[D", "mPastLocation", "Ljava/util/HashMap;", "mNearbyTabsDataMap", "Ljava/util/HashMap;", "Lcom/paytmbank/walletnew/ZzUok5;", "mNearbyAddCashFragment", "Lcom/paytmbank/walletnew/ZzUok5;", "mLocationManager", "Landroid/location/LocationManager;", "mIsPlayStoreLaunched", "Z", "mMessageBannerShown", "mUserMovedOut", "mSearchingLocationText", "Ljava/lang/String;", "Landroid/view/LayoutInflater;", "mLayoutInflater", "Landroid/view/LayoutInflater;", "client", "mCategoryDetailList", "Ljava/util/ArrayList;", "isShowing", "isHideNearbyTab", "setHideNearbyTab", "Ljava/util/Vector;", "mNotifierlist", "Ljava/util/Vector;", "mLocationChangeNotifierList", "Companion", "MY3jR", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NearByAddMoneyActivity extends BaseActivity implements View.OnClickListener, N1vNRFSd.AAnYcst, N1vNRFSd.RFQ3AA8, g2e9ul.N1vNRFSd, ArqY6z.RFQ3AA8, SIr4G1u {
    public static final long FASTEST_INTERVAL = 1000;
    public static final long INTERVAL = 10000;
    public static final int PERMISSIONS_REQUEST_GET_LOCATION = 109;
    public static final int USER_MSG_MAX_COUNT = 1;
    private final N1vNRFSd client;
    private boolean isHideNearbyTab;
    private boolean isShowing;
    private ImageView mBackButton;
    private final ArrayList<Object> mCategoryDetailList;
    private Fragment mCurrentFragment;
    private LinearLayout mErrorLayout;
    private N1vNRFSd mGoogleApiClient;
    private TextView mHeadingLocation;
    private boolean mIsPlayStoreLaunched;
    private Location mLastLocation;
    private LayoutInflater mLayoutInflater;
    private LocationManager mLocationManager;
    private LocationRequest mLocationRequest;
    private final boolean mMessageBannerShown;
    private ZzUok5 mNearbyAddCashFragment;
    private HashMap<String, ArrayList<Object>> mNearbyTabsDataMap;
    private View mNoLocationBanner;
    private Toolbar mToolbar;
    private TextView mTvToolbarTitle;
    private TextView mTvTurnOnLocation;
    private boolean mUserMovedOut;
    private double[] mCurrentLocation = new double[2];
    private final double[] mPastLocation = new double[2];
    private String mSearchingLocationText = "";
    private final Vector<PNhZ1c> mNotifierlist = new Vector<>();
    private final Vector<MY3jR> mLocationChangeNotifierList = new Vector<>();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends JQAVH {
        public AAnYcst() {
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onCancelled() {
            NearByAddMoneyActivity.this.finish();
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList arrayList) {
            NearByAddMoneyActivity.this.sendPulseEventForLocationPermission(false);
            Toast.makeText(NearByAddMoneyActivity.this, "Please go to setting and enable the location permission", 1).show();
            NearByAddMoneyActivity.this.finish();
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            NearByAddMoneyActivity.this.sendPulseEventForLocationPermission(true);
            NearByAddMoneyActivity.this.initview();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
    }

    private final void addFragments(Fragment newFragment) {
        try {
            UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
            Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
            uvR31TdRtsRj.n84TFkA9(IN53Wicu.nearbywithoutfilterfragment, newFragment, newFragment.getClass().getSimpleName());
            uvR31TdRtsRj.qLLw0g();
            this.mCurrentFragment = newFragment;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private final void createLocationRequest() {
        LocationRequest locationRequest = new LocationRequest();
        this.mLocationRequest = locationRequest;
        Intrinsics.checkNotNull(locationRequest);
        locationRequest.mam7B(10000L);
        LocationRequest locationRequest2 = this.mLocationRequest;
        Intrinsics.checkNotNull(locationRequest2);
        locationRequest2.c8t6q(1000L);
        LocationRequest locationRequest3 = this.mLocationRequest;
        Intrinsics.checkNotNull(locationRequest3);
        locationRequest3.rJf1uA1G(100);
    }

    private final double[] getCurrentLatlang() {
        double[] dArr = new double[2];
        if (RFQ3AA8.eszJ2B0a(this, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            g2e9ul.MY3jR mY3jR = XbU7b.aXYSYCVY;
            N1vNRFSd n1vNRFSd = this.mGoogleApiClient;
            Intrinsics.checkNotNull(n1vNRFSd);
            Location locationELbhX59K = mY3jR.eLbhX59K(n1vNRFSd);
            this.mLastLocation = locationELbhX59K;
            if (locationELbhX59K != null) {
                Intrinsics.checkNotNull(locationELbhX59K);
                double latitude = locationELbhX59K.getLatitude();
                Location location = this.mLastLocation;
                Intrinsics.checkNotNull(location);
                double longitude = location.getLongitude();
                dArr[0] = latitude;
                dArr[1] = longitude;
                double[] dArr2 = this.mCurrentLocation;
                Intrinsics.checkNotNull(dArr2);
                if (Double.compare(dArr2[0], 0.0d) != 0) {
                    double[] dArr3 = this.mCurrentLocation;
                    Intrinsics.checkNotNull(dArr3);
                    if (Double.compare(dArr3[1], 0.0d) != 0) {
                        this.mCurrentLocation = dArr;
                        notifyAllNewlocationChanged(dArr);
                    }
                }
                this.mCurrentLocation = dArr;
            }
        }
        return dArr;
    }

    private final void getCurrentLocation() {
        N1vNRFSd n1vNRFSd = this.mGoogleApiClient;
        if (n1vNRFSd != null) {
            Intrinsics.checkNotNull(n1vNRFSd);
            if (n1vNRFSd.q1ORKN()) {
                if (RFQ3AA8.eszJ2B0a(this, "android.permission.ACCESS_FINE_LOCATION") == 0 || RFQ3AA8.eszJ2B0a(this, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                    g2e9ul.MY3jR mY3jR = XbU7b.aXYSYCVY;
                    N1vNRFSd n1vNRFSd2 = this.mGoogleApiClient;
                    Intrinsics.checkNotNull(n1vNRFSd2);
                    LocationRequest locationRequest = this.mLocationRequest;
                    Intrinsics.checkNotNull(locationRequest);
                    mY3jR.aXYSYCVY(n1vNRFSd2, locationRequest, this);
                }
            }
        }
    }

    private final void initGoogleApiClient() {
        if (ArqY6z.eszJ2B0a().eLbhX59K(this, this)) {
            this.mGoogleApiClient = new N1vNRFSd.MY3jR(this).eszJ2B0a(XbU7b.eszJ2B0a).aXYSYCVY(this).eLbhX59K(this).zDWsfFRp();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initview() {
        if (this.mErrorLayout == null) {
            this.mErrorLayout = (LinearLayout) findViewById(IN53Wicu.nearby_error_layout_id);
        }
        if (showErrorMessage()) {
            return;
        }
        LinearLayout linearLayout = this.mErrorLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.mErrorLayout;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        if (this.mNearbyAddCashFragment == null) {
            Bundle bundle = new Bundle();
            bundle.putInt(AddMoneyConstants.EXTRA_NEARBY_POINTS, getIntent().getIntExtra(AddMoneyConstants.EXTRA_NEARBY_POINTS, NearbyPoints.NEARBY_CASH_POINT.getIdentifier()));
            ZzUok5 zzUok5 = new ZzUok5();
            this.mNearbyAddCashFragment = zzUok5;
            Intrinsics.checkNotNull(zzUok5);
            zzUok5.setArguments(bundle);
        }
        if (this.mCurrentFragment == null) {
            ZzUok5 zzUok6 = this.mNearbyAddCashFragment;
            Intrinsics.checkNotNull(zzUok6);
            addFragments(zzUok6);
        }
        if (this.mNearbyTabsDataMap == null) {
            this.mNearbyTabsDataMap = new HashMap<>();
        }
    }

    private final void populatePastLocation() {
        double[] dArr = this.mPastLocation;
        AZpXlk8 aZpXlk8 = AZpXlk8.eszJ2B0a;
        dArr[0] = aZpXlk8.eszJ2B0a(getApplicationContext(), SFMiYa.PREF_KEY_NEARBY_LATITUDE, 0.0f, true);
        this.mPastLocation[1] = aZpXlk8.eszJ2B0a(getApplicationContext(), SFMiYa.PREF_KEY_NEARBY_LONGITUDE, 0.0f, true);
    }

    private final void refreshPage() {
        if (!Lx1jI.eGN7m5(this)) {
            Toast.makeText(this, getString(KOcix7AQ.err_nonetwork_msg), 1).show();
            return;
        }
        LinearLayout linearLayout = this.mErrorLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    private final void requestPermissions() {
        if (VVpVRy.eLbhX59K(this, "android.permission.ACCESS_FINE_LOCATION")) {
            initview();
        } else {
            VVpVRy.osx7Pl0E(this, "android.permission.ACCESS_FINE_LOCATION", VVpVRy.MY3jR.LOCATION, "add_money", NearByAddMoneyActivity.class.getName(), "add_money", new AAnYcst());
        }
    }

    private final void saveToPastLocation(double lat, double lng) {
        AZpXlk8 aZpXlk8 = AZpXlk8.eszJ2B0a;
        aZpXlk8.dUI84(getApplicationContext(), SFMiYa.PREF_KEY_NEARBY_LATITUDE, (float) lat, true);
        aZpXlk8.dUI84(getApplicationContext(), SFMiYa.PREF_KEY_NEARBY_LONGITUDE, (float) lng, true);
        populatePastLocation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendPulseEventForLocationPermission(boolean isGranted) {
        HashMap map = new HashMap();
        map.put("app_permissions_and_status", isGranted ? "location=true" : "location=false");
        MkXy0K3.dUI84("app_permissions_provided", map, getApplicationContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCallServiceNotAvailableMsg$lambda$2(NearByAddMoneyActivity nearByAddMoneyActivity) {
        if (!nearByAddMoneyActivity.isFinishing()) {
            ((TextView) nearByAddMoneyActivity.findViewById(IN53Wicu.error_service_not_available_tv)).setVisibility(8);
        }
        nearByAddMoneyActivity.isShowing = false;
    }

    private final void showNoLocationBanner(boolean doShow) {
        if (this.mNoLocationBanner == null) {
            this.mNoLocationBanner = findViewById(IN53Wicu.nearby_no_location_banner);
        }
        if (this.mTvTurnOnLocation == null) {
            this.mTvTurnOnLocation = (TextView) findViewById(IN53Wicu.tv_turn_on_location);
        }
        TextView textView = this.mTvTurnOnLocation;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.mTvTurnOnLocation;
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: q9.AAnYcst
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NearByAddMoneyActivity.showNoLocationBanner$lambda$0(this.njNibPNp, view);
                }
            });
        }
        if (!doShow || this.mMessageBannerShown || this.mUserMovedOut) {
            View view = this.mNoLocationBanner;
            Intrinsics.checkNotNull(view);
            view.setVisibility(8);
            return;
        }
        View view2 = this.mNoLocationBanner;
        Intrinsics.checkNotNull(view2);
        view2.setVisibility(0);
        TextView textView3 = this.mTvTurnOnLocation;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNoLocationBanner$lambda$0(NearByAddMoneyActivity nearByAddMoneyActivity, View view) {
        View view2 = nearByAddMoneyActivity.mNoLocationBanner;
        Intrinsics.checkNotNull(view2);
        view2.setVisibility(8);
        nearByAddMoneyActivity.openLocationSetting(view);
    }

    private final void updateLocationHeader(TextView header, double[] currentLocation) {
        if (header == null) {
            return;
        }
        if (currentLocation == null || currentLocation.length != 2 || currentLocation[0] == 0.0d || currentLocation[1] == 0.0d) {
            Toast.makeText(this, getString(KOcix7AQ.error_msg_locationadapter_not_working_addmoney), 1).show();
            return;
        }
        String strAXYSYCVY = ArqY6z.eszJ2B0a().aXYSYCVY(currentLocation[0], currentLocation[1], this);
        HNBJzW hNBJzW = new HNBJzW();
        HNBJzW.RFQ3AA8 rfq3aa8 = hNBJzW.new RFQ3AA8();
        hNBJzW.f2386a = rfq3aa8;
        rfq3aa8.f2393a = hNBJzW.new MY3jR();
        hNBJzW.f2386a.f2393a.f2391a = hNBJzW.new AAnYcst();
        hNBJzW.f2387b = strAXYSYCVY;
        HNBJzW.AAnYcst aAnYcst = hNBJzW.f2386a.f2393a.f2391a;
        double d10 = currentLocation[0];
        StringBuilder sb2 = new StringBuilder();
        sb2.append(d10);
        aAnYcst.f2388a = sb2.toString();
        HNBJzW.AAnYcst aAnYcst2 = hNBJzW.f2386a.f2393a.f2391a;
        double d11 = currentLocation[1];
        StringBuilder sb3 = new StringBuilder();
        sb3.append(d11);
        aAnYcst2.f2389b = sb3.toString();
        if (TextUtils.isEmpty(strAXYSYCVY)) {
            return;
        }
        header.setText(strAXYSYCVY);
    }

    private final void updateMsgPrefrence(BottomSheetDialog bottomSheetDialog) {
        AZpXlk8.eszJ2B0a.oZ7qYn(getApplicationContext(), SFMiYa.IS_LOCATION_PERMISSION_MESSAGE_VISIBLE, 1, true);
        bottomSheetDialog.dismiss();
    }

    public final void clearTabData() {
        HashMap<String, ArrayList<Object>> map = this.mNearbyTabsDataMap;
        if (map != null) {
            Intrinsics.checkNotNull(map);
            map.clear();
        }
    }

    public final ArrayList<Object> getCategoryDetailList() {
        return this.mCategoryDetailList;
    }

    public final ArrayList<Object> getCurrenttabCurrentData(String tabname) {
        Intrinsics.checkNotNullParameter(tabname, "tabname");
        if (this.mNearbyTabsDataMap == null) {
            this.mNearbyTabsDataMap = new HashMap<>();
        }
        HashMap<String, ArrayList<Object>> map = this.mNearbyTabsDataMap;
        Intrinsics.checkNotNull(map);
        ArrayList<Object> arrayList = map.get(tabname);
        return arrayList == null ? new ArrayList<>() : arrayList;
    }

    public double[] getLastSelectedLocation() {
        String strH50zL1N = Lx1jI.h50zL1N(this);
        Intrinsics.checkNotNullExpressionValue(strH50zL1N, "getLatitudeFromPref(...)");
        String strSxIF4R1 = Lx1jI.sxIF4R1(this);
        Intrinsics.checkNotNullExpressionValue(strSxIF4R1, "getLongitudeFromPref(...)");
        if (!TextUtils.isEmpty(strH50zL1N) && !TextUtils.isEmpty(strSxIF4R1)) {
            return new double[]{Double.parseDouble(strH50zL1N), Double.parseDouble(strSxIF4R1)};
        }
        double[] dArr = this.mCurrentLocation;
        if (dArr != null) {
            Intrinsics.checkNotNull(dArr);
            if (Double.compare(dArr[0], 0.0d) != 0) {
                double[] dArr2 = this.mCurrentLocation;
                Intrinsics.checkNotNull(dArr2);
                if (Double.compare(dArr2[1], 0.0d) != 0) {
                    return this.mCurrentLocation;
                }
            }
        }
        return this.mPastLocation;
    }

    /* JADX INFO: renamed from: getLocationmanager, reason: from getter */
    public final LocationManager getMLocationManager() {
        return this.mLocationManager;
    }

    public final void handleBackpressed(View view) {
        BaseActivity.Companion companion = BaseActivity.INSTANCE;
        if (companion.eszJ2B0a() == 1 || companion.eszJ2B0a() == 0) {
            showLogoutDialog();
        } else {
            super.onBackPressed();
        }
    }

    public final void initToolBar(String title) {
        this.mToolbar = (Toolbar) findViewById(IN53Wicu.nearby_tool_bar);
        this.mTvToolbarTitle = (TextView) findViewById(IN53Wicu.toolbar_heading_toolbar);
        Toolbar toolbar = this.mToolbar;
        this.mHeadingLocation = toolbar != null ? (TextView) toolbar.findViewById(IN53Wicu.toolbar_heading_nearby_location) : null;
        Toolbar toolbar2 = this.mToolbar;
        Intrinsics.checkNotNull(toolbar2);
        ImageView imageView = (ImageView) toolbar2.findViewById(IN53Wicu.header_back_button);
        this.mBackButton = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: q9.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.handleBackpressed(view);
                }
            });
        }
        TextView textView = this.mHeadingLocation;
        if (textView != null) {
            textView.setText(title);
        }
        TextView textView2 = this.mTvToolbarTitle;
        if (textView2 != null) {
            textView2.setText(title);
        }
        ImageView imageView2 = this.mBackButton;
        if (imageView2 != null) {
            imageView2.setOnClickListener(this);
        }
        setSupportActionBar(this.mToolbar);
    }

    /* JADX INFO: renamed from: isHideNearbyTab, reason: from getter */
    public final boolean getIsHideNearbyTab() {
        return this.isHideNearbyTab;
    }

    @Override // com.paytmbank.walletnew.ArqY6z.RFQ3AA8
    public void isPlayStoreLaunched(boolean bool) {
        this.mIsPlayStoreLaunched = bool;
    }

    public final void notifyAllNewlocationChanged(double[] newLocation) {
        Iterator<PNhZ1c> it2 = this.mNotifierlist.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            PNhZ1c next = it2.next();
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.paytmbank.walletnew.walletaddmoney.newdesign.listeners.NewLocationNotifier");
            next.cSLNcU(newLocation);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (getSupportFragmentManager().cNOKsX() > 0) {
            getSupportFragmentManager().fJF5ikJ();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        if (v10.getId() == IN53Wicu.header_back_button) {
            finish();
        }
    }

    @Override // jcwfs78.N1vNRFSd
    public void onConnected(Bundle bundle) {
        getCurrentLocation();
    }

    @Override // jcwfs78.SFMiYa
    public void onConnectionFailed(ConnectionResult connectionResult) {
        Intrinsics.checkNotNullParameter(connectionResult, "connectionResult");
        connectionResult.q1ORKN();
        Toast.makeText(this, "Could not connect to Google API Client: Error " + connectionResult.q1ORKN(), 0).show();
    }

    @Override // com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mSearchingLocationText = getString(KOcix7AQ.nearby_heading);
        this.mLocationManager = (LocationManager) getSystemService("location");
        this.mLayoutInflater = LayoutInflater.from(this);
        setContentView(UpCEL.activity_nearby_addmoney);
        R4Fn7SA.eszJ2B0a.aXYSYCVY(this, fc6oya3h.RFQ3AA8.eLbhX59K(this, GOEop.app_theme_color), true);
        Intent intent = getIntent();
        NearbyPoints nearbyPoints = NearbyPoints.NEARBY_CASH_POINT;
        int intExtra = intent.getIntExtra(AddMoneyConstants.EXTRA_NEARBY_POINTS, nearbyPoints.getIdentifier());
        if (intExtra != nearbyPoints.getIdentifier() && intExtra == NearbyPoints.NEARBY_BANKING_POINT.getIdentifier()) {
            initToolBar(getString(KOcix7AQ.uam_ppb_nearby_banking_point_title));
        } else {
            initToolBar(getString(KOcix7AQ.add_wallet_cash));
        }
        populatePastLocation();
        requestPermissions();
        initGoogleApiClient();
        createLocationRequest();
        MkXy0K3.eszJ2B0a(this, Ac.RFQ3AA8.GTM_SCREEN_NAME_WALLET_NEARBY);
    }

    @Override // com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        N1vNRFSd n1vNRFSd = this.mGoogleApiClient;
        if (n1vNRFSd != null) {
            n1vNRFSd.ivfTYNl();
        }
    }

    @Override // g2e9ul.N1vNRFSd
    public void onLocationChanged(Location location) {
        Intrinsics.checkNotNullParameter(location, "location");
        double[] dArr = {location.getLatitude(), location.getLongitude()};
        saveToPastLocation(dArr[0], dArr[1]);
        double[] dArr2 = this.mCurrentLocation;
        Intrinsics.checkNotNull(dArr2);
        if (Double.compare(dArr2[0], 0.0d) == 0) {
            double[] dArr3 = this.mCurrentLocation;
            Intrinsics.checkNotNull(dArr3);
            if (Double.compare(dArr3[1], 0.0d) == 0) {
                notifyAllNewlocationChanged(dArr);
            }
        }
        this.mCurrentLocation = dArr;
        LinearLayout linearLayout = this.mErrorLayout;
        if (linearLayout == null || linearLayout.getVisibility() != 0) {
            return;
        }
        if (Lx1jI.eGN7m5(this)) {
            getCurrentLatlang();
            refreshPage();
            return;
        }
        if (this.mLayoutInflater == null) {
            this.mLayoutInflater = LayoutInflater.from(this);
        }
        LayoutInflater layoutInflater = this.mLayoutInflater;
        View viewInflate = layoutInflater != null ? layoutInflater.inflate(UpCEL.error_location_off_addmoney, (ViewGroup) null) : null;
        LinearLayout linearLayout2 = this.mErrorLayout;
        if (linearLayout2 != null) {
            linearLayout2.removeAllViews();
        }
        LinearLayout linearLayout3 = this.mErrorLayout;
        if (linearLayout3 != null) {
            linearLayout3.addView(viewInflate);
        }
        LinearLayout linearLayout4 = this.mErrorLayout;
        if (linearLayout4 != null) {
            linearLayout4.setVisibility(0);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.mIsPlayStoreLaunched) {
            ArqY6z.eszJ2B0a().eLbhX59K(this, this);
        }
        this.mIsPlayStoreLaunched = false;
        getCurrentLocation();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        N1vNRFSd n1vNRFSd = this.mGoogleApiClient;
        if (n1vNRFSd != null) {
            n1vNRFSd.zDWsfFRp();
            N1vNRFSd n1vNRFSd2 = this.mGoogleApiClient;
            if (n1vNRFSd2 != null) {
                n1vNRFSd2.mTWLV(this);
            }
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    public final void openLocationSetting(View view) {
        startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
    }

    @Override // com.paytmbank.walletnew.SIr4G1u
    public void registerNewLocationNotifier(PNhZ1c notifier) {
        Intrinsics.checkNotNullParameter(notifier, "notifier");
        this.mNotifierlist.add(notifier);
    }

    public final void registerNewLocationchangeNotifier(MY3jR notifier) {
        Intrinsics.checkNotNullParameter(notifier, "notifier");
        this.mLocationChangeNotifierList.add(notifier);
    }

    public final void replaceFragments(Fragment newFragment) {
        Intrinsics.checkNotNullParameter(newFragment, "newFragment");
        try {
            if (isFinishing()) {
                return;
            }
            UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
            Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
            Fragment fragment = this.mCurrentFragment;
            if (fragment != null) {
                Intrinsics.checkNotNull(fragment);
                uvR31TdRtsRj.rtsRj(fragment);
            }
            this.mUserMovedOut = true;
            uvR31TdRtsRj.n84TFkA9(IN53Wicu.nearbywithoutfilterfragment, newFragment, newFragment.getClass().getSimpleName());
            uvR31TdRtsRj.oZ7qYn("category");
            uvR31TdRtsRj.qLLw0g();
            this.mCurrentFragment = newFragment;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final void setErrorLayoutVisisbility(int visibility) {
        LinearLayout linearLayout = this.mErrorLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(visibility);
        }
    }

    public final void setHideNearbyTab(boolean z10) {
        this.isHideNearbyTab = z10;
    }

    public final void setTabsPaytmPartnerList(ArrayList<Object> response, String tabname) {
        Intrinsics.checkNotNullParameter(tabname, "tabname");
        if (response == null || response.size() == 0 || TextUtils.isEmpty(tabname)) {
            return;
        }
        if (this.mNearbyTabsDataMap == null) {
            this.mNearbyTabsDataMap = new HashMap<>();
        }
        ArrayList<Object> currenttabCurrentData = getCurrenttabCurrentData(tabname);
        currenttabCurrentData.addAll(response);
        HashMap<String, ArrayList<Object>> map = this.mNearbyTabsDataMap;
        Intrinsics.checkNotNull(map);
        map.put(tabname, currenttabCurrentData);
    }

    public final void showCallServiceNotAvailableMsg() {
        if (this.isShowing) {
            return;
        }
        ((TextView) findViewById(IN53Wicu.error_service_not_available_tv)).setVisibility(0);
        this.isShowing = true;
        new Handler().postDelayed(new Runnable() { // from class: q9.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                NearByAddMoneyActivity.showCallServiceNotAvailableMsg$lambda$2(this.njNibPNp);
            }
        }, 2500L);
    }

    public final boolean showErrorMessage() {
        View viewInflate;
        if (ArqY6z.eszJ2B0a().zDWsfFRp(this.mLocationManager)) {
            if (Lx1jI.eGN7m5(this)) {
                return false;
            }
            LayoutInflater layoutInflater = this.mLayoutInflater;
            viewInflate = layoutInflater != null ? layoutInflater.inflate(UpCEL.error_location_off_addmoney, (ViewGroup) null) : null;
            LinearLayout linearLayout = this.mErrorLayout;
            if (linearLayout != null) {
                linearLayout.removeAllViews();
            }
            LinearLayout linearLayout2 = this.mErrorLayout;
            if (linearLayout2 != null) {
                linearLayout2.addView(viewInflate);
            }
            LinearLayout linearLayout3 = this.mErrorLayout;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(0);
            }
            return true;
        }
        if (Double.compare(this.mPastLocation[0], 0.0d) != 0 || Double.compare(this.mPastLocation[1], 0.0d) != 0) {
            showNoLocationBanner(true);
            return false;
        }
        LayoutInflater layoutInflater2 = this.mLayoutInflater;
        viewInflate = layoutInflater2 != null ? layoutInflater2.inflate(UpCEL.error_location_off_addmoney, (ViewGroup) null) : null;
        LinearLayout linearLayout4 = this.mErrorLayout;
        if (linearLayout4 != null) {
            linearLayout4.removeAllViews();
        }
        LinearLayout linearLayout5 = this.mErrorLayout;
        if (linearLayout5 != null) {
            linearLayout5.addView(viewInflate);
        }
        LinearLayout linearLayout6 = this.mErrorLayout;
        if (linearLayout6 != null) {
            linearLayout6.setVisibility(0);
        }
        showNoLocationBanner(false);
        return true;
    }

    public void unRegisterLocationNotifier(PNhZ1c notifier) {
        Intrinsics.checkNotNullParameter(notifier, "notifier");
        this.mNotifierlist.remove(notifier);
    }

    public final void unregisterNewLocationChangeNotifier(MY3jR notifier) {
        Intrinsics.checkNotNullParameter(notifier, "notifier");
        this.mLocationChangeNotifierList.remove(notifier);
    }

    @Override // jcwfs78.N1vNRFSd
    public void onConnectionSuspended(int i10) {
    }

    public final void onLocationSearchClick(View view) {
    }
}

package net.one97.storefront.view.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.PxxW8Q1;
import androidx.core.view.ZIAa4n;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.ZKBAd;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.auth.OAuthDataProviderImpl;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.orflow.Utility;
import net.one97.storefront.R;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.customviews.PriceRangeSeekBar;
import net.one97.storefront.databinding.Tabbed1FilterActivityBinding;
import net.one97.storefront.listeners.IOnTabbed1FilterClickListener;
import net.one97.storefront.listeners.ITabed1FilterValueListener;
import net.one97.storefront.modal.grid.CJRFilterItem;
import net.one97.storefront.modal.grid.CJRFilterValue;
import net.one97.storefront.modal.grid.CJRFrontEndFilter;
import net.one97.storefront.modal.grid.CJRGrid;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.FilterWidgetUtils;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.UrlUtils;
import net.one97.storefront.view.adapter.SFTabbed1FilterRecyclerViewAdapter;
import net.one97.storefront.view.fragment.FilterPriceSliderFragment;
import net.one97.storefront.view.fragment.SFTabbed1FilterDetailFragment;
import net.one97.storefront.view.fragment.Tabed1FilterLinearRectFragment;
import net.one97.storefront.view.viewmodel.SFTabbed1ViewModel;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import net.one97.storefront.widgets.component.tooltip.ITooltipManager;
import net.one97.storefront.widgets.component.tooltip.TooltipViewProvider;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020^H\u0014J\u0012\u0010_\u001a\u00020\\2\b\u0010`\u001a\u0004\u0018\u00010aH\u0014J\b\u0010b\u001a\u00020\\H\u0002J\u0010\u0010c\u001a\u00020\\2\u0006\u0010d\u001a\u00020,H\u0002J\u0012\u0010e\u001a\u0004\u0018\u00010\u00072\u0006\u0010f\u001a\u00020gH\u0002J\b\u0010n\u001a\u00020\\H\u0002J\u000e\u0010o\u001a\u00020p2\u0006\u0010f\u001a\u00020gJ\u001e\u0010q\u001a\n\u0012\u0004\u0012\u000209\u0018\u0001022\u000e\u00101\u001a\n\u0012\u0004\u0012\u000203\u0018\u000102J\u0012\u0010r\u001a\u0004\u0018\u00010\u00072\u0006\u0010f\u001a\u00020gH\u0002J\u0018\u0010s\u001a\n\u0012\u0004\u0012\u000203\u0018\u0001022\u0006\u0010f\u001a\u00020gH\u0002J\u0012\u0010t\u001a\u0004\u0018\u00010\u00192\u0006\u0010f\u001a\u00020gH\u0002J\u0012\u0010u\u001a\u0004\u0018\u00010\u00072\u0006\u0010f\u001a\u00020gH\u0002J\u0012\u0010v\u001a\u0004\u0018\u00010\u00072\u0006\u0010f\u001a\u00020gH\u0002J\u0012\u0010w\u001a\u0004\u0018\u00010\u00072\u0006\u0010f\u001a\u00020gH\u0002J\u0012\u0010x\u001a\u0004\u0018\u00010\u00072\u0006\u0010f\u001a\u00020gH\u0002J\u0010\u0010y\u001a\u00020,2\u0006\u0010f\u001a\u00020gH\u0002J,\u0010}\u001a\u00020\\2\u0006\u0010~\u001a\u00020p2\b\u0010\u007f\u001a\u0004\u0018\u0001032\u0007\u0010\u0080\u0001\u001a\u0002092\u0007\u0010\u0081\u0001\u001a\u00020,H\u0016J-\u0010\u0082\u0001\u001a\u00020\\2\u0007\u0010\u0083\u0001\u001a\u00020\u00072\u0007\u0010\u0084\u0001\u001a\u00020,2\u0007\u0010\u0085\u0001\u001a\u00020,2\u0007\u0010\u0086\u0001\u001a\u00020\u0007H\u0016J\u0018\u0010\u0087\u0001\u001a\u00020\\2\u0006\u0010~\u001a\u00020p2\u0007\u0010\u0088\u0001\u001a\u00020,J\u001a\u0010\u0092\u0001\u001a\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0093\u0001J\u0007\u0010\u0097\u0001\u001a\u00020\\J\u0007\u0010\u0098\u0001\u001a\u00020\\J\t\u0010\u0099\u0001\u001a\u00020\\H\u0002J\u0007\u0010\u009a\u0001\u001a\u00020\\J\u0012\u0010\u009b\u0001\u001a\u00020\\2\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u0007J\u0014\u0010\u009d\u0001\u001a\u00020\\2\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u0007H\u0002J\t\u0010\u009f\u0001\u001a\u00020\\H\u0002J,\u0010 \u0001\u001a\u00020\\2\u0006\u0010~\u001a\u00020p2\u0007\u0010¡\u0001\u001a\u00020,2\u0007\u0010¢\u0001\u001a\u00020\u00072\u0007\u0010\u0088\u0001\u001a\u00020,H\u0002J\"\u0010£\u0001\u001a\u00020\\2\u000e\u00101\u001a\n\u0012\u0004\u0012\u000203\u0018\u0001022\u0007\u0010\u0088\u0001\u001a\u00020,H\u0002J\u001a\u0010¤\u0001\u001a\u00020\\2\u0006\u0010~\u001a\u00020p2\u0007\u0010\u0088\u0001\u001a\u00020,H\u0002J\u0007\u0010¥\u0001\u001a\u00020\\J\u0016\u0010¦\u0001\u001a\u0004\u0018\u0001092\t\u0010§\u0001\u001a\u0004\u0018\u000103H\u0002J#\u0010¨\u0001\u001a\u00020\\2\u0006\u0010~\u001a\u00020p2\u0007\u0010©\u0001\u001a\u00020\u00132\u0007\u0010\u0088\u0001\u001a\u00020,H\u0002J7\u0010ª\u0001\u001a\u0004\u0018\u00010\u00072\b\u0010<\u001a\u0004\u0018\u00010\u00072\u000f\u0010«\u0001\u001a\n\u0012\u0004\u0012\u000203\u0018\u0001022\u000f\u0010¬\u0001\u001a\n\u0012\u0004\u0012\u00020X\u0018\u000102H\u0002J\u0019\u0010\u00ad\u0001\u001a\n\u0012\u0004\u0012\u000203\u0018\u0001022\u0006\u0010~\u001a\u00020pH\u0002J\t\u0010®\u0001\u001a\u00020\\H\u0016J\u000b\u0010¯\u0001\u001a\u0004\u0018\u00010\u0007H\u0016J\t\u0010°\u0001\u001a\u00020,H\u0016J\t\u0010±\u0001\u001a\u00020,H\u0016J\u0017\u0010²\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030´\u0001020³\u0001H\u0016J\n\u0010µ\u0001\u001a\u00030¶\u0001H\u0016R\u001b\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\n\"\u0004\b \u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\n\"\u0004\b$\u0010!R\u001c\u0010%\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\n\"\u0004\b'\u0010!R\u001c\u0010(\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\n\"\u0004\b*\u0010!R\u001a\u0010+\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010-\"\u0004\b.\u0010/R\u0010\u00100\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u00101\u001a\n\u0012\u0004\u0012\u000203\u0018\u000102X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00108\u001a\n\u0012\u0004\u0012\u000209\u0018\u000102X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u00105\"\u0004\b;\u00107R\u001c\u0010<\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\n\"\u0004\b>\u0010!R\u001c\u0010?\u001a\u0004\u0018\u00010@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001c\u0010E\u001a\u0004\u0018\u00010FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001c\u0010K\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010\n\"\u0004\bM\u0010!R\u001c\u0010N\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010\n\"\u0004\bP\u0010!R\u001c\u0010Q\u001a\u0004\u0018\u00010RX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010W\u001a\n\u0012\u0004\u0012\u00020X\u0018\u000102X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u00105\"\u0004\bZ\u00107R\u001c\u0010h\u001a\u0004\u0018\u00010iX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u001a\u0010z\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u0010-\"\u0004\b|\u0010/R:\u0010\u0089\u0001\u001a(\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u008a\u0001j\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007`\u008b\u0001¢\u0006\n\n\u0000\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R:\u0010\u008e\u0001\u001a(\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u008a\u0001j\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007`\u008b\u0001¢\u0006\n\n\u0000\u001a\u0006\b\u008f\u0001\u0010\u008d\u0001R:\u0010\u0090\u0001\u001a(\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u008a\u0001j\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007`\u008b\u0001¢\u0006\n\n\u0000\u001a\u0006\b\u0091\u0001\u0010\u008d\u0001R\u001d\u0010\u0094\u0001\u001a\u00020,X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0095\u0001\u0010-\"\u0005\b\u0096\u0001\u0010/¨\u0006·\u0001"}, d2 = {"Lnet/one97/storefront/view/activity/SFTabbed1FilterActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "Lnet/one97/storefront/listeners/IOnTabbed1FilterClickListener;", "Lnet/one97/storefront/widgets/callback/ISFContainerDataProvider;", "<init>", "()V", RkpDetection.RKP_TAG, "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "Ljava/lang/String;", "mActivityFilterBinding", "Lnet/one97/storefront/databinding/Tabbed1FilterActivityBinding;", "getMActivityFilterBinding", "()Lnet/one97/storefront/databinding/Tabbed1FilterActivityBinding;", "setMActivityFilterBinding", "(Lnet/one97/storefront/databinding/Tabbed1FilterActivityBinding;)V", "mGridResponse", "Lnet/one97/storefront/modal/grid/CJRGrid;", "getMGridResponse", "()Lnet/one97/storefront/modal/grid/CJRGrid;", "setMGridResponse", "(Lnet/one97/storefront/modal/grid/CJRGrid;)V", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "getView", "()Lnet/one97/storefront/modal/sfcommon/View;", "setView", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "tabName", "getTabName", "setTabName", "(Ljava/lang/String;)V", "tabId", "getTabId", "setTabId", "tabBannerId", "getTabBannerId", "setTabBannerId", "tabRequestId", "getTabRequestId", "setTabRequestId", OAuthDataProviderImpl.IS_DARK_MODE, "", "()Z", "setDarkMode", "(Z)V", "hostUiType", "mFilterList", "", "Lnet/one97/storefront/modal/grid/CJRFilterItem;", "getMFilterList", "()Ljava/util/List;", "setMFilterList", "(Ljava/util/List;)V", "mFilterDetailFragmentList", "Lnet/one97/storefront/view/fragment/SFTabbed1FilterDetailFragment;", "getMFilterDetailFragmentList", "setMFilterDetailFragmentList", "mGridUrl", "getMGridUrl", "setMGridUrl", "mViewModel", "Lnet/one97/storefront/view/viewmodel/SFTabbed1ViewModel;", "getMViewModel", "()Lnet/one97/storefront/view/viewmodel/SFTabbed1ViewModel;", "setMViewModel", "(Lnet/one97/storefront/view/viewmodel/SFTabbed1ViewModel;)V", "mCurrentFragment", "Landroidx/fragment/app/Fragment;", "getMCurrentFragment", "()Landroidx/fragment/app/Fragment;", "setMCurrentFragment", "(Landroidx/fragment/app/Fragment;)V", "mAppliedFilter", "getMAppliedFilter", "setMAppliedFilter", "mInitialUrl", "getMInitialUrl", "setMInitialUrl", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "setCustomAction", "(Lnet/one97/storefront/widgets/callback/CustomAction;)V", "mFrontendFilter", "Lnet/one97/storefront/modal/grid/CJRFrontEndFilter;", "getMFrontendFilter", "setMFrontendFilter", "attachBaseContext", "", "newBase", "Landroid/content/Context;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setUpDarkMode", "changeStatusBarColor", "darkMode", "getInitialUrl", SDKConstants.PUSH_FROM_INTENT, "Landroid/content/Intent;", "adapter", "Lnet/one97/storefront/view/adapter/SFTabbed1FilterRecyclerViewAdapter;", "getAdapter", "()Lnet/one97/storefront/view/adapter/SFTabbed1FilterRecyclerViewAdapter;", "setAdapter", "(Lnet/one97/storefront/view/adapter/SFTabbed1FilterRecyclerViewAdapter;)V", "setupRecyclerView", "getPosition", "", "getFilterDetailFragmentList", "getGridUrl", "getFilterList", "getSfView", "getSfTabName", "getSfTabId", "getSfTabBannerId", "getSfTabRequestId", "getIsDarkMode", "firstCallAfterClearAll", "getFirstCallAfterClearAll", "setFirstCallAfterClearAll", "onFilterItemClick", "position", TooltipItemAddressModel.TYPE_ITEM, "detailFragment", "isIntialLoad", "onCategoryFilterClick", "id", "isParent", "isSelected", "parentId", "applyFilters", "isFinishRequested", "filterCategorySelected", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getFilterCategorySelected", "()Ljava/util/HashMap;", "applyAllQueryParam", "getApplyAllQueryParam", "applyAllQueryParamAfterClearAll", "getApplyAllQueryParamAfterClearAll", "getSelectedFilter", "Landroid/util/Pair;", "clearAll", "getClearAll", "setClearAll", "handleClearAll", "handleClose", "fireCloseClickEvent", "handleApplyAll", "fireFilterApplyEvent", "filterValue", "fireFilterApplyCustomEvent", "appliedFilter", "closeActivity", "onUrlUpdate", "isCategoryTree", "url", "handleClearLocally", "hitApi", "hitClearAllApi", "getDetailFragment", "filterItem", "handleSuccessResponse", "cjrGrid", "getSanitizedGridUrl", "filterList", "frontEndFilterList", "getModifiedFilterList", "onBackPressed", "getStorefrontUIType", "isPaytmColorSupported", "isPaytmDarkEnabled", "getPageObstructions", "Lkotlin/Function0;", "Landroid/view/View;", "getTooltipManager", "Lnet/one97/storefront/widgets/component/tooltip/ITooltipManager;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFTabbed1FilterActivity extends PaytmActivity implements IOnTabbed1FilterClickListener, ISFContainerDataProvider {
    public static final int $stable = 8;
    private SFTabbed1FilterRecyclerViewAdapter adapter;
    private boolean clearAll;
    private CustomAction customAction;
    private boolean firstCallAfterClearAll;
    private String hostUiType;
    private boolean isDarkMode;
    private Tabbed1FilterActivityBinding mActivityFilterBinding;
    private String mAppliedFilter;
    private Fragment mCurrentFragment;
    private List<? extends SFTabbed1FilterDetailFragment> mFilterDetailFragmentList;
    private List<? extends CJRFilterItem> mFilterList;
    private List<? extends CJRFrontEndFilter> mFrontendFilter;
    private CJRGrid mGridResponse;
    private String mGridUrl;
    private String mInitialUrl;
    private SFTabbed1ViewModel mViewModel;
    private String tabBannerId;
    private String tabId;
    private String tabName;
    private String tabRequestId;
    private View view;
    private final String TAG = SFTabbed1FilterActivity.class.getSimpleName();
    private final HashMap<String, String> filterCategorySelected = new HashMap<>();
    private final HashMap<String, String> applyAllQueryParam = new HashMap<>();
    private final HashMap<String, String> applyAllQueryParamAfterClearAll = new HashMap<>();

    private final void changeStatusBarColor(boolean darkMode) {
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.clearFlags(67108864);
        window.setStatusBarColor(SFPaletteUtility.resolveColor$default(this, SFPaletteUtility.createSfBgColor(SFPalette.BG.PAGE_BG_COLOR, R.color.sf_white, null, this.customAction), false, 4, null));
        PxxW8Q1 pxxW8Q1AXYSYCVY = ZIAa4n.aXYSYCVY(window, window.getDecorView());
        if (pxxW8Q1AXYSYCVY != null) {
            pxxW8Q1AXYSYCVY.ivfTYNl(!CustomActionHelper.INSTANCE.isDarkModeEnabled(this.customAction));
        }
    }

    private final void closeActivity() {
        Intent intent = new Intent(SFConstants.BROADCAST_ACTION_UPDATE_GRID);
        intent.putExtra(SFConstants.INTENT_KEY_GRID_DATA, this.mGridResponse);
        intent.putExtra(SFConstants.INTENT_KEY_GRID_URL, this.mGridUrl);
        setResult(-1, intent);
        finish();
    }

    private final void fireCloseClickEvent() {
        HashMap<String, Object> map = new HashMap<>();
        map.put(GAUtil.EVENT, "custom_event");
        map.put("event_action", "cancel_clicked");
        View view = this.view;
        if (view != null) {
            map.put("vertical_name", view.getVerticalName());
            Object id2 = view.getId();
            if (id2 == null) {
                id2 = "";
            }
            map.put("view_id", id2);
            String gaKey = view.getGaKey();
            if (gaKey == null) {
                gaKey = "";
            }
            map.put("screenName", gaKey);
            map.put("event_category", view.getType());
        }
        String str = this.tabName;
        if (str == null) {
            str = "";
        }
        map.put("title", str);
        String str2 = this.tabId;
        if (str2 == null) {
            str2 = "";
        }
        map.put("id", str2);
        String str3 = this.tabRequestId;
        if (str3 == null) {
            str3 = "";
        }
        map.put("request_id", str3);
        String str4 = this.tabBannerId;
        map.put("bannerId", str4 != null ? str4 : "");
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    private final void fireFilterApplyCustomEvent(String appliedFilter) {
        HashMap<String, Object> map = new HashMap<>();
        map.put(GAUtil.EVENT, "custom_event");
        map.put("event_action", Utility.ACTION_APPLY_CLICKED);
        map.put("event_label", "filter_" + appliedFilter + "_applied");
        View view = this.view;
        if (view != null) {
            map.put("vertical_name", view.getVerticalName());
            Object id2 = view.getId();
            if (id2 == null) {
                id2 = "";
            }
            map.put("view_id", id2);
            String gaKey = view.getGaKey();
            if (gaKey == null) {
                gaKey = "";
            }
            map.put("screenName", gaKey);
            map.put("event_category", view.getType());
        }
        String str = this.tabName;
        if (str == null) {
            str = "";
        }
        map.put("title", str);
        String str2 = this.tabId;
        if (str2 == null) {
            str2 = "";
        }
        map.put("id", str2);
        String str3 = this.tabRequestId;
        if (str3 == null) {
            str3 = "";
        }
        map.put("request_id", str3);
        String str4 = this.tabBannerId;
        map.put("bannerId", str4 != null ? str4 : "");
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    private final SFTabbed1FilterDetailFragment getDetailFragment(CJRFilterItem filterItem) {
        if (filterItem == null || !(Intrinsics.areEqual("linear-rectangular", filterItem.getType()) || Intrinsics.areEqual(SFConstants.RADIO_BUTTON, filterItem.getType()))) {
            return (filterItem == null || !Intrinsics.areEqual("range-slider", filterItem.getType())) ? Tabed1FilterLinearRectFragment.INSTANCE.getInstance(filterItem, this.customAction) : FilterPriceSliderFragment.getInstance(filterItem, this.customAction);
        }
        return Tabed1FilterLinearRectFragment.INSTANCE.getInstance(filterItem, this.customAction);
    }

    private final List<CJRFilterItem> getFilterList(Intent intent) {
        Serializable serializableExtra = intent.getSerializableExtra(SFConstants.INTENT_KEY_GRID_DATA);
        if (!(serializableExtra instanceof CJRGrid)) {
            return new ArrayList();
        }
        CJRGrid cJRGrid = (CJRGrid) serializableExtra;
        this.mGridResponse = cJRGrid;
        if (cJRGrid != null) {
            return cJRGrid.getFilterList();
        }
        return null;
    }

    private final String getGridUrl(Intent intent) {
        if (intent.hasExtra(SFConstants.INTENT_KEY_GRID_URL)) {
            return intent.getStringExtra(SFConstants.INTENT_KEY_GRID_URL);
        }
        return null;
    }

    private final String getInitialUrl(Intent intent) {
        if (intent.hasExtra(SFConstants.INTENT_KEY_GRID_INTIAL_URL)) {
            return intent.getStringExtra(SFConstants.INTENT_KEY_GRID_INTIAL_URL);
        }
        return null;
    }

    private final boolean getIsDarkMode(Intent intent) {
        if (intent.hasExtra("is_dark")) {
            return intent.getBooleanExtra("is_dark", false);
        }
        return false;
    }

    private final List<CJRFilterItem> getModifiedFilterList(int position) {
        CJRGrid cJRGrid = this.mGridResponse;
        Intrinsics.checkNotNull(cJRGrid);
        List<CJRFilterItem> filterList = cJRGrid.getFilterList();
        List<CJRFilterItem> VALID_FILTER_ITEMS = FilterWidgetUtils.VALID_FILTER_ITEMS;
        Intrinsics.checkNotNullExpressionValue(VALID_FILTER_ITEMS, "VALID_FILTER_ITEMS");
        filterList.retainAll(VALID_FILTER_ITEMS);
        FilterWidgetUtils.sanitizeFilterUtils(filterList);
        return FilterWidgetUtils.filterToggle(position, filterList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList getPageObstructions$lambda$19() {
        return new ArrayList();
    }

    private final String getSanitizedGridUrl(String mGridUrl, List<? extends CJRFilterItem> filterList, List<? extends CJRFrontEndFilter> frontEndFilterList) {
        Set<String> queryParameterNames;
        Uri uri = mGridUrl != null ? Uri.parse(mGridUrl) : null;
        HashMap map = new HashMap();
        if (uri != null && (queryParameterNames = uri.getQueryParameterNames()) != null) {
            for (String str : queryParameterNames) {
                map.put(str, uri.getQueryParameter(str));
            }
        }
        HashMap map2 = new HashMap();
        if (filterList != null) {
            for (CJRFilterItem cJRFilterItem : filterList) {
                List<CJRFilterValue> filterApplied = cJRFilterItem.getFilterApplied();
                String filterParam = cJRFilterItem.getFilterParam();
                if (!TextUtils.isEmpty(filterParam)) {
                    ArrayList arrayList = new ArrayList();
                    if (StringsKt.equals(filterParam, "price", true)) {
                        CJRFilterValue filterAppliedRange = cJRFilterItem.getFilterAppliedRange();
                        if (filterAppliedRange != null) {
                            arrayList.add(String.valueOf(filterAppliedRange.getAbsoluteMin()));
                            arrayList.add(String.valueOf(filterAppliedRange.getAbsoluteMax()));
                        }
                    } else if (filterApplied != null) {
                        for (CJRFilterValue cJRFilterValue : filterApplied) {
                            if (!TextUtils.isEmpty(cJRFilterValue.getID())) {
                                String id2 = cJRFilterValue.getID();
                                Intrinsics.checkNotNullExpressionValue(id2, "getID(...)");
                                arrayList.add(id2);
                            }
                        }
                    }
                    map2.put(filterParam, StringUtils.join(arrayList, ","));
                }
            }
        }
        if (frontEndFilterList != null) {
            for (CJRFrontEndFilter cJRFrontEndFilter : frontEndFilterList) {
                List<CJRFilterValue> appliedFrontEndFiltersList = cJRFrontEndFilter.getAppliedFrontEndFiltersList();
                String filterParam2 = cJRFrontEndFilter.getFilterParam();
                if (!TextUtils.isEmpty(filterParam2)) {
                    ArrayList arrayList2 = new ArrayList();
                    if (appliedFrontEndFiltersList != null) {
                        for (CJRFilterValue cJRFilterValue2 : appliedFrontEndFiltersList) {
                            if (!TextUtils.isEmpty(cJRFilterValue2.getID())) {
                                String id3 = cJRFilterValue2.getID();
                                Intrinsics.checkNotNullExpressionValue(id3, "getID(...)");
                                arrayList2.add(id3);
                            }
                        }
                    }
                    map2.put(filterParam2, StringUtils.join(arrayList2, ","));
                }
            }
        }
        if (uri == null) {
            return mGridUrl;
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        for (String str2 : map.keySet()) {
            builderClearQuery = builderClearQuery.appendQueryParameter(str2, (String) (map2.containsKey(str2) ? map2.get(str2) : map.get(str2)));
        }
        return builderClearQuery.build().toString();
    }

    private final String getSfTabBannerId(Intent intent) {
        if (intent.hasExtra(SFConstants.INTENT_SF_TAB_BANNER_ID)) {
            return intent.getStringExtra(SFConstants.INTENT_SF_TAB_BANNER_ID);
        }
        return null;
    }

    private final String getSfTabId(Intent intent) {
        if (intent.hasExtra(SFConstants.INTENT_SF_TAB_ID)) {
            return intent.getStringExtra(SFConstants.INTENT_SF_TAB_ID);
        }
        return null;
    }

    private final String getSfTabName(Intent intent) {
        if (intent.hasExtra(SFConstants.INTENT_SF_TAB_NAME)) {
            return intent.getStringExtra(SFConstants.INTENT_SF_TAB_NAME);
        }
        return null;
    }

    private final String getSfTabRequestId(Intent intent) {
        if (intent.hasExtra(SFConstants.INTENT_SF_TAB_REQUEST_ID)) {
            return intent.getStringExtra(SFConstants.INTENT_SF_TAB_REQUEST_ID);
        }
        return null;
    }

    private final View getSfView(Intent intent) {
        Serializable serializableExtra = intent.getSerializableExtra(SFConstants.INTENT_SF_VIEW);
        if (!(serializableExtra instanceof View)) {
            return null;
        }
        View view = (View) serializableExtra;
        this.view = view;
        return view;
    }

    private final void handleClearLocally(List<? extends CJRFilterItem> mFilterList, boolean isFinishRequested) {
        CJRFilterItem cJRFilterItem;
        List<? extends SFTabbed1FilterDetailFragment> list = this.mFilterDetailFragmentList;
        Intrinsics.checkNotNull(list);
        int i10 = 0;
        for (SFTabbed1FilterDetailFragment sFTabbed1FilterDetailFragment : list) {
            if (mFilterList == null || (cJRFilterItem = mFilterList.get(i10)) == null) {
                cJRFilterItem = null;
            }
            sFTabbed1FilterDetailFragment.onClear(cJRFilterItem);
            i10++;
        }
        if (isFinishRequested) {
            closeActivity();
        }
    }

    private final void handleSuccessResponse(int position, CJRGrid cjrGrid, boolean isFinishRequested) {
        SFTabbed1FilterActivity sFTabbed1FilterActivity;
        RecyclerView recyclerView;
        this.mGridUrl = getSanitizedGridUrl(this.mGridUrl, cjrGrid.getFilterList(), cjrGrid.getFrontEndFilterList());
        this.mGridResponse = cjrGrid;
        this.mFrontendFilter = cjrGrid.getFrontEndFilterList();
        if (isFinishRequested) {
            closeActivity();
            return;
        }
        List<CJRFilterItem> modifiedFilterList = getModifiedFilterList(position);
        this.mFilterList = modifiedFilterList;
        List<SFTabbed1FilterDetailFragment> filterDetailFragmentList = getFilterDetailFragmentList(modifiedFilterList);
        this.mFilterDetailFragmentList = filterDetailFragmentList;
        if (filterDetailFragmentList != null) {
            sFTabbed1FilterActivity = this;
            sFTabbed1FilterActivity.adapter = new SFTabbed1FilterRecyclerViewAdapter(this.mFilterList, filterDetailFragmentList, sFTabbed1FilterActivity, position, this.customAction);
        } else {
            sFTabbed1FilterActivity = this;
        }
        SFTabbed1FilterRecyclerViewAdapter sFTabbed1FilterRecyclerViewAdapter = sFTabbed1FilterActivity.adapter;
        if (sFTabbed1FilterRecyclerViewAdapter != null) {
            Tabbed1FilterActivityBinding tabbed1FilterActivityBinding = sFTabbed1FilterActivity.mActivityFilterBinding;
            sFTabbed1FilterRecyclerViewAdapter.setRecyclerView(tabbed1FilterActivityBinding != null ? tabbed1FilterActivityBinding.rvFilter : null);
        }
        Tabbed1FilterActivityBinding tabbed1FilterActivityBinding2 = sFTabbed1FilterActivity.mActivityFilterBinding;
        if (tabbed1FilterActivityBinding2 == null || (recyclerView = tabbed1FilterActivityBinding2.rvFilter) == null) {
            return;
        }
        recyclerView.setAdapter(sFTabbed1FilterActivity.adapter);
    }

    private final void hitApi(final int position, final boolean isFinishRequested) {
        SFTabbed1ViewModel sFTabbed1ViewModel;
        ProgressBar progressBar;
        Tabbed1FilterActivityBinding tabbed1FilterActivityBinding = this.mActivityFilterBinding;
        if (tabbed1FilterActivityBinding != null && (progressBar = tabbed1FilterActivityBinding.progressBar) != null) {
            progressBar.setVisibility(0);
        }
        String str = this.mGridUrl;
        if (str == null || (sFTabbed1ViewModel = this.mViewModel) == null) {
            return;
        }
        ZKBAd zKBAdFetchGridResponse$default = SFTabbed1ViewModel.fetchGridResponse$default(sFTabbed1ViewModel, this, str, 0, 4, null);
        if (zKBAdFetchGridResponse$default != null) {
            zKBAdFetchGridResponse$default.observe(this, new SFTabbed1FilterActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: net.one97.storefront.view.activity.PGzD6265
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SFTabbed1FilterActivity.hitApi$lambda$17$lambda$16(this.njNibPNp, position, isFinishRequested, (CJRGrid) obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit hitApi$lambda$17$lambda$16(SFTabbed1FilterActivity sFTabbed1FilterActivity, int i10, boolean z10, CJRGrid cJRGrid) {
        ProgressBar progressBar;
        Tabbed1FilterActivityBinding tabbed1FilterActivityBinding = sFTabbed1FilterActivity.mActivityFilterBinding;
        if (tabbed1FilterActivityBinding != null && (progressBar = tabbed1FilterActivityBinding.progressBar) != null) {
            progressBar.setVisibility(8);
        }
        if (cJRGrid != null) {
            sFTabbed1FilterActivity.handleSuccessResponse(i10, cJRGrid, z10);
        } else {
            LogUtils.e(sFTabbed1FilterActivity.TAG, "Failed to load data");
        }
        return Unit.INSTANCE;
    }

    private final void onUrlUpdate(int position, boolean isCategoryTree, String url, boolean isFinishRequested) {
        String str = this.mGridUrl;
        if (str == null) {
            str = "";
        }
        if (url.compareTo(str) != 0 || this.clearAll) {
            this.mGridUrl = url;
            hitApi(position, isFinishRequested);
        } else if (StringsKt.equals(this.mGridUrl, this.mInitialUrl, true)) {
            handleClearLocally(this.mFilterList, isFinishRequested);
        } else {
            closeActivity();
        }
        this.clearAll = false;
    }

    private final void setUpDarkMode() {
        TextView textView;
        TextView textView2;
        LinearLayout linearLayout;
        RecyclerView recyclerView;
        TextView textView3;
        TextView textView4;
        ConstraintLayout constraintLayout;
        Tabbed1FilterActivityBinding tabbed1FilterActivityBinding = this.mActivityFilterBinding;
        if (tabbed1FilterActivityBinding != null && (constraintLayout = tabbed1FilterActivityBinding.ccFilterPage) != null) {
            SFPaletteUtility.setSfBgColor(constraintLayout, SFPaletteUtility.createSfBgColor(SFPalette.BG.PAGE_BG_COLOR, R.color.color_F5F5F5, null, this.customAction));
        }
        Tabbed1FilterActivityBinding tabbed1FilterActivityBinding2 = this.mActivityFilterBinding;
        if (tabbed1FilterActivityBinding2 != null && (textView4 = tabbed1FilterActivityBinding2.tvClearAll) != null) {
            SFPaletteUtility.setSfTextColor(textView4, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.CTA_TEXT_COLOR, R.color.color_004299, null, this.customAction));
        }
        Tabbed1FilterActivityBinding tabbed1FilterActivityBinding3 = this.mActivityFilterBinding;
        if (tabbed1FilterActivityBinding3 != null && (textView3 = tabbed1FilterActivityBinding3.tvFilterPageName) != null) {
            SFPaletteUtility.setSfTextColor(textView3, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.color_282828, null, this.customAction));
        }
        Tabbed1FilterActivityBinding tabbed1FilterActivityBinding4 = this.mActivityFilterBinding;
        if (tabbed1FilterActivityBinding4 != null && (recyclerView = tabbed1FilterActivityBinding4.rvFilter) != null) {
            SFPaletteUtility.setSfBgColor(recyclerView, SFPaletteUtility.createSfBgColor(SFPalette.BG.BACKGROUND_OFFSET_2_MEDIUM, R.color.color_F5F5F5, null, this.customAction));
        }
        Tabbed1FilterActivityBinding tabbed1FilterActivityBinding5 = this.mActivityFilterBinding;
        if (tabbed1FilterActivityBinding5 != null && (linearLayout = tabbed1FilterActivityBinding5.lytFilterClose) != null) {
            SFPaletteUtility.setSfBgColor(linearLayout, SFPaletteUtility.createSfBgColor(SFPalette.BG.VIEW_BG_COLOR, R.color.sf_white, null, this.customAction));
        }
        Tabbed1FilterActivityBinding tabbed1FilterActivityBinding6 = this.mActivityFilterBinding;
        if (tabbed1FilterActivityBinding6 != null && (textView2 = tabbed1FilterActivityBinding6.tvClose) != null) {
            SFPalette.TEXT text = SFPalette.TEXT.CTA_TEXT_COLOR;
            int i10 = R.color.color_004299;
            SFPaletteUtility.setSfTextColor(textView2, SFPaletteUtility.createSfTextColor(text, i10, null, this.customAction));
            int iResolveColor$default = SFPaletteUtility.resolveColor$default(this, SFPaletteUtility.createSfBgColor(SFPalette.BG.BACKGROUND_NEUTRAL_INVERSE, R.color.sf_white, null, this.customAction), false, 4, null);
            int iResolveColor$default2 = SFPaletteUtility.resolveColor$default(this, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.CTA_BORDER_PRIMARY_STRONG, i10, null, this.customAction), false, 4, null);
            Drawable background = textView2.getBackground();
            GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
            if (gradientDrawable != null) {
                gradientDrawable.setColor(iResolveColor$default);
                gradientDrawable.setStroke(PriceRangeSeekBar.dpToPx(this, 1), iResolveColor$default2);
            }
        }
        int iResolveColor$default3 = SFPaletteUtility.resolveColor$default(this, SFPaletteUtility.createSfBgColor(SFPalette.BG.CTA_PRIMARY_STRONG, R.color.color_004299, null, this.customAction), false, 4, null);
        int iResolveColor$default4 = SFPaletteUtility.resolveColor$default(this, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.BORDER_TRANSPARENT, R.color.transparent, null, this.customAction), false, 4, null);
        Tabbed1FilterActivityBinding tabbed1FilterActivityBinding7 = this.mActivityFilterBinding;
        if (tabbed1FilterActivityBinding7 == null || (textView = tabbed1FilterActivityBinding7.tvApply) == null) {
            return;
        }
        SFPaletteUtility.setSfTextColor(textView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.CTA_TEXT_UNIVERSAL_LIGHT, R.color.sf_white, null, this.customAction));
        if (textView.getBackground() instanceof GradientDrawable) {
            Drawable background2 = textView.getBackground();
            Intrinsics.checkNotNull(background2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            GradientDrawable gradientDrawable2 = (GradientDrawable) background2;
            gradientDrawable2.setColor(iResolveColor$default3);
            gradientDrawable2.setStroke(PriceRangeSeekBar.dpToPx(this, 1), iResolveColor$default4);
        }
    }

    private final void setupRecyclerView() {
        SFTabbed1FilterActivity sFTabbed1FilterActivity;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        int position = getPosition(intent);
        if (position > 0) {
            position--;
        }
        int i10 = position;
        List<? extends CJRFilterItem> list = this.mFilterList;
        if (list != null) {
            int size = list.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i11 = size - 1;
                    if (Intrinsics.areEqual(list.get(size).getTitle(), "Sort")) {
                        ((ArrayList) list).remove(size);
                    }
                    if (i11 < 0) {
                        break;
                    } else {
                        size = i11;
                    }
                }
            }
            FilterWidgetUtils.filterToggle(i10, this.mFilterList);
            List<SFTabbed1FilterDetailFragment> filterDetailFragmentList = getFilterDetailFragmentList(this.mFilterList);
            this.mFilterDetailFragmentList = filterDetailFragmentList;
            if (filterDetailFragmentList != null) {
                sFTabbed1FilterActivity = this;
                sFTabbed1FilterActivity.adapter = new SFTabbed1FilterRecyclerViewAdapter(this.mFilterList, filterDetailFragmentList, sFTabbed1FilterActivity, i10, this.customAction);
            } else {
                sFTabbed1FilterActivity = this;
            }
            SFTabbed1FilterRecyclerViewAdapter sFTabbed1FilterRecyclerViewAdapter = sFTabbed1FilterActivity.adapter;
            if (sFTabbed1FilterRecyclerViewAdapter != null) {
                Tabbed1FilterActivityBinding tabbed1FilterActivityBinding = sFTabbed1FilterActivity.mActivityFilterBinding;
                sFTabbed1FilterRecyclerViewAdapter.setRecyclerView(tabbed1FilterActivityBinding != null ? tabbed1FilterActivityBinding.rvFilter : null);
            }
            Tabbed1FilterActivityBinding tabbed1FilterActivityBinding2 = sFTabbed1FilterActivity.mActivityFilterBinding;
            if (tabbed1FilterActivityBinding2 != null && (recyclerView2 = tabbed1FilterActivityBinding2.rvFilter) != null) {
                recyclerView2.setAdapter(sFTabbed1FilterActivity.adapter);
            }
            Tabbed1FilterActivityBinding tabbed1FilterActivityBinding3 = sFTabbed1FilterActivity.mActivityFilterBinding;
            if (tabbed1FilterActivityBinding3 == null || (recyclerView = tabbed1FilterActivityBinding3.rvFilter) == null) {
                return;
            }
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
        }
    }

    public final void applyFilters(int position, boolean isFinishRequested) {
        Pair<String, String> selectedFilter = getSelectedFilter();
        if (selectedFilter == null) {
            if (isFinishRequested) {
                closeActivity();
                return;
            }
            return;
        }
        String updatedUrlForApplyAll = !this.clearAll ? UrlUtils.getUpdatedUrlForApplyAll(this.mGridUrl, this.applyAllQueryParam) : UrlUtils.getUpdatedUrlForApplyAll(this.mGridUrl, this.applyAllQueryParamAfterClearAll);
        String str = (String) selectedFilter.second;
        this.mAppliedFilter = str;
        if (Intrinsics.areEqual(str, SFConstants.INVALID_FILTER_VALUE)) {
            return;
        }
        Intrinsics.checkNotNull(updatedUrlForApplyAll);
        onUrlUpdate(position, false, updatedUrlForApplyAll, isFinishRequested);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(SFArtifact.getInstance().getCommunicationListener().getBaseContext(newBase));
    }

    public final void fireFilterApplyEvent(String filterValue) {
        if (filterValue == null || filterValue.length() <= 0) {
            return;
        }
        fireFilterApplyCustomEvent(filterValue);
    }

    public final SFTabbed1FilterRecyclerViewAdapter getAdapter() {
        return this.adapter;
    }

    public final HashMap<String, String> getApplyAllQueryParam() {
        return this.applyAllQueryParam;
    }

    public final HashMap<String, String> getApplyAllQueryParamAfterClearAll() {
        return this.applyAllQueryParamAfterClearAll;
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public HashMap<String, Integer> getBundledIconMap() {
        return ISFContainerDataProvider.DefaultImpls.getBundledIconMap(this);
    }

    public final boolean getClearAll() {
        return this.clearAll;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final HashMap<String, String> getFilterCategorySelected() {
        return this.filterCategorySelected;
    }

    public final List<SFTabbed1FilterDetailFragment> getFilterDetailFragmentList(List<? extends CJRFilterItem> mFilterList) {
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(mFilterList);
        Iterator<? extends CJRFilterItem> it2 = mFilterList.iterator();
        while (it2.hasNext()) {
            SFTabbed1FilterDetailFragment detailFragment = getDetailFragment(it2.next());
            if (detailFragment != null) {
                arrayList.add(detailFragment);
            }
        }
        return arrayList;
    }

    public final boolean getFirstCallAfterClearAll() {
        return this.firstCallAfterClearAll;
    }

    public final Tabbed1FilterActivityBinding getMActivityFilterBinding() {
        return this.mActivityFilterBinding;
    }

    public final String getMAppliedFilter() {
        return this.mAppliedFilter;
    }

    public final Fragment getMCurrentFragment() {
        return this.mCurrentFragment;
    }

    public final List<SFTabbed1FilterDetailFragment> getMFilterDetailFragmentList() {
        return this.mFilterDetailFragmentList;
    }

    public final List<CJRFilterItem> getMFilterList() {
        return this.mFilterList;
    }

    public final List<CJRFrontEndFilter> getMFrontendFilter() {
        return this.mFrontendFilter;
    }

    public final CJRGrid getMGridResponse() {
        return this.mGridResponse;
    }

    public final String getMGridUrl() {
        return this.mGridUrl;
    }

    public final String getMInitialUrl() {
        return this.mInitialUrl;
    }

    public final SFTabbed1ViewModel getMViewModel() {
        return this.mViewModel;
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public MetaDetails getMetaDetails() {
        return ISFContainerDataProvider.DefaultImpls.getMetaDetails(this);
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public Function0<List<android.view.View>> getPageObstructions() {
        return new Function0() { // from class: net.one97.storefront.view.activity.AliKj1I
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFTabbed1FilterActivity.getPageObstructions$lambda$19();
            }
        };
    }

    public final int getPosition(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent.hasExtra("position")) {
            return intent.getIntExtra("position", 0);
        }
        return 0;
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    /* JADX INFO: renamed from: getSFFlavour */
    public String getSfFlavour() {
        return ISFContainerDataProvider.DefaultImpls.getSFFlavour(this);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final Pair<String, String> getSelectedFilter() {
        String str;
        Fragment fragment = this.mCurrentFragment;
        if (!(fragment instanceof ITabed1FilterValueListener)) {
            return null;
        }
        Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type net.one97.storefront.listeners.ITabed1FilterValueListener");
        ITabed1FilterValueListener iTabed1FilterValueListener = (ITabed1FilterValueListener) fragment;
        Pair<String, String> updatedFilterValues = iTabed1FilterValueListener.getUpdatedFilterValues();
        Pair<String, String> updatedFilterCategoryTitleAndValues = iTabed1FilterValueListener.getUpdatedFilterCategoryTitleAndValues();
        if (updatedFilterCategoryTitleAndValues != null && (str = (String) updatedFilterCategoryTitleAndValues.second) != null && str.length() > 0) {
            this.filterCategorySelected.put((String) updatedFilterCategoryTitleAndValues.first, str);
        }
        this.applyAllQueryParam.put(updatedFilterValues != null ? (String) updatedFilterValues.first : null, updatedFilterValues != null ? (String) updatedFilterValues.second : null);
        if (this.clearAll) {
            this.applyAllQueryParamAfterClearAll.put(updatedFilterValues != null ? (String) updatedFilterValues.first : null, updatedFilterValues != null ? (String) updatedFilterValues.second : null);
        }
        return updatedFilterValues;
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public String getStorefrontUIType() {
        String str = this.hostUiType;
        return str == null ? "v2" : str;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final String getTabBannerId() {
        return this.tabBannerId;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public final String getTabRequestId() {
        return this.tabRequestId;
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public ITooltipManager getTooltipManager() {
        return new ITooltipManager() { // from class: net.one97.storefront.view.activity.SFTabbed1FilterActivity.getTooltipManager.1
            @Override // net.one97.storefront.widgets.component.tooltip.ITooltipManager
            public boolean fetchWalkthroughRunningStatus() {
                return false;
            }

            @Override // net.one97.storefront.widgets.component.tooltip.ITooltipManager
            public void setTooltipViewProvider(TooltipViewProvider tooltipViewProvider) {
                Intrinsics.checkNotNullParameter(tooltipViewProvider, "tooltipViewProvider");
            }

            @Override // net.one97.storefront.widgets.component.tooltip.ITooltipManager
            public void enableTooltipFromVertical() {
            }

            @Override // net.one97.storefront.widgets.component.tooltip.ITooltipManager
            public void hideCurrentTooltip() {
            }

            @Override // net.one97.storefront.widgets.component.tooltip.ITooltipManager
            public void resetWalkthroughFromVertical() {
            }

            @Override // net.one97.storefront.widgets.component.tooltip.ITooltipManager
            public void updateTooltipOnUpdate(int position) {
            }
        };
    }

    public final View getView() {
        return this.view;
    }

    public final void handleApplyAll() {
        Pair<String, String> selectedFilter = getSelectedFilter();
        Set<String> setKeySet = this.filterCategorySelected.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        fireFilterApplyEvent(CollectionsKt.joinToString$default(setKeySet, "_", null, null, 0, null, null, 62, null));
        if (selectedFilter == null) {
            applyFilters(-1, true);
            return;
        }
        String str = (String) selectedFilter.second;
        if (Intrinsics.areEqual(str, this.mAppliedFilter)) {
            closeActivity();
        } else {
            if (Intrinsics.areEqual(str, SFConstants.INVALID_FILTER_VALUE)) {
                return;
            }
            applyFilters(-1, true);
        }
    }

    public final void handleClearAll() {
        this.clearAll = true;
        this.firstCallAfterClearAll = true;
        this.applyAllQueryParamAfterClearAll.clear();
        this.filterCategorySelected.clear();
        hitClearAllApi();
    }

    public final void handleClose() {
        fireCloseClickEvent();
        finish();
    }

    public final void hitClearAllApi() {
        this.mGridUrl = this.mInitialUrl;
        hitApi(0, false);
    }

    /* JADX INFO: renamed from: isDarkMode, reason: from getter */
    public final boolean getIsDarkMode() {
        return this.isDarkMode;
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public boolean isHomeExperimentEnabled() {
        return ISFContainerDataProvider.DefaultImpls.isHomeExperimentEnabled(this);
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    /* JADX INFO: renamed from: isPaytmColorSupported */
    public boolean get$isDarkMode() {
        return true;
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    /* JADX INFO: renamed from: isPaytmDarkEnabled */
    public boolean get$isDark() {
        return this.isDarkMode;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    @Override // net.one97.storefront.listeners.IOnTabbed1FilterClickListener
    public void onCategoryFilterClick(String id2, boolean isParent, boolean isSelected, String parentId) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(parentId, "parentId");
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        this.isDarkMode = getIsDarkMode(intent);
        this.hostUiType = getIntent().getStringExtra(SFConstants.INTENT_SF_UI_TYPE);
        Uc.AAnYcst.q1ORKN(this, this.isDarkMode, true);
        super.onCreate(savedInstanceState);
        this.customAction = new CustomAction.Builder().setISFContainerDataProvider(this).build();
        getWindow().setBackgroundDrawable(new ColorDrawable(SFPaletteUtility.resolveColor$default(this, SFPaletteUtility.createSfBgColor(SFPalette.BG.PAGE_BG_COLOR, R.color.color_F5F5F5, null, this.customAction), false, 4, null)));
        this.mActivityFilterBinding = (Tabbed1FilterActivityBinding) androidx.databinding.W7Cnq5.zPJpxWz(this, R.layout.tabbed1_filter_activity);
        this.mViewModel = (SFTabbed1ViewModel) new KpPYc30(this).eszJ2B0a(SFTabbed1ViewModel.class);
        Intent intent2 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
        this.mFilterList = getFilterList(intent2);
        this.mGridUrl = getGridUrl(intent2);
        this.mInitialUrl = getInitialUrl(intent2);
        this.view = getSfView(intent2);
        this.tabName = getSfTabName(intent2);
        this.tabId = getSfTabId(intent2);
        this.tabBannerId = getSfTabBannerId(intent2);
        this.tabRequestId = getSfTabRequestId(intent2);
        changeStatusBarColor(this.isDarkMode);
        setUpDarkMode();
        setupRecyclerView();
        Tabbed1FilterActivityBinding tabbed1FilterActivityBinding = this.mActivityFilterBinding;
        if (tabbed1FilterActivityBinding != null) {
            tabbed1FilterActivityBinding.setHandler(this);
        }
        Tabbed1FilterActivityBinding tabbed1FilterActivityBinding2 = this.mActivityFilterBinding;
        if (tabbed1FilterActivityBinding2 != null) {
            tabbed1FilterActivityBinding2.setCustomAction(this.customAction);
        }
    }

    @Override // net.one97.storefront.listeners.IOnTabbed1FilterClickListener
    public void onFilterItemClick(int position, CJRFilterItem item, SFTabbed1FilterDetailFragment detailFragment, boolean isIntialLoad) {
        Intrinsics.checkNotNullParameter(detailFragment, "detailFragment");
        if (!this.firstCallAfterClearAll) {
            getSelectedFilter();
        }
        this.firstCallAfterClearAll = false;
        detailFragment.setOnFilterChildClickListener(this);
        this.mCurrentFragment = detailFragment;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        UvR31Td uvR31TdRtsRj = supportFragmentManager.rtsRj();
        int i10 = R.id.lyt_filter_detail;
        Fragment fragment = this.mCurrentFragment;
        Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type net.one97.storefront.view.fragment.SFTabbed1FilterDetailFragment");
        uvR31TdRtsRj.oyaOvpOs(i10, (SFTabbed1FilterDetailFragment) fragment).zPJpxWz();
    }

    public final void setAdapter(SFTabbed1FilterRecyclerViewAdapter sFTabbed1FilterRecyclerViewAdapter) {
        this.adapter = sFTabbed1FilterRecyclerViewAdapter;
    }

    public final void setClearAll(boolean z10) {
        this.clearAll = z10;
    }

    public final void setCustomAction(CustomAction customAction) {
        this.customAction = customAction;
    }

    public final void setDarkMode(boolean z10) {
        this.isDarkMode = z10;
    }

    public final void setFirstCallAfterClearAll(boolean z10) {
        this.firstCallAfterClearAll = z10;
    }

    public final void setMActivityFilterBinding(Tabbed1FilterActivityBinding tabbed1FilterActivityBinding) {
        this.mActivityFilterBinding = tabbed1FilterActivityBinding;
    }

    public final void setMAppliedFilter(String str) {
        this.mAppliedFilter = str;
    }

    public final void setMCurrentFragment(Fragment fragment) {
        this.mCurrentFragment = fragment;
    }

    public final void setMFilterDetailFragmentList(List<? extends SFTabbed1FilterDetailFragment> list) {
        this.mFilterDetailFragmentList = list;
    }

    public final void setMFilterList(List<? extends CJRFilterItem> list) {
        this.mFilterList = list;
    }

    public final void setMFrontendFilter(List<? extends CJRFrontEndFilter> list) {
        this.mFrontendFilter = list;
    }

    public final void setMGridResponse(CJRGrid cJRGrid) {
        this.mGridResponse = cJRGrid;
    }

    public final void setMGridUrl(String str) {
        this.mGridUrl = str;
    }

    public final void setMInitialUrl(String str) {
        this.mInitialUrl = str;
    }

    public final void setMViewModel(SFTabbed1ViewModel sFTabbed1ViewModel) {
        this.mViewModel = sFTabbed1ViewModel;
    }

    public final void setTabBannerId(String str) {
        this.tabBannerId = str;
    }

    public final void setTabId(String str) {
        this.tabId = str;
    }

    public final void setTabName(String str) {
        this.tabName = str;
    }

    public final void setTabRequestId(String str) {
        this.tabRequestId = str;
    }

    public final void setView(View view) {
        this.view = view;
    }
}

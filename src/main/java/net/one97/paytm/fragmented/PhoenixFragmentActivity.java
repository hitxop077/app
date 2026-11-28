package net.one97.paytm.fragmented;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.AAnYcst;
import com.google.android.material.tabs.TabLayout;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.R;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.fragmented.PhoenixFragmentActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.containerBuilder.RFQ3AA8;
import net.one97.paytm.phoenix.fragmented.Db8eU7XV;
import net.one97.paytm.phoenix.util.YcaGN;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;
import net.one97.storefront.utils.ItemViewHolderFactory;
import p497q7.SFMiYa;
import p593td.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u00020\u0006*\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0011\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0015¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010\"\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\"\u0010#J\u001b\u0010&\u001a\u0004\u0018\u00010%2\b\b\u0002\u0010$\u001a\u00020\fH\u0002¢\u0006\u0004\b&\u0010'R\"\u0010.\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00101\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010)\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-R\"\u0010!\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010)\u001a\u0004\b2\u0010+\"\u0004\b3\u0010-R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010:\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u001b\u0010=\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010;\u001a\u0004\b<\u0010\u0016R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006B"}, d2 = {"Lnet/one97/paytm/fragmented/PhoenixFragmentActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroidx/viewpager2/widget/ViewPager2;", "tEbMphw", "(Landroidx/viewpager2/widget/ViewPager2;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onBackPressed", "Landroid/widget/PopupMenu;", "gmzPK", "()Landroid/widget/PopupMenu;", "Ltd/XbU7b;", "vo5p9AUA", "()Ltd/XbU7b;", "", "Lnet/one97/paytm/fragmented/H5Tab;", "ytgMq", "()Ljava/util/List;", "", "url", "aid", "deeplink", "fdmP9GD", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;", "tab", "Lnet/one97/paytm/phoenix/fragmented/Db8eU7XV;", "xnFvJEz", "(I)Lnet/one97/paytm/phoenix/fragmented/Db8eU7XV;", "njNibPNp", "Ljava/lang/String;", "getAppUniqueId", "()Ljava/lang/String;", "setAppUniqueId", "(Ljava/lang/String;)V", "appUniqueId", "getLoadurl", "setLoadurl", "loadurl", "getDeeplink", "setDeeplink", "Lnet/one97/paytm/phoenix/containerBuilder/RFQ3AA8;", "zYD7SXW6", "Lnet/one97/paytm/phoenix/containerBuilder/RFQ3AA8;", "phoenixContainerFactory", "xINpNt2d", "Landroidx/viewpager2/widget/ViewPager2;", "viewPager2", "Lkotlin/Lazy;", "qLTwSRg", "popupMenu", "Landroid/widget/ImageView;", "vskcqLTQ", "Landroid/widget/ImageView;", "dropDownIV", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixFragmentActivity extends PaytmActivity {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Lazy popupMenu;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String deeplink;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String appUniqueId;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String loadurl;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public ImageView dropDownIV;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ViewPager2 viewPager2;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final RFQ3AA8 phoenixContainerFactory;

    public PhoenixFragmentActivity() {
        this.appUniqueId = Lp.RFQ3AA8.eLbhX59K() ? "843b4e700d4b44e4942ba30641214ca2" : "e803ad140837433b830599d522d91c34";
        this.loadurl = "";
        this.deeplink = "paytmmp://mini-app?aId=7688e1fef591b4e2ffbd679ab096e798a35bef82";
        this.phoenixContainerFactory = RFQ3AA8.eszJ2B0a;
        this.popupMenu = LazyKt.lazy(new Function0() { // from class: td.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoenixFragmentActivity.jac3rpKK(this.njNibPNp);
            }
        });
    }

    public static final void c7YX1WU9(PhoenixFragmentActivity phoenixFragmentActivity, TabLayout.W7Cnq5 tab, int i10) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        tab.jAM6dcNA(((H5Tab) phoenixFragmentActivity.ytgMq().get(i10)).getName());
        tab.mTWLV(phoenixFragmentActivity.getDrawable(((H5Tab) phoenixFragmentActivity.ytgMq().get(i10)).getIconId()));
    }

    public static /* synthetic */ Bundle i2VlO(PhoenixFragmentActivity phoenixFragmentActivity, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        return phoenixFragmentActivity.fdmP9GD(str, str2, str3);
    }

    public static final PopupMenu jac3rpKK(PhoenixFragmentActivity phoenixFragmentActivity) {
        return phoenixFragmentActivity.gmzPK();
    }

    public static final void nhkrxQ(PhoenixFragmentActivity phoenixFragmentActivity, View view) {
        phoenixFragmentActivity.finish();
    }

    public static /* synthetic */ Db8eU7XV sRtu3PUY(PhoenixFragmentActivity phoenixFragmentActivity, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            ViewPager2 viewPager2 = phoenixFragmentActivity.viewPager2;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager2");
                viewPager2 = null;
            }
            i10 = viewPager2.getCurrentItem();
        }
        return phoenixFragmentActivity.xnFvJEz(i10);
    }

    public static final void unpHX(PhoenixFragmentActivity phoenixFragmentActivity, View view) {
        phoenixFragmentActivity.qLTwSRg().show();
    }

    public static final boolean xINpNt2d(PhoenixFragmentActivity phoenixFragmentActivity, MenuItem menuItem) {
        Db8eU7XV db8eU7XVSRtu3PUY;
        int itemId = menuItem.getItemId();
        if (itemId == 1) {
            Db8eU7XV db8eU7XVSRtu3PUY2 = sRtu3PUY(phoenixFragmentActivity, 0, 1, null);
            if (db8eU7XVSRtu3PUY2 != null) {
                RFQ3AA8.eszJ2B0a.osx7Pl0E(db8eU7XVSRtu3PUY2);
            }
        } else if (itemId == 2) {
            Db8eU7XV db8eU7XVSRtu3PUY3 = sRtu3PUY(phoenixFragmentActivity, 0, 1, null);
            if (db8eU7XVSRtu3PUY3 != null) {
                RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
                Toast.makeText(phoenixFragmentActivity, "loadStarted= " + rfq3aa8.oZ7qYn(db8eU7XVSRtu3PUY3) + " webpageStatus = " + rfq3aa8.aXYSYCVY(db8eU7XVSRtu3PUY3), 0).show();
            }
        } else if (itemId == 3) {
            Db8eU7XV db8eU7XVSRtu3PUY4 = sRtu3PUY(phoenixFragmentActivity, 0, 1, null);
            if (db8eU7XVSRtu3PUY4 != null) {
                RFQ3AA8 rfq3aa9 = RFQ3AA8.eszJ2B0a;
                rfq3aa9.ivfTYNl(db8eU7XVSRtu3PUY4);
                Toast.makeText(phoenixFragmentActivity, "webpageStatus = " + rfq3aa9.aXYSYCVY(db8eU7XVSRtu3PUY4), 0).show();
            }
        } else if (itemId == 4 && (db8eU7XVSRtu3PUY = sRtu3PUY(phoenixFragmentActivity, 0, 1, null)) != null) {
            RFQ3AA8 rfq3aa10 = RFQ3AA8.eszJ2B0a;
            rfq3aa10.dUI84(db8eU7XVSRtu3PUY);
            Toast.makeText(phoenixFragmentActivity, "webpageStatus = " + rfq3aa10.aXYSYCVY(db8eU7XVSRtu3PUY), 0).show();
        }
        return true;
    }

    public final Bundle fdmP9GD(String url, String aid, String deeplink) {
        Bundle bundle = new Bundle();
        HashMap map = new HashMap();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = new Bundle();
        map.put(PaytmDbTables$ContactLogColumns.USER, "paytm");
        map.put("number", "123456789");
        map.put("project", "phoenix");
        if (!TextUtils.isEmpty(url)) {
            bundle.putString("url", url);
        }
        if (!TextUtils.isEmpty(deeplink)) {
            bundle.putString("deeplink", deeplink);
        }
        bundle.putString("appUniqueId", aid);
        bundle.putSerializable("initparams", map);
        bundle.putString("extra", "value2");
        bundle2.putBoolean("showProgress", true);
        bundle2.putBoolean("showLoading", false);
        bundle2.putString("defaultTitle", "Paytm");
        bundle2.putString(SFMiYa.URL_TYPE_METRO, "Delhi Metro");
        bundle2.putString("fruit", "apple");
        bundle2.putBoolean("paytmChangeWebSetting", false);
        bundle.putBundle("sParams", bundle2);
        bundle3.putString("title", "Domino's");
        bundle3.putString("subtitle", "Hungry kya?");
        bundle3.putString("deeplink", "paytmmp://mini-app?aId=" + this.appUniqueId);
        bundle3.putString(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "https://map-cma-images-production.s3-ap-south-1.amazonaws.com/en-creatives/1572354072900_1551873574914livetrain.png");
        bundle.putBundle("Phoenix SDK Params", bundle3);
        return bundle;
    }

    public final PopupMenu gmzPK() {
        ImageView imageView = this.dropDownIV;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dropDownIV");
            imageView = null;
        }
        PopupMenu popupMenu = new PopupMenu(this, imageView);
        Menu menu = popupMenu.getMenu();
        if (menu != null) {
            menu.add(0, 1, 0, "render ui");
        }
        Menu menu2 = popupMenu.getMenu();
        if (menu2 != null) {
            menu2.add(0, 2, 1, "startLoad");
        }
        Menu menu3 = popupMenu.getMenu();
        if (menu3 != null) {
            menu3.add(0, 3, 2, "reload");
        }
        Menu menu4 = popupMenu.getMenu();
        if (menu4 != null) {
            menu4.add(0, 4, 3, "scroll webpage to top");
        }
        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: td.N1vNRFSd
            @Override // android.widget.PopupMenu.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return PhoenixFragmentActivity.xINpNt2d(this.eszJ2B0a, menuItem);
            }
        });
        return popupMenu;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("CA-158302", "PhoenixFragmentActivity onActivityResult requestCode: " + requestCode + " resultCode: " + resultCode + " data: " + data);
        ycaGN.eszJ2B0a(Db8eU7XV.INSTANCE.eszJ2B0a(), "onActivityResult: received in activity");
        Db8eU7XV db8eU7XVSRtu3PUY = sRtu3PUY(this, 0, 1, null);
        if (db8eU7XVSRtu3PUY != null) {
            ycaGN.eszJ2B0a("CA-158302", "PhoenixFragmentActivity onActivityResult currentFragment.handleOnActivityResult called");
            RFQ3AA8.eszJ2B0a.zDWsfFRp(db8eU7XVSRtu3PUY, requestCode, resultCode, data);
        }
        ycaGN.eszJ2B0a("CA-158302", "PhoenixFragmentActivity onActivityResult super.onActivityResult called");
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        YcaGN.eszJ2B0a.eszJ2B0a(Db8eU7XV.INSTANCE.eszJ2B0a(), "BACK: received back press in activity");
        Db8eU7XV db8eU7XVSRtu3PUY = sRtu3PUY(this, 0, 1, null);
        if (db8eU7XVSRtu3PUY == null) {
            super.onBackPressed();
        } else {
            if (RFQ3AA8.eszJ2B0a.eLbhX59K(db8eU7XVSRtu3PUY)) {
                return;
            }
            super.onBackPressed();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws IllegalAccessException, NoSuchFieldException {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_phoenix_fragment);
        this.appUniqueId = String.valueOf(getIntent().getStringExtra("aid"));
        this.loadurl = String.valueOf(getIntent().getStringExtra("url"));
        String stringExtra = getIntent().getStringExtra("deeplink");
        if (stringExtra == null) {
            stringExtra = this.deeplink;
        }
        this.deeplink = stringExtra;
        this.viewPager2 = (ViewPager2) findViewById(R.id.viewPager2);
        ((ImageView) findViewById(R.id.demo_back)).setOnClickListener(new View.OnClickListener() { // from class: td.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PhoenixFragmentActivity.nhkrxQ(this.njNibPNp, view);
            }
        });
        ViewPager2 viewPager2 = this.viewPager2;
        ImageView imageView = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager2");
            viewPager2 = null;
        }
        viewPager2.setAdapter(vo5p9AUA());
        ViewPager2 viewPager3 = this.viewPager2;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager2");
            viewPager3 = null;
        }
        tEbMphw(viewPager3);
        ViewPager2 viewPager4 = this.viewPager2;
        if (viewPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager2");
            viewPager4 = null;
        }
        viewPager4.setOffscreenPageLimit(4);
        TabLayout tabLayout = (TabLayout) findViewById(R.id.tabLayout);
        ViewPager2 viewPager5 = this.viewPager2;
        if (viewPager5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager2");
            viewPager5 = null;
        }
        new AAnYcst(tabLayout, viewPager5, new AAnYcst.InterfaceC0860AAnYcst() { // from class: td.RFQ3AA8
            @Override // com.google.android.material.tabs.AAnYcst.InterfaceC0860AAnYcst
            public final void eszJ2B0a(TabLayout.W7Cnq5 w7Cnq5, int i10) {
                PhoenixFragmentActivity.c7YX1WU9(this.eszJ2B0a, w7Cnq5, i10);
            }
        }).eszJ2B0a();
        ImageView imageView2 = (ImageView) findViewById(R.id.control_fragment);
        this.dropDownIV = imageView2;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dropDownIV");
        } else {
            imageView = imageView2;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: td.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PhoenixFragmentActivity.unpHX(this.njNibPNp, view);
            }
        });
    }

    public final PopupMenu qLTwSRg() {
        return (PopupMenu) this.popupMenu.getValue();
    }

    public final void tEbMphw(ViewPager2 viewPager2) throws IllegalAccessException, NoSuchFieldException {
        Intrinsics.checkNotNullParameter(viewPager2, "<this>");
        Field declaredField = ViewPager2.class.getDeclaredField("i2VlO");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(viewPager2);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = (RecyclerView) obj;
        Field declaredField2 = RecyclerView.class.getDeclaredField("mTouchSlop");
        declaredField2.setAccessible(true);
        Object obj2 = declaredField2.get(recyclerView);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
        declaredField2.set(recyclerView, Integer.valueOf(((Integer) obj2).intValue() * 8));
    }

    public final XbU7b vo5p9AUA() {
        return new XbU7b(ytgMq(), this);
    }

    public final Db8eU7XV xnFvJEz(int tab) {
        Fragment fragmentIQPti = getSupportFragmentManager().iQPti("f" + tab);
        if (fragmentIQPti instanceof Db8eU7XV) {
            return (Db8eU7XV) fragmentIQPti;
        }
        return null;
    }

    public final List ytgMq() {
        ArrayList arrayList = new ArrayList();
        String str = this.appUniqueId;
        arrayList.add(new H5Tab(str, "Demo", this.deeplink, R.drawable.paytm_logo_money_transfer, i2VlO(this, this.loadurl, str, null, 4, null)));
        arrayList.add(new H5Tab("4bcd546ef380454ab9695c0f1857734b", "Movies", "paytmmp://mini-app?aId=4bcd546ef380454ab9695c0f1857734b&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2V9fQ==", R.drawable.paytm_logo_money_transfer, i2VlO(this, "https://webappsstatic.paytmdgt.io/h5demooffapp/v1/index.html#/", CJRConstants.H5_PUPLIC_KEY, null, 4, null)));
        arrayList.add(new H5Tab("66d29aa574e3c99d9a2e4340c9e41b89a5493eb6", "Listing", "https://webappsstatic.paytm.com/h5applistingoffapp/v2/index.html", R.drawable.ic_dd_travel, i2VlO(this, "https://webappsstatic.paytm.com/h5applistingoffapp/v2/index.html", "66d29aa574e3c99d9a2e4340c9e41b89a5493eb6", null, 4, null)));
        arrayList.add(new H5Tab("0cbbd7f0e1c044579553a571c29f8d70", "Listing", "paytmmp://mini-app?aId=0cbbd7f0e1c044579553a571c29f8d70&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2V9fQ==", R.drawable.ic_dd_mall, i2VlO(this, "https://webappsstatic.paytm.com/h5applistingoffapp/v2/index.html", "66d29aa574e3c99d9a2e4340c9e41b89a5493eb6", null, 4, null)));
        return arrayList;
    }
}

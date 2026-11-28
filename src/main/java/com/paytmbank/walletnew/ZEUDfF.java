package com.paytmbank.walletnew;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.walletnew.utilitycommon.GAConstants;
import com.paytmbank.walletnew.utilitycommon.UtilsConstants;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ZEUDfF extends RecyclerView.GMtmhHQ {
    public final UHllT gmzPK;
    public final o njNibPNp;
    public final x0 vo5p9AUA;
    public final String zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZEUDfF(o binding, x0 x0Var, UHllT listener) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = binding;
        this.vo5p9AUA = x0Var;
        this.gmzPK = listener;
        this.zYD7SXW6 = S42ndFj.class.getSimpleName();
    }

    public static final void c1pvtY(ZEUDfF zEUDfF, WalletInteropCtaItem walletInteropCtaItem, View view) {
        zEUDfF.sMxPLer(walletInteropCtaItem.getUrl());
    }

    public static final void n84TFkA9(ZEUDfF zEUDfF, WalletInteropCtaItem walletInteropCtaItem, View view) {
        zEUDfF.gmzPK.f(GAConstants.EVENT_ACTION_ACTIVATE_CLICKED);
        zEUDfF.sMxPLer(walletInteropCtaItem.getUrl());
    }

    public final void bsO5Vo(Object walletInteropItem, boolean z10) {
        Intrinsics.checkNotNullParameter(walletInteropItem, "walletInteropItem");
        o oVar = this.njNibPNp;
        if (walletInteropItem instanceof WalletInteropItem) {
            TextView textView = oVar.f3605e;
            WalletInteropItem walletInteropItem2 = (WalletInteropItem) walletInteropItem;
            String title = walletInteropItem2.getTitle();
            if (title == null) {
                Context context = this.itemView.getContext();
                title = context != null ? context.getString(KOcix7AQ.wallet_interop_widget_title_text) : null;
            }
            textView.setText(title);
            TextView textView2 = oVar.f3604d;
            String subTitle = walletInteropItem2.getSubTitle();
            if (subTitle == null) {
                Context context2 = this.itemView.getContext();
                subTitle = context2 != null ? context2.getString(KOcix7AQ.wallet_interop_widget_subtitle_text) : null;
            }
            textView2.setText(subTitle);
            String imageUrl = walletInteropItem2.getImageUrl();
            if (imageUrl == null || imageUrl.length() == 0) {
                ImageView imageView = oVar.f3602b;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                ImageView imageView2 = oVar.f3602b;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context3 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context3), walletInteropItem2.getImageUrl(), null, 2, null), oVar.f3602b, null, 2, null);
            }
            ArrayList<WalletInteropCtaItem> ctaItemList = walletInteropItem2.getCtaItemList();
            Integer numValueOf = ctaItemList != null ? Integer.valueOf(ctaItemList.size()) : null;
            Intrinsics.checkNotNull(numValueOf);
            if (numValueOf.intValue() > 0) {
                for (final WalletInteropCtaItem walletInteropCtaItem : ctaItemList) {
                    if (walletInteropCtaItem != null) {
                        if (StringsKt.equals(walletInteropCtaItem.getTag(), UtilsConstants.ACTIVATE_NOW_TAG, true)) {
                            this.njNibPNp.f3601a.setVisibility(0);
                            TextView textView3 = this.njNibPNp.f3601a;
                            if (textView3 != null) {
                                String name = walletInteropCtaItem.getName();
                                if (name == null) {
                                    Context context4 = this.itemView.getContext();
                                    name = context4 != null ? context4.getString(KOcix7AQ.wallet_interop_activate_now_text) : null;
                                }
                                textView3.setText(name);
                            }
                            TextView textView4 = this.njNibPNp.f3601a;
                            if (textView4 != null) {
                                textView4.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.OS88cG
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        ZEUDfF.n84TFkA9(this.njNibPNp, walletInteropCtaItem, view);
                                    }
                                });
                            }
                        } else if (StringsKt.equals(walletInteropCtaItem.getTag(), UtilsConstants.KNOW_MORE_TAG, true)) {
                            this.njNibPNp.f3603c.setVisibility(0);
                            TextView textView5 = this.njNibPNp.f3603c;
                            String name2 = walletInteropCtaItem.getName();
                            if (name2 == null) {
                                Context context5 = this.itemView.getContext();
                                name2 = context5 != null ? context5.getString(KOcix7AQ.wallet_interop_Know_more_text) : null;
                            }
                            textView5.setText(name2);
                            this.njNibPNp.f3603c.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.Hv0J7CC
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ZEUDfF.c1pvtY(this.njNibPNp, walletInteropCtaItem, view);
                                }
                            });
                        }
                    }
                }
            }
            if (z10) {
                this.njNibPNp.f3606f.setVisibility(8);
            } else {
                this.njNibPNp.f3606f.setVisibility(0);
            }
        }
    }

    public final void sMxPLer(String str) {
        this.gmzPK.e(str);
    }
}

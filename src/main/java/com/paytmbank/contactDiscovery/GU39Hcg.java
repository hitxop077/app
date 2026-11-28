package com.paytmbank.contactDiscovery;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.contactDiscovery.GU39Hcg;
import com.paytmbank.contactDiscovery.contact.communicator.ContactInterface;
import com.paytmbank.contactDiscovery.p2pwrapper.CircularImageViewWrapper;
import com.paytmbank.walletnew.utilitycommon.common.model.ContactDetail;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import p072c8.AjKBk;
import p072c8.CWlPQz9u;
import p072c8.MNBnd;
import p072c8.MTTopViewBean;
import p072c8.O0DWnU;
import p072c8.PxxW8Q1;
import p072c8.Qq2TyU2J;
import p072c8.UvR31Td;
import p497q7.VX4rr;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class GU39Hcg extends RecyclerView.GU39Hcg {
    public Boolean fdmP9GD;
    public ArrayList gmzPK;
    public final a0 njNibPNp;
    public ArrayList vo5p9AUA;
    public final Context vskcqLTQ;
    public String xINpNt2d;
    public boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ GU39Hcg dNE3s;
        public final CircularImageViewWrapper fdmP9GD;
        public final AppCompatTextView gmzPK;
        public final RelativeLayout njNibPNp;
        public final AppCompatTextView pz7TsV;
        public final AppCompatTextView vo5p9AUA;
        public final View vskcqLTQ;
        public final AppCompatTextView xINpNt2d;
        public final AppCompatTextView zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(GU39Hcg gU39Hcg, MNBnd binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.dNE3s = gU39Hcg;
            RelativeLayout rlMainRow = binding.cOkM2;
            Intrinsics.checkNotNullExpressionValue(rlMainRow, "rlMainRow");
            this.njNibPNp = rlMainRow;
            AppCompatTextView contactItemInitials = binding.gmzPK;
            Intrinsics.checkNotNullExpressionValue(contactItemInitials, "contactItemInitials");
            this.vo5p9AUA = contactItemInitials;
            AppCompatTextView layerContactName = binding.ca3iT;
            Intrinsics.checkNotNullExpressionValue(layerContactName, "layerContactName");
            this.gmzPK = layerContactName;
            AppCompatTextView layerContactNumber = binding.bBHqyf;
            Intrinsics.checkNotNullExpressionValue(layerContactNumber, "layerContactNumber");
            this.zYD7SXW6 = layerContactNumber;
            AppCompatTextView tvNewIcon = binding.qLTwSRg;
            Intrinsics.checkNotNullExpressionValue(tvNewIcon, "tvNewIcon");
            this.xINpNt2d = tvNewIcon;
            CircularImageViewWrapper p2pImgProfile = binding.xnFvJEz;
            Intrinsics.checkNotNullExpressionValue(p2pImgProfile, "p2pImgProfile");
            this.fdmP9GD = p2pImgProfile;
            View viewBottomDivider = binding.kEFka3;
            Intrinsics.checkNotNullExpressionValue(viewBottomDivider, "viewBottomDivider");
            this.vskcqLTQ = viewBottomDivider;
            AppCompatTextView tvInvite = binding.ytgMq;
            Intrinsics.checkNotNullExpressionValue(tvInvite, "tvInvite");
            this.pz7TsV = tvInvite;
        }

        public static final void bsO5Vo(GU39Hcg gU39Hcg, View view) {
            Z.q621agW(gU39Hcg.n84TFkA9(), "Invite_contact_clicked", gU39Hcg.n84TFkA9().lRish(), null, 4, null);
        }

        public static final void sMxPLer(GU39Hcg gU39Hcg, ContactDetail contactDetail, MY3jR mY3jR, View view) {
            gU39Hcg.qLLw0g(contactDetail);
            AjKBk ajKBk = AjKBk.eszJ2B0a;
            Context context = mY3jR.itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            String strAXYSYCVY = ajKBk.aXYSYCVY((Activity) context, contactDetail.getPrimaryPhoneNumber());
            if (strAXYSYCVY != null) {
                gU39Hcg.n84TFkA9().p5ixf7A(strAXYSYCVY, contactDetail.getContactName(), contactDetail);
            }
            gU39Hcg.n84TFkA9().i8UtiT(contactDetail, mY3jR.n84TFkA9(contactDetail));
            gU39Hcg.notifyDataSetChanged();
        }

        public final void c1pvtY(ContactDetail contactDetail) {
            PxxW8Q1.dUI84(this.pz7TsV, !contactDetail.getIsPaytmUser() && Intrinsics.areEqual(this.dNE3s.oyaOvpOs(), Boolean.TRUE));
            AppCompatTextView appCompatTextView = this.pz7TsV;
            final GU39Hcg gU39Hcg = this.dNE3s;
            appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: c8.ECK8f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GU39Hcg.MY3jR.bsO5Vo(gU39Hcg, view);
                }
            });
        }

        public final void eImdmIyv(final ContactDetail item) {
            Intrinsics.checkNotNullParameter(item, "item");
            PxxW8Q1.q1ORKN(this.vskcqLTQ, !O5Z56VT6.eszJ2B0a.oZ7qYn(this.dNE3s.jAM6dcNA(), getAdapterPosition()));
            String contactName = item.getContactName();
            String primaryPhoneNumber = item.getPrimaryPhoneNumber();
            if (!TextUtils.isEmpty(item.getContactNewTime()) && TextUtils.isDigitsOnly(item.getContactNewTime())) {
                String contactNewTime = item.getContactNewTime();
                Intrinsics.checkNotNull(contactNewTime, "null cannot be cast to non-null type kotlin.String");
                if (Long.parseLong(contactNewTime) - System.currentTimeMillis() > 0) {
                    this.xINpNt2d.setVisibility(0);
                } else {
                    this.xINpNt2d.setVisibility(8);
                }
            } else if (TextUtils.isEmpty(item.getContactNewAddedTimeLocal()) || !TextUtils.isDigitsOnly(item.getContactNewAddedTimeLocal())) {
                this.xINpNt2d.setVisibility(8);
                c1pvtY(item);
            } else {
                String contactNewAddedTimeLocal = item.getContactNewAddedTimeLocal();
                Intrinsics.checkNotNull(contactNewAddedTimeLocal, "null cannot be cast to non-null type kotlin.String");
                if (Long.parseLong(contactNewAddedTimeLocal) - System.currentTimeMillis() > 0) {
                    this.xINpNt2d.setVisibility(0);
                } else {
                    this.xINpNt2d.setVisibility(8);
                }
            }
            this.gmzPK.setText(contactName);
            this.dNE3s.zPJpxWz(this.gmzPK, contactName, true);
            this.dNE3s.zPJpxWz(this.zYD7SXW6, primaryPhoneNumber, false);
            this.zYD7SXW6.setText(primaryPhoneNumber != null ? this.dNE3s.rJCQt16(primaryPhoneNumber) : null);
            if (TextUtils.isEmpty(item.getImageUrl())) {
                String localImageUrl = item.getLocalImageUrl();
                if (localImageUrl == null || localImageUrl.length() == 0) {
                    PxxW8Q1.osx7Pl0E(this.fdmP9GD);
                    PxxW8Q1.oZ7qYn(this.vo5p9AUA, false, 1, null);
                    String displayProfileHex = item.getDisplayProfileHex();
                    if (displayProfileHex != null && displayProfileHex.length() != 0) {
                        this.vo5p9AUA.setBackgroundColor(Color.parseColor(item.getDisplayProfileHex()));
                    }
                    String strAXYSYCVY = new Qq2TyU2J().aXYSYCVY(contactName);
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                    String upperCase = strAXYSYCVY.toUpperCase(locale);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    this.vo5p9AUA.setText(upperCase);
                    Unit unit = Unit.INSTANCE;
                } else {
                    PxxW8Q1.oZ7qYn(this.fdmP9GD, false, 1, null);
                    PxxW8Q1.osx7Pl0E(this.vo5p9AUA);
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this.dNE3s.rtsRj()), item.getLocalImageUrl(), null, 2, null);
                    int i10 = O0DWnU.pb_scan_pay_default_profile;
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)), this.fdmP9GD, null, 2, null);
                }
            } else {
                PxxW8Q1.oZ7qYn(this.fdmP9GD, false, 1, null);
                PxxW8Q1.osx7Pl0E(this.vo5p9AUA);
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i2 = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this.dNE3s.rtsRj()), item.getImageUrl(), null, 2, null);
                int i11 = O0DWnU.pb_scan_pay_default_profile;
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i2.aB0u11(Integer.valueOf(i11)).zPJpxWz(Integer.valueOf(i11)), this.fdmP9GD, null, 2, null);
            }
            RelativeLayout relativeLayout = this.njNibPNp;
            final GU39Hcg gU39Hcg = this.dNE3s;
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: c8.Kuh1mAB7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GU39Hcg.MY3jR.sMxPLer(gU39Hcg, item, this, view);
                }
            });
        }

        public final String n84TFkA9(ContactDetail contactDetail) {
            return (contactDetail.getIsPaytmUser() || !Intrinsics.areEqual(this.dNE3s.oyaOvpOs(), Boolean.TRUE)) ? "Old_contact_on_Paytm" : "Not_on_paytm";
        }
    }

    public GU39Hcg(Context context, a0 viewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.njNibPNp = viewModel;
        this.vo5p9AUA = new ArrayList();
        this.gmzPK = new ArrayList();
        this.xINpNt2d = "";
        ContactInterface contactInterfaceAXYSYCVY = PxxW8Q1.aXYSYCVY();
        this.fdmP9GD = contactInterfaceAXYSYCVY != null ? Boolean.valueOf(contactInterfaceAXYSYCVY.getBooleanFromGTM("pbShowContactPageInviteTag_v2", false)) : null;
        this.vskcqLTQ = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.vo5p9AUA.size();
    }

    public final ArrayList jAM6dcNA() {
        return this.vo5p9AUA;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ef  */
    public final boolean mTWLV(String q10) {
        int i10;
        Iterator it2;
        boolean z10;
        int i11;
        String primaryPhoneNumber;
        String contactNickName;
        String contactName;
        Intrinsics.checkNotNullParameter(q10, "q");
        this.xINpNt2d = q10;
        this.zYD7SXW6 = !TextUtils.isEmpty(q10);
        String str = this.xINpNt2d;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        this.xINpNt2d = lowerCase;
        ArrayList arrayList = new ArrayList();
        if (this.xINpNt2d.length() > 0) {
            String str2 = this.xINpNt2d;
            Locale locale2 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
            String lowerCase2 = str2.toLowerCase(locale2);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            int i12 = 0;
            String[] strArr = (String[]) StringsKt.split$default((CharSequence) lowerCase2, new String[]{" "}, false, 0, 6, (Object) null).toArray(new String[0]);
            Iterator it3 = this.gmzPK.iterator();
            Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
            int size = -99;
            while (it3.hasNext()) {
                Object next = it3.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                IJRDataModel iJRDataModel = (IJRDataModel) next;
                if (iJRDataModel instanceof ContactDetail) {
                    int length = strArr.length;
                    int i13 = i12;
                    int i14 = i13;
                    while (i13 < length) {
                        String str3 = strArr[i13];
                        ContactDetail contactDetail = (ContactDetail) iJRDataModel;
                        if (contactDetail.getContactType() == O5Z56VT6.AAnYcst.PHONEBOOK.b()) {
                            if (TextUtils.isEmpty(contactDetail.getContactName()) || (contactName = contactDetail.getContactName()) == null) {
                                it2 = it3;
                                if (!TextUtils.isEmpty(contactDetail.getContactNickName()) || (contactNickName = contactDetail.getContactNickName()) == null) {
                                    z10 = true;
                                    i11 = 2;
                                } else {
                                    Locale locale3 = Locale.getDefault();
                                    Intrinsics.checkNotNullExpressionValue(locale3, "getDefault(...)");
                                    String lowerCase3 = contactNickName.toLowerCase(locale3);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                                    if (lowerCase3 != null) {
                                        i11 = 2;
                                        z10 = true;
                                        if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str3, false, 2, (Object) null)) {
                                        }
                                        i14++;
                                    } else {
                                        z10 = true;
                                        i11 = 2;
                                    }
                                }
                                primaryPhoneNumber = contactDetail.getPrimaryPhoneNumber();
                                i10 = 0;
                                if (primaryPhoneNumber != null && StringsKt.contains$default((CharSequence) primaryPhoneNumber, (CharSequence) str3, false, i11, (Object) null) == z10) {
                                    i14++;
                                }
                            } else {
                                Locale locale4 = Locale.getDefault();
                                Intrinsics.checkNotNullExpressionValue(locale4, "getDefault(...)");
                                String lowerCase4 = contactName.toLowerCase(locale4);
                                Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                                if (lowerCase4 != null) {
                                    it2 = it3;
                                    if (StringsKt.contains$default((CharSequence) lowerCase4, (CharSequence) str3, false, 2, (Object) null)) {
                                    }
                                } else {
                                    it2 = it3;
                                }
                                if (TextUtils.isEmpty(contactDetail.getContactNickName())) {
                                    z10 = true;
                                    i11 = 2;
                                } else {
                                    z10 = true;
                                    i11 = 2;
                                }
                                primaryPhoneNumber = contactDetail.getPrimaryPhoneNumber();
                                i10 = 0;
                                if (primaryPhoneNumber != null) {
                                    i14++;
                                }
                            }
                            i10 = 0;
                            i14++;
                        } else {
                            i10 = i12;
                            it2 = it3;
                        }
                        if (i14 == strArr.length) {
                            if (size == -99) {
                                size = arrayList.size();
                            }
                            arrayList.add(iJRDataModel);
                        }
                        i13++;
                        i12 = i10;
                        it3 = it2;
                    }
                } else {
                    int i15 = i12;
                    Iterator it4 = it3;
                    if (iJRDataModel instanceof MTTopViewBean) {
                        arrayList.add(iJRDataModel);
                    }
                    i12 = i15;
                    it3 = it4;
                }
            }
        } else {
            this.vo5p9AUA.clear();
            this.vo5p9AUA.addAll(this.gmzPK);
        }
        uTIfLNK0(arrayList, this.xINpNt2d);
        return true;
    }

    public final a0 n84TFkA9() {
        return this.njNibPNp;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof MY3jR) && (this.vo5p9AUA.get(i10) instanceof ContactDetail)) {
            Object obj = this.vo5p9AUA.get(i10);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.paytmbank.walletnew.utilitycommon.common.model.ContactDetail");
            ((MY3jR) holder).eImdmIyv((ContactDetail) obj);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        MNBnd mNBndAXYSYCVY = MNBnd.aXYSYCVY(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(mNBndAXYSYCVY, "inflate(...)");
        return new MY3jR(this, mNBndAXYSYCVY);
    }

    public final Boolean oyaOvpOs() {
        return this.fdmP9GD;
    }

    public final void q1ORKN(ArrayList list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.gmzPK.clear();
        this.vo5p9AUA.clear();
        this.gmzPK.addAll(list);
        this.vo5p9AUA.addAll(list);
        notifyDataSetChanged();
    }

    public final void qLLw0g(ContactDetail contactDetail) {
        Iterator it2 = this.vo5p9AUA.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            IJRDataModel iJRDataModel = (IJRDataModel) next;
            if (iJRDataModel instanceof ContactDetail) {
                if (contactDetail == null) {
                    ((ContactDetail) iJRDataModel).setSelected(false);
                } else {
                    ContactDetail contactDetail2 = (ContactDetail) iJRDataModel;
                    contactDetail2.setSelected(StringsKt.equals$default(contactDetail2.getUId(), contactDetail.getUId(), false, 2, null));
                }
            }
        }
        notifyDataSetChanged();
    }

    public final String rJCQt16(String phoneNumber) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        if (StringsKt.startsWith$default(phoneNumber, "+91", false, 2, (Object) null)) {
            return phoneNumber;
        }
        if (!StringsKt.startsWith$default(phoneNumber, "91", false, 2, (Object) null)) {
            return "+91 " + phoneNumber;
        }
        String strSubstring = phoneNumber.substring(2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return "+91 " + strSubstring;
    }

    public final ArrayList rjljd6i() {
        return this.gmzPK;
    }

    public final Context rtsRj() {
        return this.vskcqLTQ;
    }

    public final void uTIfLNK0(ArrayList arrayList, String str) {
        int size = arrayList.size();
        if (!arrayList.isEmpty() && (arrayList.get(0) instanceof MTTopViewBean)) {
            size--;
        }
        if (size > 0) {
            this.vo5p9AUA.clear();
            this.vo5p9AUA.addAll(arrayList);
            a0.ueK9oLv(this.njNibPNp, "", 0, 2, null);
            if (AjKBk.eszJ2B0a.ivfTYNl(str)) {
                this.njNibPNp.zY0gbzI(true);
            } else {
                this.njNibPNp.zY0gbzI(false);
            }
        } else if (TextUtils.isEmpty(str)) {
            this.vo5p9AUA.clear();
            this.vo5p9AUA.addAll(this.gmzPK);
            a0.ueK9oLv(this.njNibPNp, "", 0, 2, null);
            this.njNibPNp.zY0gbzI(false);
        } else {
            if (VX4rr.eLbhX59K(this.vskcqLTQ)) {
                a0 a0Var = this.njNibPNp;
                String string = this.vskcqLTQ.getString(CWlPQz9u.bank_contact_search_no_string_found, str);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                a0Var.vZ7b2(string, UvR31Td.color_00b8f5);
            }
            this.vo5p9AUA.clear();
            this.vo5p9AUA.addAll(arrayList);
            this.njNibPNp.zY0gbzI(false);
        }
        notifyDataSetChanged();
    }

    public final void zPJpxWz(TextView view, String str, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!this.zYD7SXW6 || TextUtils.isEmpty(this.xINpNt2d) || TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(str)) {
                view.setText(str);
                return;
            }
            if (z10) {
                str = str != null ? AjKBk.eszJ2B0a.rjljd6i(str) : null;
            }
            view.setText(str);
            return;
        }
        if (z10) {
            str = str != null ? AjKBk.eszJ2B0a.rjljd6i(str) : null;
        }
        String str2 = this.xINpNt2d;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str2.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String[] strArr = (String[]) StringsKt.split$default((CharSequence) lowerCase, new String[]{" "}, false, 0, 6, (Object) null).toArray(new String[0]);
        SpannableString spannableString = new SpannableString(str);
        for (String str3 : strArr) {
            Integer numValueOf = str != null ? Integer.valueOf(StringsKt.indexOf((CharSequence) str, str3, 0, true)) : null;
            if (!this.zYD7SXW6 || TextUtils.isEmpty(str3) || numValueOf == null || numValueOf.intValue() == -1 || TextUtils.isEmpty(str)) {
                view.setText(spannableString);
            } else {
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#00aced")), numValueOf.intValue(), numValueOf.intValue() + str3.length(), 33);
                view.setText(spannableString);
            }
        }
    }
}

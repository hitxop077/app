package com.paytmbank.walletnew;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.walletnew.utilitycommon.CircularProgressBar;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class HTDmd extends RecyclerView.GU39Hcg implements Filterable {
    public MY3jR dNE3s;
    public LNd998w fdmP9GD;
    public Context gmzPK;
    public int i2VlO;
    public final int njNibPNp;
    public ArrayList pz7TsV;
    public final int vo5p9AUA;
    public String vskcqLTQ;
    public ArrayList xINpNt2d;
    public ArrayList zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends RecyclerView.GMtmhHQ {
        public View njNibPNp;
        public TextView vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.njNibPNp = view;
            View viewFindViewById = view.findViewById(IN53Wicu.tv_header_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.vo5p9AUA = (TextView) viewFindViewById;
        }

        public final void n84TFkA9(Ctz0A contactInfo) {
            Intrinsics.checkNotNullParameter(contactInfo, "contactInfo");
            this.vo5p9AUA.setText(contactInfo.a());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        void a(boolean z10);

        void hideProgressBar();

        void qIyFhFZs(Ctz0A ctz0A, int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends Filter {
        public MY3jR() {
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0047  */
        /* JADX WARN: Code duplicated, block: B:12:0x0057  */
        /* JADX WARN: Code duplicated, block: B:14:0x0075  */
        /* JADX WARN: Code duplicated, block: B:19:0x007c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:20:0x007c A[SYNTHETIC] */
        public final ArrayList eszJ2B0a(String str) {
            String lowerCase;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayListOyaOvpOs = HTDmd.this.oyaOvpOs();
            if (arrayListOyaOvpOs != null) {
                int size = arrayListOyaOvpOs.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (!TextUtils.isEmpty(((Ctz0A) arrayListOyaOvpOs.get(i10)).a())) {
                        String strA = ((Ctz0A) arrayListOyaOvpOs.get(i10)).a();
                        Intrinsics.checkNotNullExpressionValue(strA, "getName(...)");
                        String lowerCase2 = strA.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        if (StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) str, false, 2, (Object) null)) {
                            arrayList.add(arrayListOyaOvpOs.get(i10));
                        } else if (!TextUtils.isEmpty(((Ctz0A) arrayListOyaOvpOs.get(i10)).b())) {
                            String strB = ((Ctz0A) arrayListOyaOvpOs.get(i10)).b();
                            Intrinsics.checkNotNullExpressionValue(strB, "getPhnNo(...)");
                            lowerCase = strB.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) str, false, 2, (Object) null)) {
                                arrayList.add(arrayListOyaOvpOs.get(i10));
                            }
                        }
                    } else if (!TextUtils.isEmpty(((Ctz0A) arrayListOyaOvpOs.get(i10)).b())) {
                        String strB2 = ((Ctz0A) arrayListOyaOvpOs.get(i10)).b();
                        Intrinsics.checkNotNullExpressionValue(strB2, "getPhnNo(...)");
                        lowerCase = strB2.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) str, false, 2, (Object) null)) {
                            arrayList.add(arrayListOyaOvpOs.get(i10));
                        }
                    }
                }
            }
            return arrayList;
        }

        @Override // android.widget.Filter
        public Filter.FilterResults performFiltering(CharSequence charSequence) {
            Integer numValueOf;
            String lowerCase = String.valueOf(charSequence).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            HTDmd.this.zPJpxWz(lowerCase);
            Filter.FilterResults filterResults = new Filter.FilterResults();
            if (lowerCase == null || lowerCase.length() <= 0) {
                ArrayList arrayListRJCQt16 = HTDmd.this.rJCQt16();
                numValueOf = arrayListRJCQt16 != null ? Integer.valueOf(arrayListRJCQt16.size()) : null;
                Intrinsics.checkNotNull(numValueOf);
                filterResults.count = numValueOf.intValue();
                filterResults.values = HTDmd.this.rJCQt16();
                return filterResults;
            }
            ArrayList arrayListEszJ2B0a = eszJ2B0a(HTDmd.this.bsO5Vo());
            if (arrayListEszJ2B0a != null) {
                filterResults.count = arrayListEszJ2B0a.size();
                filterResults.values = arrayListEszJ2B0a;
                return filterResults;
            }
            ArrayList arrayListRJCQt17 = HTDmd.this.rJCQt16();
            numValueOf = arrayListRJCQt17 != null ? Integer.valueOf(arrayListRJCQt17.size()) : null;
            Intrinsics.checkNotNull(numValueOf);
            filterResults.count = numValueOf.intValue();
            filterResults.values = HTDmd.this.rJCQt16();
            return filterResults;
        }

        @Override // android.widget.Filter
        public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
            HTDmd hTDmd = HTDmd.this;
            Object obj = filterResults != null ? filterResults.values : null;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.util.ArrayList<com.paytmbank.walletnew.gv.ContactItemModel>");
            hTDmd.mTWLV((ArrayList) obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements View.OnClickListener {
        public final /* synthetic */ Ref.ObjectRef vo5p9AUA;

        public N1vNRFSd(Ref.ObjectRef objectRef) {
            this.vo5p9AUA = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (HTDmd.this.rJCQt16() != null) {
                HTDmd hTDmd = HTDmd.this;
                Ref.ObjectRef objectRef = this.vo5p9AUA;
                LNd998w lNd998wRjljd6i = hTDmd.rjljd6i();
                if (lNd998wRjljd6i != null) {
                    ArrayList arrayListRJCQt16 = hTDmd.rJCQt16();
                    Ctz0A ctz0A = arrayListRJCQt16 != null ? (Ctz0A) arrayListRJCQt16.get(((RFQ3AA8) objectRef.element).getAdapterPosition()) : null;
                    Intrinsics.checkNotNull(ctz0A);
                    lNd998wRjljd6i.qIyFhFZs(ctz0A, ((RFQ3AA8) objectRef.element).getAdapterPosition());
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ HTDmd dNE3s;
        public ConstraintLayout fdmP9GD;
        public ImageView gmzPK;
        public View njNibPNp;
        public CircularProgressBar pz7TsV;
        public TextView vo5p9AUA;
        public View vskcqLTQ;
        public TextView xINpNt2d;
        public TextView zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(HTDmd hTDmd, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.dNE3s = hTDmd;
            this.njNibPNp = view;
            View viewFindViewById = view.findViewById(IN53Wicu.tv_initials);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.vo5p9AUA = (TextView) viewFindViewById;
            View viewFindViewById2 = this.njNibPNp.findViewById(IN53Wicu.iv_profile_pic);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.gmzPK = (ImageView) viewFindViewById2;
            View viewFindViewById3 = this.njNibPNp.findViewById(IN53Wicu.tv_contact_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.zYD7SXW6 = (TextView) viewFindViewById3;
            View viewFindViewById4 = this.njNibPNp.findViewById(IN53Wicu.tv_contact_number);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.xINpNt2d = (TextView) viewFindViewById4;
            View viewFindViewById5 = this.njNibPNp.findViewById(IN53Wicu.cl_parent);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.fdmP9GD = (ConstraintLayout) viewFindViewById5;
            View viewFindViewById6 = this.njNibPNp.findViewById(IN53Wicu.divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.vskcqLTQ = viewFindViewById6;
            View viewFindViewById7 = this.njNibPNp.findViewById(IN53Wicu.progress_bar);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.pz7TsV = (CircularProgressBar) viewFindViewById7;
        }

        public final void bsO5Vo(String data, TextView view) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(view, "view");
            if (TextUtils.isEmpty(this.dNE3s.bsO5Vo()) || TextUtils.isEmpty(data)) {
                if (TextUtils.isEmpty(data)) {
                    return;
                }
                view.setText(data);
                return;
            }
            try {
                Locale locale = Locale.ROOT;
                String lowerCase = data.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String lowerCase2 = this.dNE3s.bsO5Vo().toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) lowerCase, lowerCase2, 0, false, 6, (Object) null);
                int length = this.dNE3s.bsO5Vo().length() + iIndexOf$default;
                SpannableString spannableString = new SpannableString(data);
                Context contextRtsRj = this.dNE3s.rtsRj();
                Intrinsics.checkNotNull(contextRtsRj);
                spannableString.setSpan(new ForegroundColorSpan(fc6oya3h.RFQ3AA8.eLbhX59K(contextRtsRj, GOEop.black)), iIndexOf$default, length, 33);
                spannableString.setSpan(new StyleSpan(1), iIndexOf$default, length, 33);
                view.setText(spannableString);
            } catch (Exception unused) {
                if (TextUtils.isEmpty(data)) {
                    return;
                }
                view.setText(data);
            }
        }

        public final void n84TFkA9(Ctz0A contactItemModel, int i10) {
            Intrinsics.checkNotNullParameter(contactItemModel, "contactItemModel");
            String strC = contactItemModel.c();
            String strA = contactItemModel.a();
            String strB = contactItemModel.b();
            Intrinsics.checkNotNullExpressionValue(strB, "getPhnNo(...)");
            bsO5Vo(strB, this.xINpNt2d);
            if (!TextUtils.isEmpty(strA)) {
                Intrinsics.checkNotNull(strA);
                bsO5Vo(strA, this.zYD7SXW6);
                this.vo5p9AUA.setText(GBjpyZh.ivfTYNl(strA));
                Object obj = this.dNE3s.q1ORKN().get(getAdapterPosition() % 10);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                int iIntValue = ((Number) obj).intValue();
                Drawable background = this.vo5p9AUA.getBackground();
                GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
                if (gradientDrawable != null) {
                    gradientDrawable.setColor(iIntValue);
                }
                this.vo5p9AUA.setBackground(gradientDrawable);
            }
            if (TextUtils.isEmpty(strC)) {
                this.gmzPK.setVisibility(8);
                this.vo5p9AUA.setVisibility(0);
            } else {
                this.gmzPK.setVisibility(0);
                this.vo5p9AUA.setVisibility(8);
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), strC, null, 2, null);
                int i11 = VxC6IxVA.wallet_profile_logout;
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i.aB0u11(Integer.valueOf(i11)).zPJpxWz(Integer.valueOf(i11)), this.gmzPK, null, 2, null);
            }
            if (this.dNE3s.n84TFkA9() == i10) {
                this.pz7TsV.setVisibility(0);
            } else {
                this.pz7TsV.setVisibility(4);
            }
            LNd998w lNd998wRjljd6i = this.dNE3s.rjljd6i();
            if (lNd998wRjljd6i != null) {
                lNd998wRjljd6i.hideProgressBar();
            }
            LNd998w lNd998wRjljd6i2 = this.dNE3s.rjljd6i();
            if (lNd998wRjljd6i2 != null) {
                lNd998wRjljd6i2.a(false);
            }
            ArrayList arrayListRJCQt16 = this.dNE3s.rJCQt16();
            Integer numValueOf = arrayListRJCQt16 != null ? Integer.valueOf(arrayListRJCQt16.size()) : null;
            Intrinsics.checkNotNull(numValueOf);
            if (i10 == numValueOf.intValue() - 1) {
                this.vskcqLTQ.setVisibility(4);
            } else {
                this.vskcqLTQ.setVisibility(0);
            }
        }
    }

    public HTDmd(ArrayList contactList, Context context, LNd998w lNd998w) {
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        this.vo5p9AUA = 1;
        this.vskcqLTQ = "";
        this.dNE3s = new MY3jR();
        this.i2VlO = -1;
        this.gmzPK = context;
        this.zYD7SXW6 = contactList;
        this.fdmP9GD = lNd998w;
        sMxPLer();
    }

    public final String bsO5Vo() {
        return this.vskcqLTQ;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        return this.dNE3s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        ArrayList arrayList = this.zYD7SXW6;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        ArrayList arrayList2 = this.zYD7SXW6;
        Integer numValueOf = arrayList2 != null ? Integer.valueOf(arrayList2.size()) : null;
        Intrinsics.checkNotNull(numValueOf);
        return numValueOf.intValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        Ctz0A ctz0A;
        ArrayList arrayList = this.zYD7SXW6;
        Boolean boolValueOf = (arrayList == null || (ctz0A = (Ctz0A) arrayList.get(i10)) == null) ? null : Boolean.valueOf(ctz0A.d());
        Intrinsics.checkNotNull(boolValueOf);
        return boolValueOf.booleanValue() ? this.njNibPNp : this.vo5p9AUA;
    }

    public final void jAM6dcNA(ArrayList originalList) {
        Intrinsics.checkNotNullParameter(originalList, "originalList");
        this.xINpNt2d = originalList;
    }

    public final void mTWLV(ArrayList newList) {
        LNd998w lNd998w;
        Intrinsics.checkNotNullParameter(newList, "newList");
        if (newList.size() == 0 && (lNd998w = this.fdmP9GD) != null) {
            lNd998w.a(true);
        }
        if (newList.size() != 0) {
            this.zYD7SXW6 = newList;
            notifyDataSetChanged();
            return;
        }
        ArrayList arrayList = this.zYD7SXW6;
        if (arrayList == null || arrayList.size() == 0) {
            this.zYD7SXW6 = newList;
            notifyItemRangeInserted(0, newList.size());
        } else {
            this.zYD7SXW6 = newList;
            notifyDataSetChanged();
        }
    }

    public final int n84TFkA9() {
        return this.i2VlO;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        ArrayList arrayList;
        Ctz0A ctz0A;
        Ctz0A ctz0A2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof AAnYcst) {
            ArrayList arrayList2 = this.zYD7SXW6;
            if (arrayList2 == null || (ctz0A2 = (Ctz0A) arrayList2.get(i10)) == null) {
                return;
            }
            ((AAnYcst) holder).n84TFkA9(ctz0A2);
            return;
        }
        if (!(holder instanceof RFQ3AA8) || (arrayList = this.zYD7SXW6) == null || (ctz0A = (Ctz0A) arrayList.get(i10)) == null) {
            return;
        }
        ((RFQ3AA8) holder).n84TFkA9(ctz0A, i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.paytmbank.walletnew.HTDmd$RFQ3AA8] */
    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 == this.njNibPNp) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(UpCEL.contact_list_header, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new AAnYcst(viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(UpCEL.contact_list_item, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new RFQ3AA8(this, viewInflate2);
        viewInflate2.setOnClickListener(new N1vNRFSd(objectRef));
        return (RecyclerView.GMtmhHQ) objectRef.element;
    }

    public final ArrayList oyaOvpOs() {
        return this.xINpNt2d;
    }

    public final ArrayList q1ORKN() {
        ArrayList arrayList = this.pz7TsV;
        if (arrayList != null) {
            return arrayList;
        }
        Intrinsics.throwUninitializedPropertyAccessException("colorList");
        return null;
    }

    public final void qLLw0g(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.pz7TsV = arrayList;
    }

    public final ArrayList rJCQt16() {
        return this.zYD7SXW6;
    }

    public final LNd998w rjljd6i() {
        return this.fdmP9GD;
    }

    public final Context rtsRj() {
        return this.gmzPK;
    }

    public final void sMxPLer() {
        qLLw0g(new ArrayList());
        q1ORKN().add(Integer.valueOf(Color.parseColor("#2cce86")));
        q1ORKN().add(Integer.valueOf(Color.parseColor("#6c7cff")));
        q1ORKN().add(Integer.valueOf(Color.parseColor("#ffa400")));
        q1ORKN().add(Integer.valueOf(Color.parseColor("#b069ec")));
        q1ORKN().add(Integer.valueOf(Color.parseColor("#40cdd8")));
        q1ORKN().add(Integer.valueOf(Color.parseColor("#fd5c7f")));
        q1ORKN().add(Integer.valueOf(Color.parseColor("#f2c110")));
        q1ORKN().add(Integer.valueOf(Color.parseColor("#f36bb4")));
        q1ORKN().add(Integer.valueOf(Color.parseColor("#3ab6f4")));
        q1ORKN().add(Integer.valueOf(Color.parseColor("#a6b7be")));
    }

    public final void uTIfLNK0(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.vskcqLTQ = text;
    }

    public final void zPJpxWz(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vskcqLTQ = str;
    }
}

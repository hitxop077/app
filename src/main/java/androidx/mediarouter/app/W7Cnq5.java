package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.VI3TfJlk;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import o27dfwyf.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class W7Cnq5 extends VI3TfJlk {
    public final Handler bBHqyf;
    public long ca3iT;
    public boolean dNE3s;
    public ImageButton fdmP9GD;
    public Context gmzPK;
    public androidx.mediarouter.media.W7Cnq5.HicDZW i2VlO;
    public final androidx.mediarouter.media.W7Cnq5 njNibPNp;
    public RecyclerView pz7TsV;
    public final RFQ3AA8 vo5p9AUA;
    public LNd998w vskcqLTQ;
    public List xINpNt2d;
    public androidx.mediarouter.media.XbU7b zYD7SXW6;
    public long zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            W7Cnq5.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w extends RecyclerView.GU39Hcg {
        public final Drawable fdmP9GD;
        public final Drawable gmzPK;
        public final ArrayList njNibPNp = new ArrayList();
        public final LayoutInflater vo5p9AUA;
        public final Drawable xINpNt2d;
        public final Drawable zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst {
            public final int aXYSYCVY;
            public final Object eszJ2B0a;

            public AAnYcst(Object obj) {
                this.eszJ2B0a = obj;
                if (obj instanceof String) {
                    this.aXYSYCVY = 1;
                } else if (obj instanceof androidx.mediarouter.media.W7Cnq5.HicDZW) {
                    this.aXYSYCVY = 2;
                } else {
                    this.aXYSYCVY = 0;
                }
            }

            public int aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public Object eszJ2B0a() {
                return this.eszJ2B0a;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends RecyclerView.GMtmhHQ {
            public TextView njNibPNp;

            public MY3jR(View view) {
                super(view);
                this.njNibPNp = (TextView) view.findViewById(o27dfwyf.XbU7b.mr_picker_header_name);
            }

            public void n84TFkA9(AAnYcst aAnYcst) {
                this.njNibPNp.setText(aAnYcst.eszJ2B0a().toString());
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class RFQ3AA8 extends RecyclerView.GMtmhHQ {
            public final ProgressBar gmzPK;
            public final View njNibPNp;
            public final ImageView vo5p9AUA;
            public final TextView zYD7SXW6;

            /* JADX INFO: compiled from: Obfuscated */
            public class MY3jR implements View.OnClickListener {
                public final /* synthetic */ androidx.mediarouter.media.W7Cnq5.HicDZW njNibPNp;

                public MY3jR(androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
                    this.njNibPNp = hicDZW;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    W7Cnq5 w7Cnq5 = W7Cnq5.this;
                    androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW = this.njNibPNp;
                    w7Cnq5.i2VlO = hicDZW;
                    hicDZW.ceTXybVl();
                    RFQ3AA8.this.vo5p9AUA.setVisibility(4);
                    RFQ3AA8.this.gmzPK.setVisibility(0);
                }
            }

            public RFQ3AA8(View view) {
                super(view);
                this.njNibPNp = view;
                this.vo5p9AUA = (ImageView) view.findViewById(o27dfwyf.XbU7b.mr_picker_route_icon);
                ProgressBar progressBar = (ProgressBar) view.findViewById(o27dfwyf.XbU7b.mr_picker_route_progress_bar);
                this.gmzPK = progressBar;
                this.zYD7SXW6 = (TextView) view.findViewById(o27dfwyf.XbU7b.mr_picker_route_name);
                HicDZW.oyaOvpOs(W7Cnq5.this.gmzPK, progressBar);
            }

            public void n84TFkA9(AAnYcst aAnYcst) {
                androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW = (androidx.mediarouter.media.W7Cnq5.HicDZW) aAnYcst.eszJ2B0a();
                this.njNibPNp.setVisibility(0);
                this.gmzPK.setVisibility(4);
                this.njNibPNp.setOnClickListener(new MY3jR(hicDZW));
                this.zYD7SXW6.setText(hicDZW.uTIfLNK0());
                this.vo5p9AUA.setImageDrawable(LNd998w.this.zPJpxWz(hicDZW));
            }
        }

        public LNd998w() {
            this.vo5p9AUA = LayoutInflater.from(W7Cnq5.this.gmzPK);
            this.gmzPK = HicDZW.dUI84(W7Cnq5.this.gmzPK);
            this.zYD7SXW6 = HicDZW.rJCQt16(W7Cnq5.this.gmzPK);
            this.xINpNt2d = HicDZW.uTIfLNK0(W7Cnq5.this.gmzPK);
            this.fdmP9GD = HicDZW.uYRSwDm(W7Cnq5.this.gmzPK);
            q1ORKN();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            return this.njNibPNp.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemViewType(int i10) {
            return ((AAnYcst) this.njNibPNp.get(i10)).aXYSYCVY();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
            int itemViewType = getItemViewType(i10);
            AAnYcst aAnYcstQLLw0g = qLLw0g(i10);
            if (itemViewType == 1) {
                ((MY3jR) gMtmhHQ).n84TFkA9(aAnYcstQLLw0g);
            } else {
                if (itemViewType != 2) {
                    return;
                }
                ((RFQ3AA8) gMtmhHQ).n84TFkA9(aAnYcstQLLw0g);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup viewGroup, int i10) {
            if (i10 == 1) {
                return new MY3jR(this.vo5p9AUA.inflate(o27dfwyf.HicDZW.mr_picker_header_item, viewGroup, false));
            }
            if (i10 != 2) {
                return null;
            }
            return new RFQ3AA8(this.vo5p9AUA.inflate(o27dfwyf.HicDZW.mr_picker_route_item, viewGroup, false));
        }

        public void q1ORKN() {
            this.njNibPNp.clear();
            this.njNibPNp.add(new AAnYcst(W7Cnq5.this.gmzPK.getString(JQAVH.mr_chooser_title)));
            Iterator it2 = W7Cnq5.this.xINpNt2d.iterator();
            while (it2.hasNext()) {
                this.njNibPNp.add(new AAnYcst((androidx.mediarouter.media.W7Cnq5.HicDZW) it2.next()));
            }
            notifyDataSetChanged();
        }

        public AAnYcst qLLw0g(int i10) {
            return (AAnYcst) this.njNibPNp.get(i10);
        }

        public final Drawable rjljd6i(androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            int iOsx7Pl0E = hicDZW.osx7Pl0E();
            if (iOsx7Pl0E == 1) {
                return this.zYD7SXW6;
            }
            if (iOsx7Pl0E != 2) {
                return hicDZW.eImdmIyv() ? this.fdmP9GD : this.gmzPK;
            }
            return this.xINpNt2d;
        }

        public Drawable zPJpxWz(androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            Uri uriZPJpxWz = hicDZW.zPJpxWz();
            if (uriZPJpxWz != null) {
                try {
                    Drawable drawableCreateFromStream = Drawable.createFromStream(W7Cnq5.this.gmzPK.getContentResolver().openInputStream(uriZPJpxWz), null);
                    if (drawableCreateFromStream != null) {
                        return drawableCreateFromStream;
                    }
                } catch (IOException unused) {
                    uriZPJpxWz.toString();
                }
            }
            return rjljd6i(hicDZW);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Handler {
        public MY3jR() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            W7Cnq5.this.zPJpxWz((List) message.obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Comparator {
        public static final N1vNRFSd njNibPNp = new N1vNRFSd();

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compare(androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW2) {
            return hicDZW.uTIfLNK0().compareToIgnoreCase(hicDZW2.uTIfLNK0());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends androidx.mediarouter.media.W7Cnq5.AAnYcst {
        public RFQ3AA8() {
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void dUI84(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            W7Cnq5.this.dUI84();
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void ivfTYNl(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            W7Cnq5.this.dUI84();
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void oZ7qYn(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            W7Cnq5.this.dismiss();
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void zDWsfFRp(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            W7Cnq5.this.dUI84();
        }
    }

    public W7Cnq5(Context context) {
        this(context, 0);
    }

    public void dUI84() {
        if (this.i2VlO == null && this.dNE3s) {
            ArrayList arrayList = new ArrayList(this.njNibPNp.qLLw0g());
            osx7Pl0E(arrayList);
            Collections.sort(arrayList, N1vNRFSd.njNibPNp);
            if (SystemClock.uptimeMillis() - this.ca3iT >= this.zigsCJW) {
                zPJpxWz(arrayList);
                return;
            }
            this.bBHqyf.removeMessages(1);
            Handler handler = this.bBHqyf;
            handler.sendMessageAtTime(handler.obtainMessage(1, arrayList), this.ca3iT + this.zigsCJW);
        }
    }

    public boolean ivfTYNl(androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
        return !hicDZW.sMxPLer() && hicDZW.c1pvtY() && hicDZW.gA0EO(this.zYD7SXW6);
    }

    public void oZ7qYn(androidx.mediarouter.media.XbU7b xbU7b) {
        if (xbU7b == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (this.zYD7SXW6.equals(xbU7b)) {
            return;
        }
        this.zYD7SXW6 = xbU7b;
        if (this.dNE3s) {
            this.njNibPNp.mTWLV(this.vo5p9AUA);
            this.njNibPNp.aXYSYCVY(xbU7b, this.vo5p9AUA, 1);
        }
        dUI84();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.dNE3s = true;
        this.njNibPNp.aXYSYCVY(this.zYD7SXW6, this.vo5p9AUA, 1);
        dUI84();
    }

    @Override // androidx.appcompat.app.VI3TfJlk, androidx.activity.Gyx10a, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(o27dfwyf.HicDZW.mr_picker_dialog);
        HicDZW.rtsRj(this.gmzPK, this);
        this.xINpNt2d = new ArrayList();
        ImageButton imageButton = (ImageButton) findViewById(o27dfwyf.XbU7b.mr_picker_close_button);
        this.fdmP9GD = imageButton;
        imageButton.setOnClickListener(new AAnYcst());
        this.vskcqLTQ = new LNd998w();
        RecyclerView recyclerView = (RecyclerView) findViewById(o27dfwyf.XbU7b.mr_picker_list);
        this.pz7TsV = recyclerView;
        recyclerView.setAdapter(this.vskcqLTQ);
        this.pz7TsV.setLayoutManager(new LinearLayoutManager(this.gmzPK));
        rjljd6i();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.dNE3s = false;
        this.njNibPNp.mTWLV(this.vo5p9AUA);
        this.bBHqyf.removeMessages(1);
    }

    public void osx7Pl0E(List list) {
        int size = list.size();
        while (true) {
            int i10 = size - 1;
            if (size <= 0) {
                return;
            }
            if (!ivfTYNl((androidx.mediarouter.media.W7Cnq5.HicDZW) list.get(i10))) {
                list.remove(i10);
            }
            size = i10;
        }
    }

    public void rjljd6i() {
        getWindow().setLayout(XbU7b.eLbhX59K(this.gmzPK), XbU7b.eszJ2B0a(this.gmzPK));
    }

    public void zPJpxWz(List list) {
        this.ca3iT = SystemClock.uptimeMillis();
        this.xINpNt2d.clear();
        this.xINpNt2d.addAll(list);
        this.vskcqLTQ.q1ORKN();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public W7Cnq5(Context context, int i10) {
        Context contextAXYSYCVY = HicDZW.aXYSYCVY(context, i10, false);
        super(contextAXYSYCVY, HicDZW.eLbhX59K(contextAXYSYCVY));
        this.zYD7SXW6 = androidx.mediarouter.media.XbU7b.eLbhX59K;
        this.bBHqyf = new MY3jR();
        Context context2 = getContext();
        this.njNibPNp = androidx.mediarouter.media.W7Cnq5.oZ7qYn(context2);
        this.vo5p9AUA = new RFQ3AA8();
        this.gmzPK = context2;
        this.zigsCJW = context2.getResources().getInteger(o27dfwyf.W7Cnq5.mr_update_routes_delay_ms);
    }
}

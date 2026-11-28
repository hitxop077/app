package androidx.mediarouter.app;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.VI3TfJlk;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MY3jR extends VI3TfJlk {
    public long dNE3s;
    public RFQ3AA8 fdmP9GD;
    public TextView gmzPK;
    public final Handler i2VlO;
    public final androidx.mediarouter.media.W7Cnq5 njNibPNp;
    public boolean pz7TsV;
    public final AAnYcst vo5p9AUA;
    public ListView vskcqLTQ;
    public ArrayList xINpNt2d;
    public androidx.mediarouter.media.XbU7b zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends androidx.mediarouter.media.W7Cnq5.AAnYcst {
        public AAnYcst() {
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void dUI84(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            MY3jR.this.dUI84();
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void ivfTYNl(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            MY3jR.this.dUI84();
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void oZ7qYn(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            MY3jR.this.dismiss();
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void zDWsfFRp(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            MY3jR.this.dUI84();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Comparator {
        public static final LNd998w njNibPNp = new LNd998w();

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compare(androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW2) {
            return hicDZW.uTIfLNK0().compareToIgnoreCase(hicDZW2.uTIfLNK0());
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class HandlerC0619MY3jR extends Handler {
        public HandlerC0619MY3jR() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            MY3jR.this.zPJpxWz((List) message.obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ArrayAdapter implements AdapterView.OnItemClickListener {
        public final Drawable gmzPK;
        public final LayoutInflater njNibPNp;
        public final Drawable vo5p9AUA;
        public final Drawable xINpNt2d;
        public final Drawable zYD7SXW6;

        public RFQ3AA8(Context context, List list) {
            super(context, 0, list);
            this.njNibPNp = LayoutInflater.from(context);
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{o27dfwyf.MY3jR.mediaRouteDefaultIconDrawable, o27dfwyf.MY3jR.mediaRouteTvIconDrawable, o27dfwyf.MY3jR.mediaRouteSpeakerIconDrawable, o27dfwyf.MY3jR.mediaRouteSpeakerGroupIconDrawable});
            this.vo5p9AUA = typedArrayObtainStyledAttributes.getDrawable(0);
            this.gmzPK = typedArrayObtainStyledAttributes.getDrawable(1);
            this.zYD7SXW6 = typedArrayObtainStyledAttributes.getDrawable(2);
            this.xINpNt2d = typedArrayObtainStyledAttributes.getDrawable(3);
            typedArrayObtainStyledAttributes.recycle();
        }

        public final Drawable aXYSYCVY(androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            Uri uriZPJpxWz = hicDZW.zPJpxWz();
            if (uriZPJpxWz != null) {
                try {
                    Drawable drawableCreateFromStream = Drawable.createFromStream(getContext().getContentResolver().openInputStream(uriZPJpxWz), null);
                    if (drawableCreateFromStream != null) {
                        return drawableCreateFromStream;
                    }
                } catch (IOException unused) {
                    uriZPJpxWz.toString();
                }
            }
            return eszJ2B0a(hicDZW);
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            return false;
        }

        public final Drawable eszJ2B0a(androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            int iOsx7Pl0E = hicDZW.osx7Pl0E();
            if (iOsx7Pl0E == 1) {
                return this.gmzPK;
            }
            if (iOsx7Pl0E != 2) {
                return hicDZW.eImdmIyv() ? this.xINpNt2d : this.vo5p9AUA;
            }
            return this.zYD7SXW6;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = this.njNibPNp.inflate(o27dfwyf.HicDZW.mr_chooser_list_item, viewGroup, false);
            }
            androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW = (androidx.mediarouter.media.W7Cnq5.HicDZW) getItem(i10);
            TextView textView = (TextView) view.findViewById(o27dfwyf.XbU7b.mr_chooser_route_name);
            TextView textView2 = (TextView) view.findViewById(o27dfwyf.XbU7b.mr_chooser_route_desc);
            textView.setText(hicDZW.uTIfLNK0());
            String strZDWsfFRp = hicDZW.zDWsfFRp();
            if ((hicDZW.eLbhX59K() == 2 || hicDZW.eLbhX59K() == 1) && !TextUtils.isEmpty(strZDWsfFRp)) {
                textView.setGravity(80);
                textView2.setVisibility(0);
                textView2.setText(strZDWsfFRp);
            } else {
                textView.setGravity(16);
                textView2.setVisibility(8);
                textView2.setText("");
            }
            view.setEnabled(hicDZW.c1pvtY());
            ImageView imageView = (ImageView) view.findViewById(o27dfwyf.XbU7b.mr_chooser_route_icon);
            if (imageView != null) {
                imageView.setImageDrawable(aXYSYCVY(hicDZW));
            }
            return view;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int i10) {
            return ((androidx.mediarouter.media.W7Cnq5.HicDZW) getItem(i10)).c1pvtY();
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW = (androidx.mediarouter.media.W7Cnq5.HicDZW) getItem(i10);
            if (hicDZW.c1pvtY()) {
                ImageView imageView = (ImageView) view.findViewById(o27dfwyf.XbU7b.mr_chooser_route_icon);
                ProgressBar progressBar = (ProgressBar) view.findViewById(o27dfwyf.XbU7b.mr_chooser_route_progress_bar);
                imageView.setVisibility(8);
                progressBar.setVisibility(0);
                hicDZW.ceTXybVl();
            }
        }
    }

    public MY3jR(Context context) {
        this(context, 0);
    }

    public void dUI84() {
        if (this.pz7TsV) {
            ArrayList arrayList = new ArrayList(this.njNibPNp.qLLw0g());
            osx7Pl0E(arrayList);
            Collections.sort(arrayList, LNd998w.njNibPNp);
            if (SystemClock.uptimeMillis() - this.dNE3s >= 300) {
                zPJpxWz(arrayList);
                return;
            }
            this.i2VlO.removeMessages(1);
            Handler handler = this.i2VlO;
            handler.sendMessageAtTime(handler.obtainMessage(1, arrayList), this.dNE3s + 300);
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
        if (this.pz7TsV) {
            this.njNibPNp.mTWLV(this.vo5p9AUA);
            this.njNibPNp.aXYSYCVY(xbU7b, this.vo5p9AUA, 1);
        }
        dUI84();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.pz7TsV = true;
        this.njNibPNp.aXYSYCVY(this.zYD7SXW6, this.vo5p9AUA, 1);
        dUI84();
    }

    @Override // androidx.appcompat.app.VI3TfJlk, androidx.activity.Gyx10a, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(o27dfwyf.HicDZW.mr_chooser_dialog);
        this.xINpNt2d = new ArrayList();
        this.fdmP9GD = new RFQ3AA8(getContext(), this.xINpNt2d);
        ListView listView = (ListView) findViewById(o27dfwyf.XbU7b.mr_chooser_list);
        this.vskcqLTQ = listView;
        listView.setAdapter((ListAdapter) this.fdmP9GD);
        this.vskcqLTQ.setOnItemClickListener(this.fdmP9GD);
        this.vskcqLTQ.setEmptyView(findViewById(R.id.empty));
        this.gmzPK = (TextView) findViewById(o27dfwyf.XbU7b.mr_chooser_title);
        rjljd6i();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.pz7TsV = false;
        this.njNibPNp.mTWLV(this.vo5p9AUA);
        this.i2VlO.removeMessages(1);
        super.onDetachedFromWindow();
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
        getWindow().setLayout(XbU7b.aXYSYCVY(getContext()), -2);
    }

    @Override // androidx.appcompat.app.VI3TfJlk, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        this.gmzPK.setText(charSequence);
    }

    public void zPJpxWz(List list) {
        this.dNE3s = SystemClock.uptimeMillis();
        this.xINpNt2d.clear();
        this.xINpNt2d.addAll(list);
        this.fdmP9GD.notifyDataSetChanged();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MY3jR(Context context, int i10) {
        Context contextAXYSYCVY = HicDZW.aXYSYCVY(context, i10, false);
        super(contextAXYSYCVY, HicDZW.eLbhX59K(contextAXYSYCVY));
        this.zYD7SXW6 = androidx.mediarouter.media.XbU7b.eLbhX59K;
        this.i2VlO = new HandlerC0619MY3jR();
        this.njNibPNp = androidx.mediarouter.media.W7Cnq5.oZ7qYn(getContext());
        this.vo5p9AUA = new AAnYcst();
    }

    @Override // androidx.appcompat.app.VI3TfJlk, android.app.Dialog
    public void setTitle(int i10) {
        this.gmzPK.setText(i10);
    }
}

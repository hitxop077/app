package net.one97.paytm;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import com.paytm.network.utils.UrlUtils;
import java.util.HashMap;
import net.one97.paytm.activity.PaytmActivity;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MockHeaderActivity extends PaytmActivity {
    public static final String vo5p9AUA = "MockHeaderActivity";
    public MY3jR njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public TextView aXYSYCVY;
        public TextView eLbhX59K;
        public TextView eszJ2B0a;
        public Button ivfTYNl;
        public Button osx7Pl0E;
        public CheckBox zDWsfFRp;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends BaseAdapter {
        public final LayoutInflater gmzPK;
        public final Context njNibPNp;
        public JSONArray vo5p9AUA;

        public MY3jR(Context context, JSONArray jSONArray) {
            this.njNibPNp = context;
            this.vo5p9AUA = jSONArray;
            this.gmzPK = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        public final void dUI84(int i10, boolean z10) {
            try {
                this.vo5p9AUA.getJSONObject(i10).put(UrlUtils.IS_HEADER_MUTED, z10);
            } catch (JSONException e10) {
                String unused = MockHeaderActivity.vo5p9AUA;
                e10.getMessage();
            }
            MockHeaderActivity.this.i2VlO(this.njNibPNp, this.vo5p9AUA);
            q1ORKN(MockHeaderActivity.gmzPK(this.njNibPNp));
        }

        @Override // android.widget.Adapter
        public int getCount() {
            JSONArray jSONArray = this.vo5p9AUA;
            if (jSONArray == null) {
                return 0;
            }
            return jSONArray.length();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            View viewInflate;
            AAnYcst aAnYcst;
            if (view == null) {
                aAnYcst = new AAnYcst();
                viewInflate = this.gmzPK.inflate(R.layout.header_list_item_view, viewGroup, false);
                aAnYcst.aXYSYCVY = (TextView) viewInflate.findViewById(R.id.url_id);
                aAnYcst.eszJ2B0a = (TextView) viewInflate.findViewById(R.id.header_id);
                aAnYcst.eLbhX59K = (TextView) viewInflate.findViewById(R.id.value_id);
                aAnYcst.ivfTYNl = (Button) viewInflate.findViewById(R.id.delete_header);
                aAnYcst.osx7Pl0E = (Button) viewInflate.findViewById(R.id.edit_header);
                aAnYcst.zDWsfFRp = (CheckBox) viewInflate.findViewById(R.id.is_header_muted);
                viewInflate.setTag(aAnYcst);
            } else {
                viewInflate = view;
                aAnYcst = (AAnYcst) view.getTag();
            }
            qLLw0g(aAnYcst, i10);
            return viewInflate;
        }

        public final void ivfTYNl(int i10) {
            this.vo5p9AUA.remove(i10);
            MockHeaderActivity.this.i2VlO(this.njNibPNp, this.vo5p9AUA);
            q1ORKN(MockHeaderActivity.gmzPK(this.njNibPNp));
        }

        public final /* synthetic */ void oZ7qYn(int i10, View view) {
            ivfTYNl(i10);
        }

        public final void osx7Pl0E(int i10) {
            MockHeaderActivity.this.xnFvJEz(i10);
        }

        public void q1ORKN(JSONArray jSONArray) {
            this.vo5p9AUA = jSONArray;
            notifyDataSetChanged();
        }

        public final void qLLw0g(AAnYcst aAnYcst, final int i10) {
            JSONObject item = getItem(i10);
            aAnYcst.eszJ2B0a.setText("Rule Id : " + String.valueOf(i10 + 1));
            try {
                aAnYcst.aXYSYCVY.setText("URL : " + item.getString(UrlUtils.URL_HEADER_TAG));
                aAnYcst.eLbhX59K.setText("Headers Map : " + item.getString(UrlUtils.MAP_HEADER_TAG));
                aAnYcst.zDWsfFRp.setChecked(item.getBoolean(UrlUtils.IS_HEADER_MUTED));
            } catch (JSONException e10) {
                String unused = MockHeaderActivity.vo5p9AUA;
                e10.getMessage();
            }
            aAnYcst.ivfTYNl.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.FgkUs1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.oZ7qYn(i10, view);
                }
            });
            aAnYcst.osx7Pl0E.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.TEyEX
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.rjljd6i(i10, view);
                }
            });
            aAnYcst.zDWsfFRp.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.IWF8xU2q
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    this.njNibPNp.zPJpxWz(i10, compoundButton, z10);
                }
            });
        }

        public final /* synthetic */ void rjljd6i(int i10, View view) {
            osx7Pl0E(i10);
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public JSONObject getItem(int i10) {
            try {
                return this.vo5p9AUA.getJSONObject(i10);
            } catch (JSONException e10) {
                String unused = MockHeaderActivity.vo5p9AUA;
                e10.getMessage();
                return new JSONObject();
            }
        }

        public final /* synthetic */ void zPJpxWz(int i10, CompoundButton compoundButton, boolean z10) {
            dUI84(i10, z10);
        }
    }

    public static JSONArray gmzPK(Context context) {
        String strBsO5Vo = net.one97.paytm.utils.CPitRVD.aXYSYCVY(context.getApplicationContext()).bsO5Vo(UrlUtils.HEADER_ADDED_RULE, "", true);
        if (strBsO5Vo.equals("")) {
            return new JSONArray();
        }
        try {
            return new JSONArray(strBsO5Vo);
        } catch (JSONException e10) {
            e10.getMessage();
            return new JSONArray();
        }
    }

    private void initUI() {
        findViewById(R.id.add_header).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.A1EmNsWL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.xINpNt2d(view);
            }
        });
        ListView listView = (ListView) findViewById(R.id.header_list);
        MY3jR mY3jR = new MY3jR(this, gmzPK(this));
        this.njNibPNp = mY3jR;
        listView.setAdapter((ListAdapter) mY3jR);
        EditText editText = (EditText) findViewById(R.id.etAmbientLight);
        StringBuilder sb2 = new StringBuilder();
        net.one97.paytm.utils.FOuNY fOuNY = net.one97.paytm.utils.FOuNY.eszJ2B0a;
        sb2.append(fOuNY.rjljd6i());
        sb2.append("");
        editText.setText(sb2.toString());
        ((EditText) findViewById(R.id.etDeviceBrightness)).setText(fOuNY.zPJpxWz() + "");
        ((EditText) findViewById(R.id.etCustomBrightness)).setText(fOuNY.qLLw0g() + "");
        ((EditText) findViewById(R.id.etscrbrtConfig)).setText(fOuNY.dUI84() + "");
        ((EditText) findViewById(R.id.etAmbientLightThreshold)).setText(fOuNY.osx7Pl0E() + "");
    }

    public final /* synthetic */ void fdmP9GD(EditText editText, EditText editText2, EditText editText3, Dialog dialog, JSONObject jSONObject, boolean z10, int i10, JSONArray jSONArray, View view) {
        String string = editText.getText().toString();
        String string2 = editText2.getText().toString();
        String string3 = editText3.getText().toString();
        HashMap map = new HashMap();
        map.put(string, string2);
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || TextUtils.isEmpty(string3)) {
            Toast.makeText(dialog.getContext(), "Invalid Input", 0).show();
            return;
        }
        try {
            jSONObject.put(UrlUtils.URL_HEADER_TAG, string3);
            jSONObject.put(UrlUtils.MAP_HEADER_TAG, new JSONObject(map));
            jSONObject.put(UrlUtils.KEY_HEADER_TAG, string);
            jSONObject.put(UrlUtils.VALUE_HEADER_TAG, string2);
            jSONObject.put(UrlUtils.IS_HEADER_MUTED, z10);
            if (i10 == -1) {
                jSONArray.put(jSONObject);
            }
            i2VlO(dialog.getContext(), jSONArray);
            Toast.makeText(dialog.getContext(), "Header added successfully", 0).show();
            this.njNibPNp.q1ORKN(gmzPK(dialog.getContext()));
            dialog.dismiss();
        } catch (JSONException e10) {
            e10.getMessage();
            Toast.makeText(dialog.getContext(), "Something went wrong while adding rule. Check log", 0).show();
        }
    }

    public final void i2VlO(Context context, JSONArray jSONArray) {
        net.one97.paytm.utils.CPitRVD.aXYSYCVY(context.getApplicationContext()).wtGiK9b(UrlUtils.HEADER_ADDED_RULE, jSONArray.toString(), true);
        UrlUtils.urlHeaderSet = jSONArray;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_mock_header);
        initUI();
    }

    public final /* synthetic */ void xINpNt2d(View view) {
        xnFvJEz(-1);
    }

    public final void xnFvJEz(final int i10) {
        final Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.debug_headers_dialog);
        dialog.setTitle(i10 == -1 ? "Add Header" : "Edit Header");
        final EditText editText = (EditText) dialog.findViewById(R.id.url_string);
        final EditText editText2 = (EditText) dialog.findViewById(R.id.key_string);
        final EditText editText3 = (EditText) dialog.findViewById(R.id.value_string);
        final JSONArray jSONArrayGmzPK = gmzPK(dialog.getContext());
        JSONObject jSONObject = new JSONObject();
        boolean z10 = false;
        if (i10 != -1) {
            try {
                jSONObject = jSONArrayGmzPK.getJSONObject(i10);
                z10 = jSONObject.getBoolean(UrlUtils.IS_HEADER_MUTED);
                editText.setText(jSONObject.getString(UrlUtils.URL_HEADER_TAG));
                editText2.setText(jSONObject.getString(UrlUtils.KEY_HEADER_TAG));
                editText3.setText(jSONObject.getString(UrlUtils.VALUE_HEADER_TAG));
            } catch (JSONException e10) {
                e10.getMessage();
            }
        }
        final boolean z11 = z10;
        final JSONObject jSONObject2 = jSONObject;
        ((Button) dialog.findViewById(R.id.ok_headers)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.AWBQ0Hz
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.fdmP9GD(editText2, editText3, editText, dialog, jSONObject2, z11, i10, jSONArrayGmzPK, view);
            }
        });
        ((Button) dialog.findViewById(R.id.cancel_headers)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.XVd5q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialog.dismiss();
            }
        });
        dialog.show();
    }
}

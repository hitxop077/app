package net.one97.paytm;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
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
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.UrlUtils;
import java.util.HashMap;
import java.util.Map;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MockUrlActivity extends PaytmActivity {
    public static final String bBHqyf = "MockUrlActivity";
    public Button ca3iT;
    public CheckBox dNE3s;
    public ListView fdmP9GD;
    public View gmzPK;
    public CheckBox i2VlO;
    public View njNibPNp;
    public CheckBox pz7TsV;
    public View vo5p9AUA;
    public CheckBox vskcqLTQ;
    public View xINpNt2d;
    public View zYD7SXW6;
    public EditText zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            JSONArray jSONArrayXINpNt2d = MockUrlActivity.xINpNt2d(view.getContext());
            MockUrlActivity.nhkrxQ(view.getContext(), jSONArrayXINpNt2d);
            MockUrlActivity.this.fdmP9GD.setAdapter((ListAdapter) MockUrlActivity.this.new JQAVH(view.getContext(), jSONArrayXINpNt2d));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements CompoundButton.OnCheckedChangeListener {
        public final /* synthetic */ C6.AAnYcst njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public GU39Hcg(C6.AAnYcst aAnYcst, String str) {
            this.njNibPNp = aAnYcst;
            this.vo5p9AUA = str;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            this.njNibPNp.eImdmIyv(this.vo5p9AUA, z10, false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH extends BaseAdapter {
        public LayoutInflater gmzPK;
        public Context njNibPNp;
        public JSONArray vo5p9AUA;
        public CompoundButton.OnCheckedChangeListener zYD7SXW6 = new MY3jR();
        public View.OnClickListener xINpNt2d = new AAnYcst();
        public View.OnClickListener fdmP9GD = new RFQ3AA8();

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst implements View.OnClickListener {

            /* JADX INFO: renamed from: net.one97.paytm.MockUrlActivity$JQAVH$AAnYcst$AAnYcst, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public class ViewOnClickListenerC1580AAnYcst implements View.OnClickListener {
                public final /* synthetic */ Dialog njNibPNp;

                public ViewOnClickListenerC1580AAnYcst(Dialog dialog) {
                    this.njNibPNp = dialog;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.njNibPNp.dismiss();
                }
            }

            /* JADX INFO: compiled from: Obfuscated */
            public class MY3jR implements View.OnClickListener {
                public final /* synthetic */ CheckBox gmzPK;
                public final /* synthetic */ EditText njNibPNp;
                public final /* synthetic */ EditText vo5p9AUA;
                public final /* synthetic */ int xINpNt2d;
                public final /* synthetic */ Dialog zYD7SXW6;

                public MY3jR(EditText editText, EditText editText2, CheckBox checkBox, Dialog dialog, int i10) {
                    this.njNibPNp = editText;
                    this.vo5p9AUA = editText2;
                    this.gmzPK = checkBox;
                    this.zYD7SXW6 = dialog;
                    this.xINpNt2d = i10;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    JSONObject jSONObject;
                    String string = this.njNibPNp.getText().toString();
                    String string2 = this.vo5p9AUA.getText().toString();
                    boolean zIsChecked = this.gmzPK.isChecked();
                    if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
                        Toast.makeText(this.zYD7SXW6.getContext(), "Invalid Input", 0).show();
                        return;
                    }
                    try {
                        jSONObject = JQAVH.this.vo5p9AUA.getJSONObject(this.xINpNt2d);
                    } catch (JSONException e10) {
                        String unused = MockUrlActivity.bBHqyf;
                        e10.getMessage();
                        jSONObject = null;
                    }
                    try {
                        jSONObject.put(CJRConstants.SEARCH_PATTERN_TAG, string);
                        jSONObject.put(CJRConstants.REPLACEMENT_PATTERN_TAG, string2);
                        jSONObject.put(CJRConstants.IS_FULL_REPLACEMENT_TAG, zIsChecked);
                        MockUrlActivity.nhkrxQ(this.zYD7SXW6.getContext(), JQAVH.this.vo5p9AUA);
                        Toast.makeText(this.zYD7SXW6.getContext(), "Rule edited successfully", 0).show();
                        JQAVH.this.notifyDataSetChanged();
                        this.zYD7SXW6.dismiss();
                    } catch (JSONException e11) {
                        String unused2 = MockUrlActivity.bBHqyf;
                        e11.getMessage();
                        Toast.makeText(this.zYD7SXW6.getContext(), "Something went wrong while adding rule. Check log", 0).show();
                    }
                }
            }

            public AAnYcst() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                JSONObject jSONObject;
                int iIntValue = ((Integer) view.getTag()).intValue();
                try {
                    jSONObject = JQAVH.this.vo5p9AUA.getJSONObject(iIntValue);
                } catch (JSONException e10) {
                    String unused = MockUrlActivity.bBHqyf;
                    e10.getMessage();
                    jSONObject = null;
                }
                Dialog dialog = new Dialog(MockUrlActivity.this);
                dialog.setContentView(R.layout.debug_activity_add_rule_layout);
                dialog.setTitle("Add Rule");
                EditText editText = (EditText) dialog.findViewById(R.id.search_string);
                EditText editText2 = (EditText) dialog.findViewById(R.id.replacement_string);
                CheckBox checkBox = (CheckBox) dialog.findViewById(R.id.full_replace_selection);
                RadioGroup radioGroup = (RadioGroup) dialog.findViewById(R.id.radio_group);
                RadioButton radioButton = (RadioButton) dialog.findViewById(R.id.string_search_replacement);
                RadioButton radioButton2 = (RadioButton) dialog.findViewById(R.id.gtm_value_override);
                try {
                    if (jSONObject.getString("rule_type").equals(UrlUtils.RULE_TYPE_STRING_REPLACEMENT)) {
                        editText.setHint("Search String");
                        editText2.setHint("Replace With");
                        checkBox.setVisibility(0);
                        radioButton.setChecked(true);
                        checkBox.setChecked(jSONObject.getBoolean(CJRConstants.IS_FULL_REPLACEMENT_TAG));
                    } else {
                        editText.setHint("GTM Key");
                        editText2.setHint("Oveeride value with");
                        checkBox.setVisibility(4);
                        radioButton2.setChecked(true);
                    }
                    radioGroup.setEnabled(false);
                    radioButton.setEnabled(false);
                    radioButton2.setEnabled(false);
                    editText.setText(jSONObject.getString(CJRConstants.SEARCH_PATTERN_TAG));
                    editText2.setText(jSONObject.getString(CJRConstants.REPLACEMENT_PATTERN_TAG));
                } catch (JSONException e11) {
                    String unused2 = MockUrlActivity.bBHqyf;
                    e11.getMessage();
                }
                dialog.findViewById(R.id.f3872ok).setOnClickListener(new MY3jR(editText, editText2, checkBox, dialog, iIntValue));
                dialog.findViewById(R.id.cancel).setOnClickListener(new ViewOnClickListenerC1580AAnYcst(dialog));
                dialog.show();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements CompoundButton.OnCheckedChangeListener {
            public MY3jR() {
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                try {
                    JQAVH.this.vo5p9AUA.getJSONObject(((Integer) compoundButton.getTag()).intValue()).put("is_muted", z10);
                } catch (JSONException e10) {
                    String unused = MockUrlActivity.bBHqyf;
                    e10.getMessage();
                }
                MockUrlActivity.nhkrxQ(JQAVH.this.njNibPNp, JQAVH.this.vo5p9AUA);
                JQAVH.this.notifyDataSetChanged();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class RFQ3AA8 implements View.OnClickListener {
            public RFQ3AA8() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                JQAVH.this.vo5p9AUA.remove(((Integer) view.getTag()).intValue());
                MockUrlActivity.nhkrxQ(JQAVH.this.njNibPNp, JQAVH.this.vo5p9AUA);
                JQAVH.this.notifyDataSetChanged();
            }
        }

        public JQAVH(Context context, JSONArray jSONArray) {
            this.njNibPNp = context;
            this.vo5p9AUA = jSONArray;
            this.gmzPK = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public JSONObject getItem(int i10) {
            try {
                return this.vo5p9AUA.getJSONObject(i10);
            } catch (JSONException e10) {
                String unused = MockUrlActivity.bBHqyf;
                e10.getMessage();
                return null;
            }
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.vo5p9AUA.length();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            View viewInflate;
            Lx1jI lx1jI;
            if (view == null) {
                lx1jI = new Lx1jI();
                viewInflate = this.gmzPK.inflate(R.layout.rule_list_item_view, viewGroup, false);
                lx1jI.eszJ2B0a = (TextView) viewInflate.findViewById(R.id.rule_id);
                lx1jI.aXYSYCVY = (TextView) viewInflate.findViewById(R.id.rule_type);
                lx1jI.eLbhX59K = (TextView) viewInflate.findViewById(R.id.search_pattern);
                lx1jI.zDWsfFRp = (TextView) viewInflate.findViewById(R.id.replacement_pattern);
                lx1jI.ivfTYNl = (TextView) viewInflate.findViewById(R.id.is_full_replacement);
                lx1jI.dUI84 = (Button) viewInflate.findViewById(R.id.delete_rule);
                lx1jI.oZ7qYn = (Button) viewInflate.findViewById(R.id.edit_rule);
                lx1jI.osx7Pl0E = (CheckBox) viewInflate.findViewById(R.id.is_muted);
                viewInflate.setTag(lx1jI);
            } else {
                viewInflate = view;
                lx1jI = (Lx1jI) view.getTag();
            }
            lx1jI.oZ7qYn.setTag(Integer.valueOf(i10));
            lx1jI.osx7Pl0E.setTag(Integer.valueOf(i10));
            lx1jI.dUI84.setTag(Integer.valueOf(i10));
            JSONObject item = getItem(i10);
            lx1jI.eszJ2B0a.setText("Rule Id : " + String.valueOf(i10 + 1));
            try {
                lx1jI.aXYSYCVY.setText("Rule Type : " + item.get("rule_type"));
                lx1jI.eLbhX59K.setText("Search Pattern : " + item.getString(CJRConstants.SEARCH_PATTERN_TAG));
                lx1jI.zDWsfFRp.setText("Replacement Pattern : " + item.getString(CJRConstants.REPLACEMENT_PATTERN_TAG));
                lx1jI.ivfTYNl.setText("Is full replacement required : " + item.getString(CJRConstants.IS_FULL_REPLACEMENT_TAG));
                lx1jI.osx7Pl0E.setOnCheckedChangeListener(null);
                lx1jI.osx7Pl0E.setChecked(item.getBoolean("is_muted"));
            } catch (JSONException e10) {
                String unused = MockUrlActivity.bBHqyf;
                e10.getMessage();
            }
            lx1jI.osx7Pl0E.setOnCheckedChangeListener(this.zYD7SXW6);
            lx1jI.oZ7qYn.setOnClickListener(this.xINpNt2d);
            lx1jI.dUI84.setOnClickListener(this.fdmP9GD);
            return viewInflate;
        }

        public JSONArray zDWsfFRp() {
            return this.vo5p9AUA;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements View.OnClickListener {
        public LNd998w() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            JSONArray jSONArrayZDWsfFRp = ((JQAVH) MockUrlActivity.this.fdmP9GD.getAdapter()).zDWsfFRp();
            for (int i10 = 0; i10 < jSONArrayZDWsfFRp.length(); i10++) {
                try {
                    jSONArrayZDWsfFRp.getJSONObject(i10).put("is_muted", false);
                } catch (JSONException e10) {
                    String unused = MockUrlActivity.bBHqyf;
                    e10.getMessage();
                }
            }
            MockUrlActivity.nhkrxQ(view.getContext(), jSONArrayZDWsfFRp);
            ((JQAVH) MockUrlActivity.this.fdmP9GD.getAdapter()).notifyDataSetChanged();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Lx1jI {
        public TextView aXYSYCVY;
        public Button dUI84;
        public TextView eLbhX59K;
        public TextView eszJ2B0a;
        public TextView ivfTYNl;
        public Button oZ7qYn;
        public CheckBox osx7Pl0E;
        public TextView zDWsfFRp;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            JSONArray jSONArray = new JSONArray();
            MockUrlActivity.nhkrxQ(view.getContext(), jSONArray);
            MockUrlActivity.this.fdmP9GD.setAdapter((ListAdapter) MockUrlActivity.this.new JQAVH(view.getContext(), jSONArray));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements View.OnClickListener {
        public N1vNRFSd() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HashMap map = new HashMap();
            map.put("cart-staging.paytm.com", "staging-app.paytm.com/cart-staging");
            map.put("oms-staging.paytm.com", "staging-app.paytm.com/oms-staging");
            map.put("catalog-staging.paytm.com", "staging-app.paytm.com/catalog-staging");
            map.put("digitalproxy-staging.paytm.com", "staging-app.paytm.com/digitalproxy-staging");
            JSONArray jSONArrayI2VlO = MockUrlActivity.i2VlO(view.getContext());
            try {
                for (Map.Entry entry : map.entrySet()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("rule_type", UrlUtils.RULE_TYPE_STRING_REPLACEMENT);
                    jSONObject.put(CJRConstants.SEARCH_PATTERN_TAG, entry.getKey());
                    jSONObject.put(CJRConstants.REPLACEMENT_PATTERN_TAG, entry.getValue());
                    jSONObject.put(CJRConstants.IS_FULL_REPLACEMENT_TAG, false);
                    jSONObject.put("is_muted", false);
                    jSONArrayI2VlO.put(jSONObject);
                }
                MockUrlActivity.nhkrxQ(view.getContext(), jSONArrayI2VlO);
                Toast.makeText(view.getContext(), "Docker Rule added successfully", 0).show();
                MockUrlActivity.this.fdmP9GD.setAdapter((ListAdapter) MockUrlActivity.this.new JQAVH(view.getContext(), MockUrlActivity.i2VlO(view.getContext())));
            } catch (JSONException e10) {
                String unused = MockUrlActivity.bBHqyf;
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements View.OnClickListener {
        public RFQ3AA8() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            JSONArray jSONArrayZDWsfFRp = ((JQAVH) MockUrlActivity.this.fdmP9GD.getAdapter()).zDWsfFRp();
            for (int i10 = 0; i10 < jSONArrayZDWsfFRp.length(); i10++) {
                try {
                    jSONArrayZDWsfFRp.getJSONObject(i10).put("is_muted", true);
                } catch (JSONException e10) {
                    String unused = MockUrlActivity.bBHqyf;
                    e10.getMessage();
                }
            }
            MockUrlActivity.nhkrxQ(view.getContext(), jSONArrayZDWsfFRp);
            ((JQAVH) MockUrlActivity.this.fdmP9GD.getAdapter()).notifyDataSetChanged();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements CompoundButton.OnCheckedChangeListener {
        public final /* synthetic */ String njNibPNp;

        public W7Cnq5(String str) {
            this.njNibPNp = str;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            C6.AAnYcst aAnYcstAXYSYCVY = net.one97.paytm.utils.CPitRVD.aXYSYCVY(MockUrlActivity.this.getApplicationContext());
            if (z10) {
                aAnYcstAXYSYCVY.eImdmIyv(this.njNibPNp, true, true);
            } else {
                aAnYcstAXYSYCVY.eImdmIyv(this.njNibPNp, false, true);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements View.OnClickListener {

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst implements CompoundButton.OnCheckedChangeListener {
            public final /* synthetic */ CheckBox gmzPK;
            public final /* synthetic */ EditText njNibPNp;
            public final /* synthetic */ EditText vo5p9AUA;

            public AAnYcst(EditText editText, EditText editText2, CheckBox checkBox) {
                this.njNibPNp = editText;
                this.vo5p9AUA = editText2;
                this.gmzPK = checkBox;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                if (z10) {
                    this.njNibPNp.setHint("GTM Key");
                    this.vo5p9AUA.setHint("Oveeride value with");
                    this.gmzPK.setVisibility(4);
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class LNd998w implements View.OnClickListener {
            public final /* synthetic */ Dialog njNibPNp;

            public LNd998w(Dialog dialog) {
                this.njNibPNp = dialog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.njNibPNp.dismiss();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements CompoundButton.OnCheckedChangeListener {
            public final /* synthetic */ CheckBox gmzPK;
            public final /* synthetic */ EditText njNibPNp;
            public final /* synthetic */ EditText vo5p9AUA;

            public MY3jR(EditText editText, EditText editText2, CheckBox checkBox) {
                this.njNibPNp = editText;
                this.vo5p9AUA = editText2;
                this.gmzPK = checkBox;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                if (z10) {
                    this.njNibPNp.setHint("Search String");
                    this.vo5p9AUA.setHint("Replace With");
                    this.gmzPK.setVisibility(0);
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class RFQ3AA8 implements View.OnClickListener {
            public final /* synthetic */ CheckBox gmzPK;
            public final /* synthetic */ EditText njNibPNp;
            public final /* synthetic */ EditText vo5p9AUA;
            public final /* synthetic */ RadioButton xINpNt2d;
            public final /* synthetic */ Dialog zYD7SXW6;

            public RFQ3AA8(EditText editText, EditText editText2, CheckBox checkBox, Dialog dialog, RadioButton radioButton) {
                this.njNibPNp = editText;
                this.vo5p9AUA = editText2;
                this.gmzPK = checkBox;
                this.zYD7SXW6 = dialog;
                this.xINpNt2d = radioButton;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String string = this.njNibPNp.getText().toString();
                String string2 = this.vo5p9AUA.getText().toString();
                boolean zIsChecked = this.gmzPK.isChecked();
                if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
                    Toast.makeText(this.zYD7SXW6.getContext(), "Invalid Input", 0).show();
                    return;
                }
                JSONArray jSONArrayI2VlO = MockUrlActivity.i2VlO(this.zYD7SXW6.getContext());
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("rule_type", this.xINpNt2d.isChecked() ? UrlUtils.RULE_TYPE_STRING_REPLACEMENT : "GTM Override");
                    jSONObject.put(CJRConstants.SEARCH_PATTERN_TAG, string);
                    jSONObject.put(CJRConstants.REPLACEMENT_PATTERN_TAG, string2);
                    jSONObject.put(CJRConstants.IS_FULL_REPLACEMENT_TAG, zIsChecked);
                    jSONObject.put("is_muted", false);
                    jSONArrayI2VlO.put(jSONObject);
                    MockUrlActivity.nhkrxQ(this.zYD7SXW6.getContext(), jSONArrayI2VlO);
                    Toast.makeText(this.zYD7SXW6.getContext(), "Rule added successfully", 0).show();
                    MockUrlActivity.this.fdmP9GD.setAdapter((ListAdapter) MockUrlActivity.this.new JQAVH(this.zYD7SXW6.getContext(), MockUrlActivity.i2VlO(this.zYD7SXW6.getContext())));
                    this.zYD7SXW6.dismiss();
                } catch (JSONException e10) {
                    String unused = MockUrlActivity.bBHqyf;
                    e10.getMessage();
                    Toast.makeText(this.zYD7SXW6.getContext(), "Something went wrong while adding rule. Check log", 0).show();
                }
            }
        }

        public XbU7b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Dialog dialog = new Dialog(MockUrlActivity.this);
            dialog.setContentView(R.layout.debug_activity_add_rule_layout);
            dialog.setTitle("Add Rule");
            EditText editText = (EditText) dialog.findViewById(R.id.search_string);
            EditText editText2 = (EditText) dialog.findViewById(R.id.replacement_string);
            CheckBox checkBox = (CheckBox) dialog.findViewById(R.id.full_replace_selection);
            RadioButton radioButton = (RadioButton) dialog.findViewById(R.id.string_search_replacement);
            RadioButton radioButton2 = (RadioButton) dialog.findViewById(R.id.gtm_value_override);
            radioButton.setOnCheckedChangeListener(new MY3jR(editText, editText2, checkBox));
            radioButton2.setOnCheckedChangeListener(new AAnYcst(editText, editText2, checkBox));
            ((Button) dialog.findViewById(R.id.f3872ok)).setOnClickListener(new RFQ3AA8(editText, editText2, checkBox, dialog, radioButton));
            ((Button) dialog.findViewById(R.id.cancel)).setOnClickListener(new LNd998w(dialog));
            dialog.show();
        }
    }

    public static JSONArray i2VlO(Context context) {
        String strBsO5Vo = net.one97.paytm.utils.CPitRVD.eszJ2B0a(context.getApplicationContext()).bsO5Vo("key_added_rule", "", false);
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

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        try {
            JSONArray jSONArray = new JSONArray(p497q7.Lx1jI.pOWyalWZ(view.getContext(), "recharge_default_debug_rule_set.json"));
            nhkrxQ(view.getContext(), jSONArray);
            this.fdmP9GD.setAdapter((ListAdapter) new JQAVH(view.getContext(), jSONArray));
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static void nhkrxQ(Context context, JSONArray jSONArray) {
        net.one97.paytm.utils.CPitRVD.eszJ2B0a(context.getApplicationContext()).wtGiK9b("key_added_rule", jSONArray.toString(), false);
        UrlUtils.urlRuleSet = jSONArray;
    }

    public static String qLTwSRg(Context context) {
        return p497q7.Lx1jI.pOWyalWZ(context, "default_debug_rule_set.json");
    }

    public static JSONArray xINpNt2d(Context context) {
        try {
            return new JSONArray(qLTwSRg(context));
        } catch (JSONException e10) {
            e10.getMessage();
            return null;
        }
    }

    public final String fdmP9GD() {
        return C6.AAnYcst.yxejkub(this, CJRCommonNetworkCall.VerticalId.NOTIFICATION_SDK).bsO5Vo("PUSH_fcm_token_v4", "Not available", false);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_debug);
        View viewFindViewById = findViewById(R.id.remove_all_rules);
        this.vo5p9AUA = viewFindViewById;
        viewFindViewById.setOnClickListener(new MY3jR());
        View viewFindViewById2 = findViewById(R.id.set_default_rules);
        this.gmzPK = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new AAnYcst());
        View viewFindViewById3 = findViewById(R.id.mute_all_rules);
        this.zYD7SXW6 = viewFindViewById3;
        viewFindViewById3.setOnClickListener(new RFQ3AA8());
        View viewFindViewById4 = findViewById(R.id.unmute_all_rules);
        this.xINpNt2d = viewFindViewById4;
        viewFindViewById4.setOnClickListener(new LNd998w());
        findViewById(R.id.set_recharge_utility_rules).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.Ncz6mJ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$onCreate$0(view);
            }
        });
        findViewById(R.id.add_docker_rule).setOnClickListener(new N1vNRFSd());
        View viewFindViewById5 = findViewById(R.id.add_rule);
        this.njNibPNp = viewFindViewById5;
        viewFindViewById5.setOnClickListener(new XbU7b());
        this.vskcqLTQ = (CheckBox) findViewById(R.id.sslPinning);
        if (net.one97.paytm.utils.CPitRVD.aXYSYCVY(getApplicationContext()).qLLw0g("sslPinning", false, true)) {
            this.vskcqLTQ.setChecked(true);
        } else {
            this.vskcqLTQ.setChecked(false);
        }
        this.vskcqLTQ.setOnCheckedChangeListener(new W7Cnq5("sslPinning"));
        final C6.AAnYcst aAnYcstEszJ2B0a = net.one97.paytm.utils.CPitRVD.eszJ2B0a(getApplicationContext());
        CheckBox checkBox = (CheckBox) findViewById(R.id.appManagerPagination);
        this.pz7TsV = checkBox;
        checkBox.setChecked(aAnYcstEszJ2B0a.qLLw0g("enableAppManagerPagination", false, false));
        this.pz7TsV.setOnCheckedChangeListener(new GU39Hcg(aAnYcstEszJ2B0a, "enableAppManagerPagination"));
        CheckBox checkBox2 = (CheckBox) findViewById(R.id.prefCrash);
        this.dNE3s = checkBox2;
        checkBox2.setOnCheckedChangeListener(new HicDZW());
        this.i2VlO = (CheckBox) findViewById(R.id.prefNetworkLogging);
        this.zigsCJW = (EditText) findViewById(R.id.etNetworkLoggingFilter);
        this.ca3iT = (Button) findViewById(R.id.btSetNetworkLogs);
        final String str = "networkLoggingEnableKey";
        boolean zQLLw0g = aAnYcstEszJ2B0a.qLLw0g("networkLoggingEnableKey", false, false);
        final String str2 = "networkLoggingFilterKey";
        String strBsO5Vo = aAnYcstEszJ2B0a.bsO5Vo("networkLoggingFilterKey", "", false);
        this.i2VlO.setChecked(zQLLw0g);
        this.zigsCJW.setEnabled(zQLLw0g);
        this.zigsCJW.setText(zQLLw0g ? strBsO5Vo : "");
        this.i2VlO.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.CkUmZ9
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                this.njNibPNp.xnFvJEz(compoundButton, z10);
            }
        });
        this.ca3iT.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.Kb9URZ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.ytgMq(aAnYcstEszJ2B0a, str, str2, view);
            }
        });
        ListView listView = (ListView) findViewById(R.id.rule_list);
        this.fdmP9GD = listView;
        listView.setAdapter((ListAdapter) new JQAVH(this, i2VlO(this)));
        ((EditText) findViewById(R.id.etFcmToken)).setText(fdmP9GD());
    }

    public final /* synthetic */ void sRtu3PUY() {
        finishAffinity();
        System.exit(0);
    }

    public final /* synthetic */ void xnFvJEz(CompoundButton compoundButton, boolean z10) {
        this.zigsCJW.setEnabled(z10);
    }

    public final /* synthetic */ void ytgMq(C6.AAnYcst aAnYcst, String str, String str2, View view) {
        aAnYcst.eImdmIyv(str, this.i2VlO.isChecked(), false);
        aAnYcst.wtGiK9b(str2, this.zigsCJW.getText().toString().trim(), false);
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.QwG7ExJ
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.sRtu3PUY();
            }
        }, 600L);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW implements CompoundButton.OnCheckedChangeListener {
        public HicDZW() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        }
    }
}

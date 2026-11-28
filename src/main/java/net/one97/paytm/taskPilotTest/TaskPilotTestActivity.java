package net.one97.paytm.taskPilotTest;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Toast;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.ZKBAd;
import androidx.work.QLaNltKD;
import com.paytm.sprint.sdk.SprintConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import net.one97.paytm.R;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.appManager.sync.SyncAndSaveWork;
import net.one97.paytm.smssdk.workman.SmsProcessWorker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class TaskPilotTestActivity extends PaytmActivity {
    public String njNibPNp = TaskPilotTestActivity.class.getSimpleName();
    public ArrayList vo5p9AUA = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            p437o7.MY3jR.C2138MY3jR c2138MY3jRAXYSYCVY = new p437o7.MY3jR.C2138MY3jR(SyncAndSaveWorkKotlin.class).eszJ2B0a("oneTimeTest").rJCQt16(new androidx.work.XbU7b.MY3jR().rjljd6i("delayTime", Integer.parseInt(((EditText) TaskPilotTestActivity.this.findViewById(R.id.limit_onetime)).getText().toString())).eszJ2B0a()).aXYSYCVY();
            String string = ((EditText) TaskPilotTestActivity.this.findViewById(R.id.oneTimeWorkPolicy)).getText().toString();
            string.getClass();
            switch (string) {
                case "1":
                    com.paytm.taskpilot.JQAVH.oZ7qYn(TaskPilotTestActivity.this.getApplicationContext()).osx7Pl0E(p376m7.MY3jR.SAMPLE_JOB_TEST5, p345l7.MY3jR.REPLACE, c2138MY3jRAXYSYCVY);
                    break;
                case "2":
                    com.paytm.taskpilot.JQAVH.oZ7qYn(TaskPilotTestActivity.this.getApplicationContext()).osx7Pl0E(p376m7.MY3jR.SAMPLE_JOB_TEST5, p345l7.MY3jR.APPEND, c2138MY3jRAXYSYCVY);
                    break;
                case "3":
                    com.paytm.taskpilot.JQAVH.oZ7qYn(TaskPilotTestActivity.this.getApplicationContext()).osx7Pl0E(p376m7.MY3jR.SAMPLE_JOB_TEST5, p345l7.MY3jR.PARALLEL, c2138MY3jRAXYSYCVY);
                    break;
                default:
                    com.paytm.taskpilot.JQAVH.oZ7qYn(TaskPilotTestActivity.this.getApplicationContext()).osx7Pl0E(p376m7.MY3jR.SAMPLE_JOB_TEST5, p345l7.MY3jR.KEEP, c2138MY3jRAXYSYCVY);
                    break;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements View.OnClickListener {
        public LNd998w() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.paytm.taskpilot.JQAVH.oZ7qYn(TaskPilotTestActivity.this.getApplicationContext()).eLbhX59K("chained_tag");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.paytm.taskpilot.JQAVH.oZ7qYn(TaskPilotTestActivity.this.getApplicationContext()).eLbhX59K("oneTimeTest");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements View.OnClickListener {
        public N1vNRFSd() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                ((List) com.paytm.taskpilot.JQAVH.oZ7qYn(TaskPilotTestActivity.this.getApplicationContext()).qLLw0g("periodicTest").get()).toString();
                com.paytm.taskpilot.JQAVH.oZ7qYn(TaskPilotTestActivity.this.getApplicationContext()).eLbhX59K("periodicTest");
            } catch (InterruptedException e10) {
                throw new RuntimeException(e10);
            } catch (ExecutionException e11) {
                throw new RuntimeException(e11);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements View.OnClickListener {
        public RFQ3AA8() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            p345l7.MY3jR mY3jR;
            EditText editText = (EditText) TaskPilotTestActivity.this.findViewById(R.id.limit_chained);
            final androidx.work.XbU7b.MY3jR mY3jRRjljd6i = new androidx.work.XbU7b.MY3jR().rjljd6i("delayTime", Integer.parseInt(editText.getText().length() != 0 ? editText.getText().toString() : "0"));
            String string = ((EditText) TaskPilotTestActivity.this.findViewById(R.id.chained_worker_et_policy)).getText().toString();
            string.getClass();
            switch (string) {
                case "1":
                    mY3jR = p345l7.MY3jR.REPLACE;
                    break;
                case "2":
                    mY3jR = p345l7.MY3jR.APPEND;
                    break;
                case "3":
                    mY3jR = p345l7.MY3jR.PARALLEL;
                    break;
                default:
                    mY3jR = p345l7.MY3jR.KEEP;
                    break;
            }
            boolean z10 = TaskPilotTestActivity.this.findViewById(R.id.parallel_checkbox) != null && ((CheckBox) TaskPilotTestActivity.this.findViewById(R.id.parallel_checkbox)).isChecked();
            if (TaskPilotTestActivity.this.vo5p9AUA.isEmpty()) {
                Toast.makeText(TaskPilotTestActivity.this, "Please select atleast one worker", 0).show();
                return;
            }
            com.paytm.taskpilot.HicDZW hicDZWEszJ2B0a = null;
            for (int i10 = 0; i10 < TaskPilotTestActivity.this.vo5p9AUA.size(); i10++) {
                p437o7.MY3jR.C2138MY3jR c2138MY3jRAXYSYCVY = new p437o7.MY3jR.C2138MY3jR((Class) TaskPilotTestActivity.this.vo5p9AUA.get(i10)).eszJ2B0a("chained_tag").rJCQt16(mY3jRRjljd6i.eszJ2B0a()).aXYSYCVY();
                if (i10 == 0) {
                    hicDZWEszJ2B0a = com.paytm.taskpilot.JQAVH.oZ7qYn(TaskPilotTestActivity.this.getApplicationContext()).eszJ2B0a(p376m7.MY3jR.SAMPLE_JOB_TEST5, mY3jR, c2138MY3jRAXYSYCVY);
                } else {
                    if (z10) {
                        List listSubList = TaskPilotTestActivity.this.vo5p9AUA.subList(1, TaskPilotTestActivity.this.vo5p9AUA.size());
                        final ArrayList arrayList = new ArrayList();
                        listSubList.forEach(new Consumer() { // from class: net.one97.paytm.taskPilotTest.VVpVRy
                            @Override // java.util.function.Consumer
                            public final void accept(Object obj) {
                                arrayList.add(new p437o7.MY3jR.C2138MY3jR((Class) obj).eszJ2B0a("chained_tag").rJCQt16(mY3jRRjljd6i.eszJ2B0a()).aXYSYCVY());
                            }
                        });
                        hicDZWEszJ2B0a.zDWsfFRp(arrayList);
                        hicDZWEszJ2B0a.aXYSYCVY();
                    }
                    hicDZWEszJ2B0a.ivfTYNl(c2138MY3jRAXYSYCVY);
                }
            }
            hicDZWEszJ2B0a.aXYSYCVY();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements View.OnClickListener {
        public XbU7b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            o7.AAnYcst.MY3jR mY3jRAXYSYCVY = new o7.AAnYcst.MY3jR(SyncAndSaveWorkKotlinPeriodic.class, Integer.parseInt(((EditText) TaskPilotTestActivity.this.findViewById(R.id.frequency_periodic)).getText().toString())).rJCQt16(new androidx.work.XbU7b.MY3jR().rjljd6i("delayTime", Integer.parseInt(((EditText) TaskPilotTestActivity.this.findViewById(R.id.limit_periodic)).getText().toString())).eszJ2B0a()).eszJ2B0a("periodicTest").aXYSYCVY();
            String string = ((EditText) TaskPilotTestActivity.this.findViewById(R.id.periodicWorkPolicy)).getText().toString();
            string.getClass();
            if (string.equals("1")) {
                com.paytm.taskpilot.JQAVH.oZ7qYn(TaskPilotTestActivity.this.getApplicationContext()).dUI84(p376m7.MY3jR.SAMPLE_JOB_TEST4_PERIODIC, p345l7.AAnYcst.REPLACE, mY3jRAXYSYCVY);
            } else {
                com.paytm.taskpilot.JQAVH.oZ7qYn(TaskPilotTestActivity.this.getApplicationContext()).dUI84(p376m7.MY3jR.SAMPLE_JOB_TEST4_PERIODIC, p345l7.AAnYcst.KEEP, mY3jRAXYSYCVY);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jac3rpKK(View view) {
        com.paytm.taskpilot.JQAVH.oZ7qYn(getApplicationContext()).aXYSYCVY();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        p376m7.MY3jR mY3jR = p376m7.MY3jR.SAMPLE_JOB_TEST4_PERIODIC;
        mY3jR.getUniqueName();
        com.paytm.taskpilot.JQAVH.oZ7qYn(getApplicationContext()).ivfTYNl(mY3jR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void xDFeab8G(View view) {
        com.paytm.taskpilot.JQAVH.oZ7qYn(getApplicationContext()).osx7Pl0E(p376m7.MY3jR.SAMPLE_JOB_TEST5, p345l7.MY3jR.KEEP, new p437o7.MY3jR.C2138MY3jR(CpuStressWorker.class).rJCQt16(new androidx.work.XbU7b.MY3jR().zPJpxWz("executionTime", 10000L).zPJpxWz("idleTime", SprintConfig.DEFAULT_CACHE_TIMEOUT).eszJ2B0a()).aXYSYCVY());
    }

    public final /* synthetic */ void c7YX1WU9(CompoundButton compoundButton, boolean z10) {
        if (z10) {
            this.vo5p9AUA.add(SyncAndSaveWork.class);
        } else {
            this.vo5p9AUA.remove(SyncAndSaveWork.class);
        }
    }

    public final /* synthetic */ void gWHlGdCk(ZKBAd zKBAd, RNKsLmd rNKsLmd) {
        zKBAd.removeObserver(rNKsLmd);
    }

    public final /* synthetic */ void jjhZYMmG(final RNKsLmd rNKsLmd, View view) {
        com.paytm.taskpilot.JQAVH.oZ7qYn(getApplicationContext()).osx7Pl0E(p376m7.MY3jR.SAMPLE_JOB_TEST3, p345l7.MY3jR.KEEP, new p437o7.MY3jR.C2138MY3jR(SyncAndSaveWorkKotlin.class).eszJ2B0a("liveDataTagTest").mTWLV(2L, TimeUnit.SECONDS).rJCQt16(new androidx.work.XbU7b.MY3jR().rjljd6i("delayTime", 2).eszJ2B0a()).aXYSYCVY());
        final ZKBAd zKBAdQ1ORKN = com.paytm.taskpilot.JQAVH.oZ7qYn(getApplicationContext()).q1ORKN("liveDataTagTest");
        zKBAdQ1ORKN.observe(this, rNKsLmd);
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.taskPilotTest.JQAVH
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.gWHlGdCk(zKBAdQ1ORKN, rNKsLmd);
            }
        }, 10000L);
    }

    public final /* synthetic */ void nhkrxQ(CompoundButton compoundButton, boolean z10) {
        if (z10) {
            this.vo5p9AUA.add(SmsProcessWorker.class);
        } else {
            this.vo5p9AUA.remove(SmsProcessWorker.class);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.layout_taskpilot);
        findViewById(R.id.cancel_one_time).setOnClickListener(new MY3jR());
        findViewById(R.id.register_one_time).setOnClickListener(new AAnYcst());
        qLTwSRg();
        findViewById(R.id.register_chained_task).setOnClickListener(new RFQ3AA8());
        findViewById(R.id.cancel_chained_task).setOnClickListener(new LNd998w());
        findViewById(R.id.cancel_periodic).setOnClickListener(new N1vNRFSd());
        findViewById(R.id.cancel_task_name).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.taskPilotTest.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$onCreate$0(view);
            }
        });
        findViewById(R.id.cancel_all).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.taskPilotTest.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.jac3rpKK(view);
            }
        });
        findViewById(R.id.register_periodic).setOnClickListener(new XbU7b());
        final RNKsLmd rNKsLmd = new RNKsLmd() { // from class: net.one97.paytm.taskPilotTest.N1vNRFSd
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                this.njNibPNp.tEbMphw((QLaNltKD) obj);
            }
        };
        final RNKsLmd rNKsLmd2 = new RNKsLmd() { // from class: net.one97.paytm.taskPilotTest.XbU7b
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                this.njNibPNp.vzUOf((List) obj);
            }
        };
        findViewById(R.id.livedata_by_id).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.taskPilotTest.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.rNBr2J6(rNKsLmd, view);
            }
        });
        findViewById(R.id.livedata_by_tag).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.taskPilotTest.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.jjhZYMmG(rNKsLmd2, view);
            }
        });
        ((Button) findViewById(R.id.cpu_stress_task)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.taskPilotTest.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.xDFeab8G(view);
            }
        });
    }

    public void qLTwSRg() {
        CheckBox checkBox = (CheckBox) findViewById(R.id.checkbox_testing);
        CheckBox checkBox2 = (CheckBox) findViewById(R.id.sms_checkbox);
        CheckBox checkBox3 = (CheckBox) findViewById(R.id.app_manager_checkbox);
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.taskPilotTest.Bv3FS
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                this.njNibPNp.unpHX(compoundButton, z10);
            }
        });
        checkBox2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.taskPilotTest.AAnYcst
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                this.njNibPNp.nhkrxQ(compoundButton, z10);
            }
        });
        checkBox3.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.taskPilotTest.RFQ3AA8
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                this.njNibPNp.c7YX1WU9(compoundButton, z10);
            }
        });
    }

    public final /* synthetic */ void rNBr2J6(final RNKsLmd rNKsLmd, View view) {
        final p191g7.AAnYcst aAnYcstOsx7Pl0E = com.paytm.taskpilot.JQAVH.oZ7qYn(getApplicationContext()).osx7Pl0E(p376m7.MY3jR.SAMPLE_JOB_TEST3, p345l7.MY3jR.KEEP, new p437o7.MY3jR.C2138MY3jR(SyncAndSaveWorkKotlin.class).eszJ2B0a("liveDataIDTest").mTWLV(2L, TimeUnit.SECONDS).rJCQt16(new androidx.work.XbU7b.MY3jR().rjljd6i("delayTime", 2).eszJ2B0a()).aXYSYCVY());
        final ZKBAd zKBAdZPJpxWz = com.paytm.taskpilot.JQAVH.oZ7qYn(getApplicationContext()).zPJpxWz(aAnYcstOsx7Pl0E.eszJ2B0a());
        zKBAdZPJpxWz.observe(this, rNKsLmd);
        Objects.toString(aAnYcstOsx7Pl0E.eszJ2B0a());
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.taskPilotTest.Lx1jI
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.tsE7SX(zKBAdZPJpxWz, rNKsLmd, aAnYcstOsx7Pl0E);
            }
        }, 10000L);
    }

    public final /* synthetic */ void tEbMphw(QLaNltKD qLaNltKD) {
        if (qLaNltKD == null || qLaNltKD.zDWsfFRp().isEmpty()) {
            return;
        }
        Objects.toString(qLaNltKD.eszJ2B0a());
        Objects.toString(qLaNltKD.eLbhX59K());
    }

    public final /* synthetic */ void tsE7SX(ZKBAd zKBAd, RNKsLmd rNKsLmd, p191g7.AAnYcst aAnYcst) {
        zKBAd.removeObserver(rNKsLmd);
        Objects.toString(aAnYcst.eszJ2B0a());
    }

    public final /* synthetic */ void unpHX(CompoundButton compoundButton, boolean z10) {
        if (z10) {
            this.vo5p9AUA.add(SyncAndSaveWorkKotlin.class);
        } else {
            this.vo5p9AUA.remove(SyncAndSaveWorkKotlin.class);
        }
    }

    public final /* synthetic */ void vzUOf(List list) {
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                QLaNltKD qLaNltKD = (QLaNltKD) it2.next();
                if (!qLaNltKD.zDWsfFRp().isEmpty()) {
                    String str = ((String[]) qLaNltKD.zDWsfFRp().toArray(new String[0]))[1];
                    Objects.toString(qLaNltKD.eLbhX59K());
                }
            }
        }
    }
}

package net.one97.paytm.dynamic.module.mall.communicator.util;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.DownloadManager;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.UUID;
import net.one97.paytm.R;
import net.one97.storefront.modal.sfcommon.Item;
import p497q7.SFMiYa;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class ShareUtils {
    public static final String JPG = ".jpg";
    private static String TAG = "ShareUtils";
    protected Activity activity;
    protected Uri downloadUri;
    private String fileName;
    private Uri imageUri;
    private BroadcastReceiver onComplete;
    protected ArrayList<Long> refIdList;
    protected Long refid;
    protected String shareAppPkg;
    protected ArrayList<Uri> downloadedFilesPath = new ArrayList<>();
    protected int totalImages = 0;

    private boolean checkIfDownloaded(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.activity.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath());
        sb2.append("/");
        sb2.append(str);
        return new File(sb2.toString()).exists();
    }

    public static /* synthetic */ void eszJ2B0a(Activity activity, DialogInterface dialogInterface, int i10) {
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:com.android.providers.downloads"));
            activity.startActivity(intent);
        } catch (ActivityNotFoundException e10) {
            e10.getMessage();
            activity.startActivity(new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS"));
        }
    }

    private String getClipBoardText(Activity activity) {
        if (activity == null) {
            return null;
        }
        ClipboardManager clipboardManager = (ClipboardManager) activity.getSystemService("clipboard");
        if (!clipboardManager.hasPrimaryClip()) {
            return null;
        }
        ClipDescription primaryClipDescription = clipboardManager.getPrimaryClipDescription();
        ClipData primaryClip = clipboardManager.getPrimaryClip();
        if (primaryClip == null || primaryClipDescription == null || !primaryClipDescription.hasMimeType("text/plain")) {
            return null;
        }
        return String.valueOf(primaryClip.getItemAt(0).getText());
    }

    private String getImageName(String str, int i10) {
        return str + "_" + i10;
    }

    private int getImageWidth() {
        return 240;
    }

    public static boolean isApplicationInstalled(String str, PackageManager packageManager) {
        try {
            packageManager.getPackageInfo(str, 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static boolean isDownloadManagerEnabled(Activity activity) {
        int applicationEnabledSetting = activity.getPackageManager().getApplicationEnabledSetting("com.android.providers.downloads");
        if (applicationEnabledSetting != 2 && applicationEnabledSetting != 3 && applicationEnabledSetting != 4) {
            return true;
        }
        showWriteExternalStorageAlertDialog(activity);
        return false;
    }

    public static boolean isExternalStorageWritable() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    private void setClipBoardText(Activity activity, String str) {
        if (activity != null) {
            ((ClipboardManager) activity.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("ws_clip", str));
        }
    }

    private static void showWriteExternalStorageAlertDialog(final Activity activity) {
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setMessage(activity.getResources().getString(R.string.enable_download_manager_permission_alert_msg));
            builder.setPositiveButton(activity.getResources().getString(R.string.action_settings), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.dynamic.module.mall.communicator.util.LNd998w
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    ShareUtils.eszJ2B0a(activity, dialogInterface, i10);
                }
            });
            builder.setNegativeButton(activity.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.dynamic.module.mall.communicator.util.N1vNRFSd
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    ShareUtils.aXYSYCVY(dialogInterface, i10);
                }
            });
            builder.show();
        } catch (Exception unused) {
        }
    }

    private void startDownloadImages(final Activity activity, final String str) {
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.dynamic.module.mall.communicator.util.ShareUtils.1
            @Override // java.lang.Runnable
            public void run() {
                ShareUtils.this.startDownloader(activity, str);
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startDownloader(Activity activity, String str) {
        DownloadManager downloadManager;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.add(str);
        arrayList2.add(UUID.randomUUID().toString());
        if (arrayList.size() > 0) {
            boolean z10 = false;
            for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                if (!checkIfDownloaded(getImageName((String) arrayList2.get(i10), i10) + ".jpg")) {
                    z10 = true;
                }
            }
            if (isDownloadManagerEnabled(this.activity) && isExternalStorageWritable() && (downloadManager = (DownloadManager) this.activity.getSystemService(Item.CTA_URL_TYPE_DOWNLOAD)) != null) {
                this.activity.registerReceiver(this.onComplete, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    this.fileName = getImageName((String) arrayList2.get(i11), i11) + ".jpg";
                    String imageUrlWithScalingParameter = (String) arrayList.get(i11);
                    try {
                        imageUrlWithScalingParameter = getImageUrlWithScalingParameter(imageUrlWithScalingParameter, getImageWidth());
                        this.downloadUri = Uri.parse(imageUrlWithScalingParameter.replace(" ", "%20"));
                    } catch (Exception unused) {
                        this.downloadUri = Uri.parse(imageUrlWithScalingParameter);
                    }
                    if (z10) {
                        DownloadManager.Request request = new DownloadManager.Request(this.downloadUri);
                        request.setAllowedNetworkTypes(3);
                        request.setAllowedOverRoaming(true);
                        request.setTitle("Downloading... ");
                        request.setDescription("Downloading... ");
                        request.setVisibleInDownloadsUi(true);
                        request.setDestinationInExternalFilesDir(this.activity, Environment.DIRECTORY_DOWNLOADS, this.fileName);
                        Long lValueOf = Long.valueOf(downloadManager.enqueue(request));
                        this.refid = lValueOf;
                        this.refIdList.add(lValueOf);
                        Uri fileStoreURI = getFileStoreURI(this.fileName);
                        this.imageUri = fileStoreURI;
                        this.downloadedFilesPath.add(fileStoreURI);
                    } else {
                        Uri fileStoreURI2 = getFileStoreURI(this.fileName);
                        this.imageUri = fileStoreURI2;
                        this.downloadedFilesPath.add(fileStoreURI2);
                    }
                }
            }
            if (z10) {
                return;
            }
            preSharingTasks(SFMiYa.PAYTM_WALLET_VERTICAL_ID);
        }
    }

    public boolean downloadImages(String str, Activity activity, String str2, String str3) {
        this.activity = activity;
        this.shareAppPkg = str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(str3);
        if (!isPermitted()) {
            return false;
        }
        this.totalImages = arrayList.size();
        showDialog();
        this.refIdList = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        if (this.totalImages > 0) {
            for (int i10 = 0; i10 < this.totalImages; i10++) {
                arrayList2.add((String) arrayList.get(i10));
            }
        }
        setupData(str2, activity, str3);
        return true;
    }

    public void genericShare(Activity activity) {
        Intent intent = new Intent();
        boolean z10 = this.downloadedFilesPath.size() > 1;
        intent.setAction(z10 ? "android.intent.action.SEND_MULTIPLE" : "android.intent.action.SEND");
        if (z10) {
            intent.putParcelableArrayListExtra("android.intent.extra.STREAM", this.downloadedFilesPath);
        } else {
            intent.putExtra("android.intent.extra.STREAM", this.downloadedFilesPath.get(0));
        }
        intent.addFlags(1);
        intent.setType("image/*");
        intent.setType("text/plain");
        if (!TextUtils.isEmpty(this.shareAppPkg) && this.shareAppPkg.length() > 0) {
            intent.setPackage(this.shareAppPkg);
        }
        intent.putExtra("android.intent.extra.TEXT", getClipBoardText(activity));
        activity.startActivity(intent);
    }

    public Uri getFileStoreURI(String str) {
        return FileProvider.oZ7qYn(this.activity, this.activity.getPackageName() + ".provider", new File(this.activity.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath() + "/" + str));
    }

    public String getImageUrlWithScalingParameter(String str, int i10) {
        try {
            return Uri.parse(str).buildUpon().appendQueryParameter("imwidth", String.valueOf(Math.abs(i10))).build().toString();
        } catch (Exception unused) {
            return str;
        }
    }

    public boolean isPermitted() {
        if (!PermissionUtil.isElevanMigrated() || PermissionUtil.checkWriteExternalStoragePermission(this.activity)) {
            return true;
        }
        PermissionUtil.requestWriteExternalPermission(this.activity, TAG, "Share");
        return false;
    }

    public void preSharingTasks(long j10) {
        Activity activity;
        this.refIdList.remove(Long.valueOf(j10));
        handlePercentageProgress();
        if (!this.refIdList.isEmpty() || (activity = this.activity) == null) {
            return;
        }
        BroadcastReceiver broadcastReceiver = this.onComplete;
        if (broadcastReceiver != null) {
            activity.unregisterReceiver(broadcastReceiver);
        }
        removeDialog();
        startSharing();
    }

    public void removeDialog() {
        CJRAppUtility.removeProgressDialog();
    }

    public void setupData(String str, Activity activity, String str2) {
        setClipBoardText(this.activity, str);
        startDownloadImages(activity, str2);
    }

    public void showDialog() {
        Activity activity = this.activity;
        String string = activity.getResources().getString(R.string.please_wait_progress_msg);
        Boolean bool = Boolean.TRUE;
        CJRAppUtility.showProgressDialog(activity, string, bool, bool);
    }

    public void startSharing() {
        genericShare(this.activity);
    }

    public ShareUtils() {
        String str = qYkcJkCHDCbfS.PvAsCgLIl;
        this.shareAppPkg = str;
        this.imageUri = null;
        this.fileName = str;
        this.onComplete = new BroadcastReceiver() { // from class: net.one97.paytm.dynamic.module.mall.communicator.util.ShareUtils.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                ShareUtils.this.preSharingTasks(intent.getLongExtra("extra_download_id", -1L));
            }
        };
    }

    public void handlePercentageProgress() {
    }

    public static /* synthetic */ void aXYSYCVY(DialogInterface dialogInterface, int i10) {
    }
}

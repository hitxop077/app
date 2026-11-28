package com.paytm.network.download.data_source.database;

import androidx.room.Qq2TyU2J;
import com.paytm.network.download.domain.model.FileDownloadTrackerEntity;
import com.paytm.network.download.utils.FileDownloadStatus;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class FileDownloadTrackerDao_Impl implements FileDownloadTrackerDao {
    private final Qq2TyU2J __db;
    private final androidx.room.JQAVH __insertAdapterOfFileDownloadTrackerEntity = new androidx.room.JQAVH() { // from class: com.paytm.network.download.data_source.database.FileDownloadTrackerDao_Impl.1
        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `FileDownloadTrackerTable` (`uid`,`url`,`cacheKey`,`filePath`,`status`,`createdAt`,`updatedAt`,`lastAccessedAt`,`totalBytes`,`expiryTime`) VALUES (?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.JQAVH
        public void bind(subv8.LNd998w lNd998w, FileDownloadTrackerEntity fileDownloadTrackerEntity) {
            if (fileDownloadTrackerEntity.getUid() == null) {
                lNd998w.eImdmIyv(1);
            } else {
                lNd998w.sMxPLer(1, fileDownloadTrackerEntity.getUid().intValue());
            }
            if (fileDownloadTrackerEntity.getUrl() == null) {
                lNd998w.eImdmIyv(2);
            } else {
                lNd998w.mdZSo(2, fileDownloadTrackerEntity.getUrl());
            }
            if (fileDownloadTrackerEntity.getCacheKey() == null) {
                lNd998w.eImdmIyv(3);
            } else {
                lNd998w.mdZSo(3, fileDownloadTrackerEntity.getCacheKey());
            }
            if (fileDownloadTrackerEntity.getFilePath() == null) {
                lNd998w.eImdmIyv(4);
            } else {
                lNd998w.mdZSo(4, fileDownloadTrackerEntity.getFilePath());
            }
            lNd998w.mdZSo(5, FileDownloadTrackerDao_Impl.this.__FileDownloadStatus_enumToString(fileDownloadTrackerEntity.getStatus()));
            lNd998w.sMxPLer(6, fileDownloadTrackerEntity.getCreatedAt());
            lNd998w.sMxPLer(7, fileDownloadTrackerEntity.getUpdatedAt());
            lNd998w.sMxPLer(8, fileDownloadTrackerEntity.getLastAccessedAt());
            lNd998w.sMxPLer(9, fileDownloadTrackerEntity.getTotalBytes());
            lNd998w.sMxPLer(10, fileDownloadTrackerEntity.getExpiryTime());
        }
    };
    private final androidx.room.GU39Hcg __deleteAdapterOfFileDownloadTrackerEntity = new androidx.room.GU39Hcg() { // from class: com.paytm.network.download.data_source.database.FileDownloadTrackerDao_Impl.2
        @Override // androidx.room.GU39Hcg
        public String createQuery() {
            return "DELETE FROM `FileDownloadTrackerTable` WHERE `uid` = ?";
        }

        @Override // androidx.room.GU39Hcg
        public void bind(subv8.LNd998w lNd998w, FileDownloadTrackerEntity fileDownloadTrackerEntity) {
            if (fileDownloadTrackerEntity.getUid() == null) {
                lNd998w.eImdmIyv(1);
            } else {
                lNd998w.sMxPLer(1, fileDownloadTrackerEntity.getUid().intValue());
            }
        }
    };
    private final androidx.room.GU39Hcg __updateAdapterOfFileDownloadTrackerEntity = new androidx.room.GU39Hcg() { // from class: com.paytm.network.download.data_source.database.FileDownloadTrackerDao_Impl.3
        @Override // androidx.room.GU39Hcg
        public String createQuery() {
            return "UPDATE OR ABORT `FileDownloadTrackerTable` SET `uid` = ?,`url` = ?,`cacheKey` = ?,`filePath` = ?,`status` = ?,`createdAt` = ?,`updatedAt` = ?,`lastAccessedAt` = ?,`totalBytes` = ?,`expiryTime` = ? WHERE `uid` = ?";
        }

        @Override // androidx.room.GU39Hcg
        public void bind(subv8.LNd998w lNd998w, FileDownloadTrackerEntity fileDownloadTrackerEntity) {
            if (fileDownloadTrackerEntity.getUid() == null) {
                lNd998w.eImdmIyv(1);
            } else {
                lNd998w.sMxPLer(1, fileDownloadTrackerEntity.getUid().intValue());
            }
            if (fileDownloadTrackerEntity.getUrl() == null) {
                lNd998w.eImdmIyv(2);
            } else {
                lNd998w.mdZSo(2, fileDownloadTrackerEntity.getUrl());
            }
            if (fileDownloadTrackerEntity.getCacheKey() == null) {
                lNd998w.eImdmIyv(3);
            } else {
                lNd998w.mdZSo(3, fileDownloadTrackerEntity.getCacheKey());
            }
            if (fileDownloadTrackerEntity.getFilePath() == null) {
                lNd998w.eImdmIyv(4);
            } else {
                lNd998w.mdZSo(4, fileDownloadTrackerEntity.getFilePath());
            }
            lNd998w.mdZSo(5, FileDownloadTrackerDao_Impl.this.__FileDownloadStatus_enumToString(fileDownloadTrackerEntity.getStatus()));
            lNd998w.sMxPLer(6, fileDownloadTrackerEntity.getCreatedAt());
            lNd998w.sMxPLer(7, fileDownloadTrackerEntity.getUpdatedAt());
            lNd998w.sMxPLer(8, fileDownloadTrackerEntity.getLastAccessedAt());
            lNd998w.sMxPLer(9, fileDownloadTrackerEntity.getTotalBytes());
            lNd998w.sMxPLer(10, fileDownloadTrackerEntity.getExpiryTime());
            if (fileDownloadTrackerEntity.getUid() == null) {
                lNd998w.eImdmIyv(11);
            } else {
                lNd998w.sMxPLer(11, fileDownloadTrackerEntity.getUid().intValue());
            }
        }
    };

    /* JADX INFO: renamed from: com.paytm.network.download.data_source.database.FileDownloadTrackerDao_Impl$4, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$paytm$network$download$utils$FileDownloadStatus;

        static {
            int[] iArr = new int[FileDownloadStatus.values().length];
            $SwitchMap$com$paytm$network$download$utils$FileDownloadStatus = iArr;
            try {
                iArr[FileDownloadStatus.STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$paytm$network$download$utils$FileDownloadStatus[FileDownloadStatus.IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$paytm$network$download$utils$FileDownloadStatus[FileDownloadStatus.IN_QUEUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$paytm$network$download$utils$FileDownloadStatus[FileDownloadStatus.COMPLETED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$paytm$network$download$utils$FileDownloadStatus[FileDownloadStatus.FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$paytm$network$download$utils$FileDownloadStatus[FileDownloadStatus.CANCELLED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public FileDownloadTrackerDao_Impl(Qq2TyU2J qq2TyU2J) {
        this.__db = qq2TyU2J;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String __FileDownloadStatus_enumToString(FileDownloadStatus fileDownloadStatus) {
        switch (AnonymousClass4.$SwitchMap$com$paytm$network$download$utils$FileDownloadStatus[fileDownloadStatus.ordinal()]) {
            case 1:
                return "STARTED";
            case 2:
                return "IN_PROGRESS";
            case 3:
                return "IN_QUEUE";
            case 4:
                return "COMPLETED";
            case 5:
                return "FAILED";
            case 6:
                return "CANCELLED";
            default:
                throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + fileDownloadStatus);
        }
    }

    private FileDownloadStatus __FileDownloadStatus_stringToEnum(String str) {
        str.getClass();
        switch (str) {
            case "STARTED":
                return FileDownloadStatus.STARTED;
            case "CANCELLED":
                return FileDownloadStatus.CANCELLED;
            case "IN_PROGRESS":
                return FileDownloadStatus.IN_PROGRESS;
            case "COMPLETED":
                return FileDownloadStatus.COMPLETED;
            case "IN_QUEUE":
                return FileDownloadStatus.IN_QUEUE;
            case "FAILED":
                return FileDownloadStatus.FAILED;
            default:
                throw new IllegalArgumentException("Can't convert value to enum, unknown value: ".concat(str));
        }
    }

    public static /* synthetic */ Long dUI84(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT SUM(totalBytes) FROM FileDownloadTrackerTable");
        try {
            return (!lNd998wIqeJCB.iQJlO() || lNd998wIqeJCB.isNull(0)) ? null : Long.valueOf(lNd998wIqeJCB.getLong(0));
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ Unit ivfTYNl(long j10, int i10, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("UPDATE FileDownloadTrackerTable SET totalBytes = ? WHERE uid = ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            lNd998wIqeJCB.sMxPLer(2, i10);
            lNd998wIqeJCB.iQJlO();
            return Unit.INSTANCE;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$delete$1(FileDownloadTrackerEntity fileDownloadTrackerEntity, subv8.AAnYcst aAnYcst) {
        return Integer.valueOf(this.__deleteAdapterOfFileDownloadTrackerEntity.handle(aAnYcst, fileDownloadTrackerEntity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$deleteGivenList$2(List list, subv8.AAnYcst aAnYcst) {
        return Integer.valueOf(this.__deleteAdapterOfFileDownloadTrackerEntity.handleMultiple(aAnYcst, list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$findExpiredRecords$6(long j10, subv8.AAnYcst aAnYcst) throws Throwable {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM FileDownloadTrackerTable WHERE expiryTime < ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, AddMoneyConstants.KEY_UID);
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "url");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "cacheKey");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "filePath");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "status");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, PayUtility.CREATED_AT);
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "updatedAt");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "lastAccessedAt");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "totalBytes");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "expiryTime");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                try {
                    arrayList.add(new FileDownloadTrackerEntity(lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp)), lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2), lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3), lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp4), __FileDownloadStatus_stringToEnum(lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5)), lNd998wIqeJCB.getLong(iZDWsfFRp6), lNd998wIqeJCB.getLong(iZDWsfFRp7), lNd998wIqeJCB.getLong(iZDWsfFRp8), lNd998wIqeJCB.getLong(iZDWsfFRp9), lNd998wIqeJCB.getLong(iZDWsfFRp10)));
                } catch (Throwable th2) {
                    th = th2;
                    lNd998wIqeJCB.close();
                    throw th;
                }
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getRecordArrangedByLastAccessedAt$7(subv8.AAnYcst aAnYcst) throws Throwable {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM FileDownloadTrackerTable ORDER BY lastAccessedAt");
        try {
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, AddMoneyConstants.KEY_UID);
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "url");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "cacheKey");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "filePath");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "status");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, PayUtility.CREATED_AT);
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "updatedAt");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "lastAccessedAt");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "totalBytes");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "expiryTime");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                try {
                    arrayList.add(new FileDownloadTrackerEntity(lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp)), lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2), lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3), lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp4), __FileDownloadStatus_stringToEnum(lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5)), lNd998wIqeJCB.getLong(iZDWsfFRp6), lNd998wIqeJCB.getLong(iZDWsfFRp7), lNd998wIqeJCB.getLong(iZDWsfFRp8), lNd998wIqeJCB.getLong(iZDWsfFRp9), lNd998wIqeJCB.getLong(iZDWsfFRp10)));
                } catch (Throwable th2) {
                    th = th2;
                    lNd998wIqeJCB.close();
                    throw th;
                }
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ FileDownloadTrackerEntity lambda$getRecordUsingPath$5(String str, subv8.AAnYcst aAnYcst) throws Throwable {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM FileDownloadTrackerTable WHERE filePath = ? LIMIT 1");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, AddMoneyConstants.KEY_UID);
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "url");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "cacheKey");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "filePath");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "status");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, PayUtility.CREATED_AT);
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "updatedAt");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "lastAccessedAt");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "totalBytes");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "expiryTime");
            FileDownloadTrackerEntity fileDownloadTrackerEntity = null;
            if (lNd998wIqeJCB.iQJlO()) {
                try {
                    fileDownloadTrackerEntity = new FileDownloadTrackerEntity(lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp)), lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2), lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3), lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp4), __FileDownloadStatus_stringToEnum(lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5)), lNd998wIqeJCB.getLong(iZDWsfFRp6), lNd998wIqeJCB.getLong(iZDWsfFRp7), lNd998wIqeJCB.getLong(iZDWsfFRp8), lNd998wIqeJCB.getLong(iZDWsfFRp9), lNd998wIqeJCB.getLong(iZDWsfFRp10));
                } catch (Throwable th2) {
                    th = th2;
                    lNd998wIqeJCB.close();
                    throw th;
                }
            }
            lNd998wIqeJCB.close();
            return fileDownloadTrackerEntity;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ FileDownloadTrackerEntity lambda$getRecordUsingUrl$4(String str, String str2, subv8.AAnYcst aAnYcst) throws Throwable {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM FileDownloadTrackerTable WHERE url = ? AND cacheKey is ? LIMIT 1");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            if (str2 == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.mdZSo(2, str2);
            }
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, AddMoneyConstants.KEY_UID);
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "url");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "cacheKey");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "filePath");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "status");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, PayUtility.CREATED_AT);
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "updatedAt");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "lastAccessedAt");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "totalBytes");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "expiryTime");
            FileDownloadTrackerEntity fileDownloadTrackerEntity = null;
            if (lNd998wIqeJCB.iQJlO()) {
                try {
                    fileDownloadTrackerEntity = new FileDownloadTrackerEntity(lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp)), lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2), lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3), lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp4), __FileDownloadStatus_stringToEnum(lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5)), lNd998wIqeJCB.getLong(iZDWsfFRp6), lNd998wIqeJCB.getLong(iZDWsfFRp7), lNd998wIqeJCB.getLong(iZDWsfFRp8), lNd998wIqeJCB.getLong(iZDWsfFRp9), lNd998wIqeJCB.getLong(iZDWsfFRp10));
                } catch (Throwable th2) {
                    th = th2;
                    lNd998wIqeJCB.close();
                    throw th;
                }
            }
            lNd998wIqeJCB.close();
            return fileDownloadTrackerEntity;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getRecordsLimitedByTotalBytes$8(long j10, subv8.AAnYcst aAnYcst) throws Throwable {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM FileDownloadTrackerTable WHERE (SELECT SUM(totalBytes) FROM FileDownloadTrackerTable AS sum_table WHERE sum_table.totalBytes <= FileDownloadTrackerTable.totalBytes) <= ? ORDER BY lastAccessedAt");
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, AddMoneyConstants.KEY_UID);
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "url");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "cacheKey");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "filePath");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "status");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, PayUtility.CREATED_AT);
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "updatedAt");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "lastAccessedAt");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "totalBytes");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "expiryTime");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                try {
                    arrayList.add(new FileDownloadTrackerEntity(lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp)), lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2), lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3), lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp4), __FileDownloadStatus_stringToEnum(lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5)), lNd998wIqeJCB.getLong(iZDWsfFRp6), lNd998wIqeJCB.getLong(iZDWsfFRp7), lNd998wIqeJCB.getLong(iZDWsfFRp8), lNd998wIqeJCB.getLong(iZDWsfFRp9), lNd998wIqeJCB.getLong(iZDWsfFRp10)));
                } catch (Throwable th2) {
                    th = th2;
                    lNd998wIqeJCB.close();
                    throw th;
                }
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$insert$0(FileDownloadTrackerEntity fileDownloadTrackerEntity, subv8.AAnYcst aAnYcst) {
        this.__insertAdapterOfFileDownloadTrackerEntity.insert(aAnYcst, fileDownloadTrackerEntity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$updateFileData$3(FileDownloadTrackerEntity fileDownloadTrackerEntity, subv8.AAnYcst aAnYcst) {
        return Integer.valueOf(this.__updateAdapterOfFileDownloadTrackerEntity.handle(aAnYcst, fileDownloadTrackerEntity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$updateStatus$12(FileDownloadStatus fileDownloadStatus, int i10, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("UPDATE FileDownloadTrackerTable SET status = ? WHERE uid = ?");
        try {
            lNd998wIqeJCB.mdZSo(1, __FileDownloadStatus_enumToString(fileDownloadStatus));
            lNd998wIqeJCB.sMxPLer(2, i10);
            lNd998wIqeJCB.iQJlO();
            return Integer.valueOf(androidx.room.util.Bv3FS.aXYSYCVY(aAnYcst));
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Unit mTWLV(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM FileDownloadTrackerTable WHERE filePath = ?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            lNd998wIqeJCB.iQJlO();
            Unit unit = Unit.INSTANCE;
            lNd998wIqeJCB.close();
            return unit;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ Unit oZ7qYn(long j10, int i10, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("UPDATE FileDownloadTrackerTable SET lastAccessedAt = ? WHERE uid = ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            lNd998wIqeJCB.sMxPLer(2, i10);
            lNd998wIqeJCB.iQJlO();
            return Unit.INSTANCE;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Unit q1ORKN(String str, int i10, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("UPDATE FileDownloadTrackerTable SET filePath = ? WHERE uid = ?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            lNd998wIqeJCB.sMxPLer(2, i10);
            lNd998wIqeJCB.iQJlO();
            Unit unit = Unit.INSTANCE;
            lNd998wIqeJCB.close();
            return unit;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ Integer qLLw0g(String str, String str2, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM FileDownloadTrackerTable WHERE url = ? AND cacheKey is ?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            if (str2 == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.mdZSo(2, str2);
            }
            lNd998wIqeJCB.iQJlO();
            Integer numValueOf = Integer.valueOf(androidx.room.util.Bv3FS.aXYSYCVY(aAnYcst));
            lNd998wIqeJCB.close();
            return numValueOf;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    @Override // com.paytm.network.download.data_source.database.FileDownloadTrackerDao
    public Object delete(final FileDownloadTrackerEntity fileDownloadTrackerEntity, Continuation<? super Integer> continuation) {
        fileDownloadTrackerEntity.getClass();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.__db, false, true, new Function1() { // from class: com.paytm.network.download.data_source.database.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.lambda$delete$1(fileDownloadTrackerEntity, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.network.download.data_source.database.FileDownloadTrackerDao
    public Object deleteGivenList(final List<FileDownloadTrackerEntity> list, Continuation<? super Integer> continuation) {
        list.getClass();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.__db, false, true, new Function1() { // from class: com.paytm.network.download.data_source.database.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.lambda$deleteGivenList$2(list, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.network.download.data_source.database.FileDownloadTrackerDao
    public Object deleteRecord(final String str, Continuation<? super Unit> continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.__db, false, true, new Function1() { // from class: com.paytm.network.download.data_source.database.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FileDownloadTrackerDao_Impl.mTWLV(str, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.network.download.data_source.database.FileDownloadTrackerDao
    public Object findExpiredRecords(final long j10, Continuation<? super List<FileDownloadTrackerEntity>> continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.__db, true, false, new Function1() { // from class: com.paytm.network.download.data_source.database.VVpVRy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.lambda$findExpiredRecords$6(j10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.network.download.data_source.database.FileDownloadTrackerDao
    public Object getOccupiedSpace(Continuation<? super Long> continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.__db, true, false, new Function1() { // from class: com.paytm.network.download.data_source.database.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FileDownloadTrackerDao_Impl.dUI84((subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.network.download.data_source.database.FileDownloadTrackerDao
    public Object getRecordArrangedByLastAccessedAt(Continuation<? super List<FileDownloadTrackerEntity>> continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.__db, true, false, new Function1() { // from class: com.paytm.network.download.data_source.database.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.lambda$getRecordArrangedByLastAccessedAt$7((subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.network.download.data_source.database.FileDownloadTrackerDao
    public Object getRecordUsingPath(final String str, Continuation<? super FileDownloadTrackerEntity> continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.__db, true, false, new Function1() { // from class: com.paytm.network.download.data_source.database.U080F
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.lambda$getRecordUsingPath$5(str, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.network.download.data_source.database.FileDownloadTrackerDao
    public Object getRecordUsingUrl(final String str, final String str2, Continuation<? super FileDownloadTrackerEntity> continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.__db, true, false, new Function1() { // from class: com.paytm.network.download.data_source.database.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.lambda$getRecordUsingUrl$4(str, str2, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.network.download.data_source.database.FileDownloadTrackerDao
    public Object getRecordsLimitedByTotalBytes(final long j10, Continuation<? super List<FileDownloadTrackerEntity>> continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.__db, true, false, new Function1() { // from class: com.paytm.network.download.data_source.database.VI3TfJlk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.lambda$getRecordsLimitedByTotalBytes$8(j10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.network.download.data_source.database.FileDownloadTrackerDao
    public Object insert(final FileDownloadTrackerEntity fileDownloadTrackerEntity, Continuation<? super Unit> continuation) {
        fileDownloadTrackerEntity.getClass();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.__db, false, true, new Function1() { // from class: com.paytm.network.download.data_source.database.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.lambda$insert$0(fileDownloadTrackerEntity, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.network.download.data_source.database.FileDownloadTrackerDao
    public Object updateFileData(final FileDownloadTrackerEntity fileDownloadTrackerEntity, Continuation<? super Integer> continuation) {
        fileDownloadTrackerEntity.getClass();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.__db, false, true, new Function1() { // from class: com.paytm.network.download.data_source.database.Bv3FS
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.lambda$updateFileData$3(fileDownloadTrackerEntity, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.network.download.data_source.database.FileDownloadTrackerDao
    public Object updateFilePath(final int i10, final String str, Continuation<? super Unit> continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.__db, false, true, new Function1() { // from class: com.paytm.network.download.data_source.database.SFMiYa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FileDownloadTrackerDao_Impl.q1ORKN(str, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.network.download.data_source.database.FileDownloadTrackerDao
    public Object updateLastAccessedAt(final int i10, final long j10, Continuation<? super Unit> continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.__db, false, true, new Function1() { // from class: com.paytm.network.download.data_source.database.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FileDownloadTrackerDao_Impl.oZ7qYn(j10, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.network.download.data_source.database.FileDownloadTrackerDao
    public Object updateStatus(final int i10, final FileDownloadStatus fileDownloadStatus, Continuation<? super Integer> continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.__db, false, true, new Function1() { // from class: com.paytm.network.download.data_source.database.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.lambda$updateStatus$12(fileDownloadStatus, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.network.download.data_source.database.FileDownloadTrackerDao
    public Object updateTotalBytes(final int i10, final long j10, Continuation<? super Unit> continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.__db, false, true, new Function1() { // from class: com.paytm.network.download.data_source.database.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FileDownloadTrackerDao_Impl.ivfTYNl(j10, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.network.download.data_source.database.FileDownloadTrackerDao
    public Object delete(final String str, final String str2, Continuation<? super Integer> continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.__db, false, true, new Function1() { // from class: com.paytm.network.download.data_source.database.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FileDownloadTrackerDao_Impl.qLLw0g(str, str2, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }
}

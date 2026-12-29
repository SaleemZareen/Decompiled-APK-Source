package com.google.android.gms.internal.drive;

import com.google.android.gms.drive.DriveContents;
import com.google.android.gms.drive.DriveFolder;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.ExecutionOptions;
import com.google.android.gms.drive.MetadataChangeSet;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends l0 implements DriveFolder {
    public b0(DriveId driveId) {
        super(driveId);
    }

    static int g(DriveContents driveContents, com.google.android.gms.drive.metadata.internal.j jVar) {
        if (driveContents == null) {
            return (jVar == null || !jVar.b()) ? 1 : 0;
        }
        int iA2 = driveContents.a().a2();
        driveContents.b();
        return iA2;
    }

    static void h(MetadataChangeSet metadataChangeSet) {
        if (metadataChangeSet == null) {
            throw new IllegalArgumentException("MetadataChangeSet must be provided.");
        }
        com.google.android.gms.drive.metadata.internal.j jVarC = com.google.android.gms.drive.metadata.internal.j.c(metadataChangeSet.a());
        if (jVarC != null) {
            if (!((jVarC.b() || jVarC.a()) ? false : true)) {
                throw new IllegalArgumentException("May not create shortcut files using this method. Use DriveFolder.createShortcutFile() instead.");
            }
        }
    }

    @Override // com.google.android.gms.drive.DriveFolder
    public final com.google.android.gms.common.api.e<DriveFolder.DriveFileResult> b(com.google.android.gms.common.api.d dVar, MetadataChangeSet metadataChangeSet, DriveContents driveContents) {
        return f(dVar, metadataChangeSet, driveContents, null);
    }

    @Override // com.google.android.gms.drive.DriveFolder
    public final com.google.android.gms.common.api.e<DriveFolder.DriveFolderResult> c(com.google.android.gms.common.api.d dVar, MetadataChangeSet metadataChangeSet) {
        if (metadataChangeSet == null) {
            throw new IllegalArgumentException("MetadataChangeSet must be provided.");
        }
        if (metadataChangeSet.a() == null || metadataChangeSet.a().equals("application/vnd.google-apps.folder")) {
            return dVar.h(new d0(this, dVar, metadataChangeSet));
        }
        throw new IllegalArgumentException("The mimetype must be of type application/vnd.google-apps.folder");
    }

    public final com.google.android.gms.common.api.e<DriveFolder.DriveFileResult> f(com.google.android.gms.common.api.d dVar, MetadataChangeSet metadataChangeSet, DriveContents driveContents, ExecutionOptions executionOptions) {
        if (executionOptions == null) {
            executionOptions = new ExecutionOptions.Builder().a();
        }
        ExecutionOptions executionOptions2 = executionOptions;
        if (executionOptions2.e() != 0) {
            throw new IllegalStateException("May not set a conflict strategy for new file creation.");
        }
        if (metadataChangeSet == null) {
            throw new IllegalArgumentException("MetadataChangeSet must be provided.");
        }
        com.google.android.gms.drive.metadata.internal.j jVarC = com.google.android.gms.drive.metadata.internal.j.c(metadataChangeSet.a());
        if (jVarC != null && jVarC.a()) {
            throw new IllegalArgumentException("May not create folders using this method. Use DriveFolder.createFolder() instead of mime type application/vnd.google-apps.folder");
        }
        if (executionOptions2 == null) {
            throw new IllegalArgumentException("ExecutionOptions must be provided");
        }
        executionOptions2.a(dVar);
        if (driveContents != null) {
            if (!(driveContents instanceof u)) {
                throw new IllegalArgumentException("Only DriveContents obtained from the Drive API are accepted.");
            }
            if (driveContents.d() != null) {
                throw new IllegalArgumentException("Only DriveContents obtained through DriveApi.newDriveContents are accepted for file creation.");
            }
            if (driveContents.c()) {
                throw new IllegalArgumentException("DriveContents are already closed.");
            }
        }
        h(metadataChangeSet);
        int iG = g(driveContents, com.google.android.gms.drive.metadata.internal.j.c(metadataChangeSet.a()));
        com.google.android.gms.drive.metadata.internal.j jVarC2 = com.google.android.gms.drive.metadata.internal.j.c(metadataChangeSet.a());
        return dVar.h(new c0(this, dVar, metadataChangeSet, iG, (jVarC2 == null || !jVarC2.b()) ? 0 : 1, executionOptions2));
    }
}

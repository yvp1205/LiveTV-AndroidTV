.class public abstract La1/e;
.super Landroid/app/Activity;
.source "SourceFile"

# interfaces
.implements La1/h;
.implements Landroidx/lifecycle/i;


# static fields
.field public static final e:I


# instance fields
.field public a:Z

.field public b:La1/i;

.field public final c:Landroidx/lifecycle/j;

.field public final d:Landroid/window/OnBackInvokedCallback;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Landroid/view/View;->generateViewId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sput v0, La1/e;->e:I

    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, La1/e;->a:Z

    .line 6
    .line 7
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 8
    .line 9
    const/16 v1, 0x21

    .line 10
    .line 11
    if-ge v0, v1, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/16 v1, 0x22

    .line 16
    .line 17
    if-lt v0, v1, :cond_1

    .line 18
    .line 19
    new-instance v0, La1/d;

    .line 20
    .line 21
    invoke-direct {v0, p0}, La1/d;-><init>(La1/e;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    new-instance v0, La1/c;

    .line 26
    .line 27
    invoke-direct {v0, p0}, La1/c;-><init>(La1/e;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    iput-object v0, p0, La1/e;->d:Landroid/window/OnBackInvokedCallback;

    .line 31
    .line 32
    new-instance v0, Landroidx/lifecycle/j;

    .line 33
    .line 34
    invoke-direct {v0, p0}, Landroidx/lifecycle/j;-><init>(Landroidx/lifecycle/i;)V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, La1/e;->c:Landroidx/lifecycle/j;

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final a()Landroidx/lifecycle/j;
    .locals 1

    .line 1
    iget-object v0, p0, La1/e;->c:Landroidx/lifecycle/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v0, v0, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, 0x2

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "android.intent.action.RUN"

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Landroid/content/Intent;->getDataString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    return-object v0

    .line 38
    :cond_0
    const/4 v0, 0x0

    .line 39
    return-object v0
.end method

.method public final c()I
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "background_mode"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_3

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    const-string v1, "opaque"

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    const/4 v0, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const-string v1, "transparent"

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    const/4 v0, 0x2

    .line 42
    :goto_0
    return v0

    .line 43
    :cond_1
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 44
    .line 45
    const-string v2, "No enum constant io.flutter.embedding.android.FlutterActivityLaunchConfigs.BackgroundMode."

    .line 46
    .line 47
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw v1

    .line 55
    :cond_2
    new-instance v0, Ljava/lang/NullPointerException;

    .line 56
    .line 57
    const-string v1, "Name is null"

    .line 58
    .line 59
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw v0

    .line 63
    :cond_3
    const/4 v0, 0x1

    .line 64
    return v0
.end method

.method public final d()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "cached_engine_id"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final e()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "dart_entrypoint"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0

    .line 22
    :cond_0
    :try_start_0
    invoke-virtual {p0}, La1/e;->g()Landroid/os/Bundle;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    const-string v1, "io.flutter.Entrypoint"

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v0, 0x0

    .line 36
    :goto_0
    if-eqz v0, :cond_2

    .line 37
    .line 38
    return-object v0

    .line 39
    :catch_0
    :cond_2
    const-string v0, "main"

    .line 40
    .line 41
    return-object v0
.end method

.method public final f()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "route"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0

    .line 22
    :cond_0
    :try_start_0
    invoke-virtual {p0}, La1/e;->g()Landroid/os/Bundle;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    const-string v1, "io.flutter.InitialRoute"

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    return-object v0

    .line 35
    :catch_0
    :cond_1
    const/4 v0, 0x0

    .line 36
    return-object v0
.end method

.method public final g()Landroid/os/Bundle;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroid/app/Activity;->getComponentName()Landroid/content/ComponentName;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/16 v2, 0x80

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Landroid/content/pm/PackageManager;->getActivityInfo(Landroid/content/ComponentName;I)Landroid/content/pm/ActivityInfo;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v0, v0, Landroid/content/pm/ActivityInfo;->metaData:Landroid/os/Bundle;

    .line 16
    .line 17
    return-object v0
.end method

.method public final h(Z)V
    .locals 2

    .line 1
    const/16 v0, 0x21

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-boolean v1, p0, La1/e;->a:Z

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 10
    .line 11
    if-lt p1, v0, :cond_1

    .line 12
    .line 13
    invoke-static {p0}, La1/b;->e(La1/e;)Landroid/window/OnBackInvokedDispatcher;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object v0, p0, La1/e;->d:Landroid/window/OnBackInvokedCallback;

    .line 18
    .line 19
    invoke-static {p1, v0}, La1/b;->o(Landroid/window/OnBackInvokedDispatcher;Landroid/window/OnBackInvokedCallback;)V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    iput-boolean p1, p0, La1/e;->a:Z

    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    if-nez p1, :cond_1

    .line 27
    .line 28
    iget-boolean p1, p0, La1/e;->a:Z

    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 33
    .line 34
    if-lt p1, v0, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, La1/b;->e(La1/e;)Landroid/window/OnBackInvokedDispatcher;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iget-object v0, p0, La1/e;->d:Landroid/window/OnBackInvokedCallback;

    .line 41
    .line 42
    invoke-static {p1, v0}, La1/b;->s(Landroid/window/OnBackInvokedDispatcher;Landroid/window/OnBackInvokedCallback;)V

    .line 43
    .line 44
    .line 45
    const/4 p1, 0x0

    .line 46
    iput-boolean p1, p0, La1/e;->a:Z

    .line 47
    .line 48
    :cond_1
    return-void
.end method

.method public final i()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const-string v2, "destroy_engine_with_activity"

    .line 7
    .line 8
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-virtual {p0}, La1/e;->d()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    iget-object v1, p0, La1/e;->b:La1/i;

    .line 19
    .line 20
    iget-boolean v1, v1, La1/i;->g:Z

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/4 v1, 0x1

    .line 30
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    :cond_1
    :goto_0
    return v0
.end method

.method public final j()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "enable_state_restoration"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0

    .line 23
    :cond_0
    invoke-virtual {p0}, La1/e;->d()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    return v2

    .line 30
    :cond_1
    const/4 v0, 0x1

    .line 31
    return v0
.end method

.method public final k(Ljava/lang/String;)Z
    .locals 5

    .line 1
    iget-object v0, p0, La1/e;->b:La1/i;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, " "

    .line 5
    .line 6
    const-string v3, "FlutterActivity "

    .line 7
    .line 8
    const-string v4, "FlutterActivity"

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    new-instance v0, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p1, " called after release."

    .line 31
    .line 32
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-static {v4, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    return v1

    .line 43
    :cond_0
    iget-boolean v0, v0, La1/i;->j:Z

    .line 44
    .line 45
    if-nez v0, :cond_1

    .line 46
    .line 47
    new-instance v0, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string p1, " called after detach."

    .line 66
    .line 67
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-static {v4, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 75
    .line 76
    .line 77
    return v1

    .line 78
    :cond_1
    const/4 p1, 0x1

    .line 79
    return p1
.end method

.method public final onActivityResult(IILandroid/content/Intent;)V
    .locals 2

    .line 1
    const-string v0, "onActivityResult"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, La1/e;->k(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    iget-object v0, p0, La1/e;->b:La1/i;

    .line 10
    .line 11
    invoke-virtual {v0}, La1/i;->c()V

    .line 12
    .line 13
    .line 14
    iget-object v1, v0, La1/i;->b:Lb1/c;

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    iget-object v0, v0, La1/i;->b:Lb1/c;

    .line 22
    .line 23
    iget-object v0, v0, Lb1/c;->d:LC0/b;

    .line 24
    .line 25
    invoke-virtual {v0}, LC0/b;->f()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    const-string v1, "FlutterEngineConnectionRegistry#onActivityResult"

    .line 32
    .line 33
    invoke-static {v1}, Lt1/a;->b(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :try_start_0
    iget-object v0, v0, LC0/b;->h:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v0, LE/l;

    .line 39
    .line 40
    invoke-virtual {v0, p1, p2, p3}, LE/l;->d(IILandroid/content/Intent;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    .line 43
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :catchall_0
    move-exception p1

    .line 48
    :try_start_1
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :catchall_1
    move-exception p2

    .line 53
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 54
    .line 55
    .line 56
    :goto_0
    throw p1

    .line 57
    :cond_0
    const-string p1, "FlutterEngineCxnRegstry"

    .line 58
    .line 59
    const-string p2, "Attempted to notify ActivityAware plugins of onActivityResult, but no Activity was attached."

    .line 60
    .line 61
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_1
    const-string p1, "FlutterActivityAndFragmentDelegate"

    .line 66
    .line 67
    const-string p2, "onActivityResult() invoked before FlutterFragment was attached to an Activity."

    .line 68
    .line 69
    invoke-static {p1, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    :cond_2
    return-void
.end method

.method public final onBackPressed()V
    .locals 3

    .line 1
    const-string v0, "onBackPressed"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, La1/e;->k(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, La1/e;->b:La1/i;

    .line 10
    .line 11
    invoke-virtual {v0}, La1/i;->c()V

    .line 12
    .line 13
    .line 14
    iget-object v0, v0, La1/i;->b:Lb1/c;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v0, v0, Lb1/c;->i:Lk1/a;

    .line 19
    .line 20
    iget-object v0, v0, Lk1/a;->a:Ll1/i;

    .line 21
    .line 22
    const-string v1, "popRoute"

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-virtual {v0, v1, v2, v2}, Ll1/i;->a(Ljava/lang/String;Ljava/lang/Object;Lk1/k;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    const-string v0, "FlutterActivityAndFragmentDelegate"

    .line 30
    .line 31
    const-string v1, "Invoked onBackPressed() before FlutterFragment was attached to an Activity."

    .line 32
    .line 33
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 34
    .line 35
    .line 36
    :cond_1
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {v1}, La1/e;->g()Landroid/os/Bundle;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    const-string v3, "io.flutter.embedding.android.NormalTheme"

    .line 12
    .line 13
    const/4 v4, -0x1

    .line 14
    invoke-virtual {v2, v3, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eq v2, v4, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Landroid/content/Context;->setTheme(I)V
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catch_0
    const-string v2, "FlutterActivity"

    .line 25
    .line 26
    const-string v3, "Could not read meta-data for FlutterActivity. Using the launch theme as normal theme."

    .line 27
    .line 28
    invoke-static {v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    :cond_0
    :goto_0
    invoke-super/range {p0 .. p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 32
    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    const-string v2, "enableOnBackInvokedCallbackState"

    .line 37
    .line 38
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    invoke-virtual {v1, v2}, La1/e;->h(Z)V

    .line 43
    .line 44
    .line 45
    :cond_1
    new-instance v2, La1/i;

    .line 46
    .line 47
    invoke-direct {v2, v1}, La1/i;-><init>(La1/e;)V

    .line 48
    .line 49
    .line 50
    iput-object v2, v1, La1/e;->b:La1/i;

    .line 51
    .line 52
    invoke-virtual {v2}, La1/i;->c()V

    .line 53
    .line 54
    .line 55
    iget-object v3, v2, La1/i;->b:Lb1/c;

    .line 56
    .line 57
    const/4 v4, 0x0

    .line 58
    const/4 v5, 0x0

    .line 59
    const/4 v6, 0x1

    .line 60
    if-nez v3, :cond_29

    .line 61
    .line 62
    iget-object v3, v2, La1/i;->a:La1/e;

    .line 63
    .line 64
    invoke-virtual {v3}, La1/e;->d()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    if-eqz v3, :cond_4

    .line 69
    .line 70
    sget-object v7, Lb1/i;->c:Lb1/i;

    .line 71
    .line 72
    if-nez v7, :cond_2

    .line 73
    .line 74
    new-instance v7, Lb1/i;

    .line 75
    .line 76
    invoke-direct {v7, v6}, Lb1/i;-><init>(I)V

    .line 77
    .line 78
    .line 79
    sput-object v7, Lb1/i;->c:Lb1/i;

    .line 80
    .line 81
    :cond_2
    sget-object v7, Lb1/i;->c:Lb1/i;

    .line 82
    .line 83
    iget-object v7, v7, Lb1/i;->a:Ljava/util/HashMap;

    .line 84
    .line 85
    invoke-virtual {v7, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    check-cast v7, Lb1/c;

    .line 90
    .line 91
    iput-object v7, v2, La1/i;->b:Lb1/c;

    .line 92
    .line 93
    iput-boolean v6, v2, La1/i;->g:Z

    .line 94
    .line 95
    if-eqz v7, :cond_3

    .line 96
    .line 97
    goto/16 :goto_7

    .line 98
    .line 99
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 100
    .line 101
    new-instance v2, Ljava/lang/StringBuilder;

    .line 102
    .line 103
    const-string v4, "The requested cached FlutterEngine did not exist in the FlutterEngineCache: \'"

    .line 104
    .line 105
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    const-string v3, "\'"

    .line 112
    .line 113
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    throw v0

    .line 124
    :cond_4
    iget-object v3, v2, La1/i;->a:La1/e;

    .line 125
    .line 126
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 127
    .line 128
    .line 129
    iput-object v4, v2, La1/i;->b:Lb1/c;

    .line 130
    .line 131
    iget-object v3, v2, La1/i;->a:La1/e;

    .line 132
    .line 133
    invoke-virtual {v3}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    const-string v7, "cached_engine_group_id"

    .line 138
    .line 139
    invoke-virtual {v3, v7}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    if-eqz v3, :cond_8

    .line 144
    .line 145
    sget-object v7, Lb1/i;->b:Lb1/i;

    .line 146
    .line 147
    if-nez v7, :cond_6

    .line 148
    .line 149
    const-class v7, Lb1/i;

    .line 150
    .line 151
    monitor-enter v7

    .line 152
    :try_start_1
    sget-object v8, Lb1/i;->b:Lb1/i;

    .line 153
    .line 154
    if-nez v8, :cond_5

    .line 155
    .line 156
    new-instance v8, Lb1/i;

    .line 157
    .line 158
    invoke-direct {v8, v5}, Lb1/i;-><init>(I)V

    .line 159
    .line 160
    .line 161
    sput-object v8, Lb1/i;->b:Lb1/i;

    .line 162
    .line 163
    goto :goto_1

    .line 164
    :catchall_0
    move-exception v0

    .line 165
    goto :goto_2

    .line 166
    :cond_5
    :goto_1
    monitor-exit v7

    .line 167
    goto :goto_3

    .line 168
    :goto_2
    monitor-exit v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 169
    throw v0

    .line 170
    :cond_6
    :goto_3
    sget-object v7, Lb1/i;->b:Lb1/i;

    .line 171
    .line 172
    iget-object v7, v7, Lb1/i;->a:Ljava/util/HashMap;

    .line 173
    .line 174
    invoke-virtual {v7, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v7

    .line 178
    check-cast v7, Lb1/h;

    .line 179
    .line 180
    if-eqz v7, :cond_7

    .line 181
    .line 182
    new-instance v3, Lb1/g;

    .line 183
    .line 184
    iget-object v8, v2, La1/i;->a:La1/e;

    .line 185
    .line 186
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 187
    .line 188
    .line 189
    invoke-direct {v3, v8}, Lb1/g;-><init>(La1/e;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v2, v3}, La1/i;->a(Lb1/g;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v7, v3}, Lb1/h;->a(Lb1/g;)Lb1/c;

    .line 196
    .line 197
    .line 198
    move-result-object v3

    .line 199
    iput-object v3, v2, La1/i;->b:Lb1/c;

    .line 200
    .line 201
    iput-boolean v5, v2, La1/i;->g:Z

    .line 202
    .line 203
    goto/16 :goto_7

    .line 204
    .line 205
    :cond_7
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 206
    .line 207
    new-instance v2, Ljava/lang/StringBuilder;

    .line 208
    .line 209
    const-string v4, "The requested cached FlutterEngineGroup did not exist in the FlutterEngineGroupCache: \'"

    .line 210
    .line 211
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    const-string v3, "\'"

    .line 218
    .line 219
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v2

    .line 226
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    throw v0

    .line 230
    :cond_8
    iget-object v3, v2, La1/i;->a:La1/e;

    .line 231
    .line 232
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 233
    .line 234
    .line 235
    invoke-virtual {v3}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 236
    .line 237
    .line 238
    move-result-object v3

    .line 239
    invoke-virtual {v3}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 240
    .line 241
    .line 242
    move-result-object v7

    .line 243
    if-nez v7, :cond_9

    .line 244
    .line 245
    goto :goto_4

    .line 246
    :cond_9
    invoke-virtual {v3}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 247
    .line 248
    .line 249
    move-result-object v3

    .line 250
    invoke-virtual {v3}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 251
    .line 252
    .line 253
    move-result-object v3

    .line 254
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 255
    .line 256
    .line 257
    move-result-object v3

    .line 258
    :cond_a
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 259
    .line 260
    .line 261
    move-result v7

    .line 262
    if-eqz v7, :cond_d

    .line 263
    .line 264
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v7

    .line 268
    check-cast v7, Ljava/lang/String;

    .line 269
    .line 270
    const-string v8, "--"

    .line 271
    .line 272
    invoke-static {v7}, Lb1/e;->a(Ljava/lang/String;)Lb1/d;

    .line 273
    .line 274
    .line 275
    move-result-object v9

    .line 276
    if-nez v9, :cond_b

    .line 277
    .line 278
    invoke-virtual {v8, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v9

    .line 282
    invoke-static {v9}, Lb1/e;->a(Ljava/lang/String;)Lb1/d;

    .line 283
    .line 284
    .line 285
    move-result-object v9

    .line 286
    :cond_b
    if-nez v9, :cond_c

    .line 287
    .line 288
    new-instance v9, Ljava/lang/StringBuilder;

    .line 289
    .line 290
    invoke-direct {v9, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 294
    .line 295
    .line 296
    const-string v7, "="

    .line 297
    .line 298
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 299
    .line 300
    .line 301
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object v7

    .line 305
    invoke-static {v7}, Lb1/e;->a(Ljava/lang/String;)Lb1/d;

    .line 306
    .line 307
    .line 308
    move-result-object v9

    .line 309
    :cond_c
    if-eqz v9, :cond_a

    .line 310
    .line 311
    :cond_d
    :goto_4
    new-instance v3, Lb1/h;

    .line 312
    .line 313
    iget-object v7, v2, La1/i;->a:La1/e;

    .line 314
    .line 315
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 316
    .line 317
    .line 318
    iget-object v8, v2, La1/i;->a:La1/e;

    .line 319
    .line 320
    invoke-virtual {v8}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 321
    .line 322
    .line 323
    move-result-object v8

    .line 324
    const-string v9, "dart-flags"

    .line 325
    .line 326
    const-string v10, "enable-hcpp-and-surface-control"

    .line 327
    .line 328
    const-string v11, "enable-impeller"

    .line 329
    .line 330
    const-string v12, "trace-to-file"

    .line 331
    .line 332
    new-instance v13, Ljava/util/ArrayList;

    .line 333
    .line 334
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 335
    .line 336
    .line 337
    const-string v14, "trace-startup"

    .line 338
    .line 339
    invoke-virtual {v8, v14, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 340
    .line 341
    .line 342
    move-result v14

    .line 343
    if-eqz v14, :cond_e

    .line 344
    .line 345
    const-string v14, "--trace-startup"

    .line 346
    .line 347
    invoke-virtual {v13, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 348
    .line 349
    .line 350
    :cond_e
    const-string v14, "start-paused"

    .line 351
    .line 352
    invoke-virtual {v8, v14, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 353
    .line 354
    .line 355
    move-result v14

    .line 356
    if-eqz v14, :cond_f

    .line 357
    .line 358
    const-string v14, "--start-paused"

    .line 359
    .line 360
    invoke-virtual {v13, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 361
    .line 362
    .line 363
    :cond_f
    const-string v14, "vm-service-port"

    .line 364
    .line 365
    invoke-virtual {v8, v14, v5}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 366
    .line 367
    .line 368
    move-result v14

    .line 369
    if-lez v14, :cond_10

    .line 370
    .line 371
    new-instance v15, Ljava/lang/StringBuilder;

    .line 372
    .line 373
    const-string v4, "--vm-service-port="

    .line 374
    .line 375
    invoke-direct {v15, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    invoke-virtual {v15, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 379
    .line 380
    .line 381
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object v4

    .line 385
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 386
    .line 387
    .line 388
    :cond_10
    const-string v4, "disable-service-auth-codes"

    .line 389
    .line 390
    invoke-virtual {v8, v4, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 391
    .line 392
    .line 393
    move-result v4

    .line 394
    if-eqz v4, :cond_11

    .line 395
    .line 396
    const-string v4, "--disable-service-auth-codes"

    .line 397
    .line 398
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 399
    .line 400
    .line 401
    :cond_11
    const-string v4, "endless-trace-buffer"

    .line 402
    .line 403
    invoke-virtual {v8, v4, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 404
    .line 405
    .line 406
    move-result v4

    .line 407
    if-eqz v4, :cond_12

    .line 408
    .line 409
    const-string v4, "--endless-trace-buffer"

    .line 410
    .line 411
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 412
    .line 413
    .line 414
    :cond_12
    const-string v4, "use-test-fonts"

    .line 415
    .line 416
    invoke-virtual {v8, v4, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 417
    .line 418
    .line 419
    move-result v4

    .line 420
    if-eqz v4, :cond_13

    .line 421
    .line 422
    const-string v4, "--use-test-fonts"

    .line 423
    .line 424
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 425
    .line 426
    .line 427
    :cond_13
    const-string v4, "enable-dart-profiling"

    .line 428
    .line 429
    invoke-virtual {v8, v4, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 430
    .line 431
    .line 432
    move-result v4

    .line 433
    if-eqz v4, :cond_14

    .line 434
    .line 435
    const-string v4, "--enable-dart-profiling"

    .line 436
    .line 437
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 438
    .line 439
    .line 440
    :cond_14
    const-string v4, "profile-startup"

    .line 441
    .line 442
    invoke-virtual {v8, v4, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 443
    .line 444
    .line 445
    move-result v4

    .line 446
    if-eqz v4, :cond_15

    .line 447
    .line 448
    const-string v4, "--profile-startup"

    .line 449
    .line 450
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 451
    .line 452
    .line 453
    :cond_15
    const-string v4, "enable-software-rendering"

    .line 454
    .line 455
    invoke-virtual {v8, v4, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 456
    .line 457
    .line 458
    move-result v4

    .line 459
    if-eqz v4, :cond_16

    .line 460
    .line 461
    const-string v4, "--enable-software-rendering"

    .line 462
    .line 463
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 464
    .line 465
    .line 466
    :cond_16
    const-string v4, "skia-deterministic-rendering"

    .line 467
    .line 468
    invoke-virtual {v8, v4, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 469
    .line 470
    .line 471
    move-result v4

    .line 472
    if-eqz v4, :cond_17

    .line 473
    .line 474
    const-string v4, "--skia-deterministic-rendering"

    .line 475
    .line 476
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 477
    .line 478
    .line 479
    :cond_17
    const-string v4, "trace-skia"

    .line 480
    .line 481
    invoke-virtual {v8, v4, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 482
    .line 483
    .line 484
    move-result v4

    .line 485
    if-eqz v4, :cond_18

    .line 486
    .line 487
    const-string v4, "--trace-skia"

    .line 488
    .line 489
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 490
    .line 491
    .line 492
    :cond_18
    const-string v4, "trace-skia-allowlist"

    .line 493
    .line 494
    invoke-virtual {v8, v4}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 495
    .line 496
    .line 497
    move-result-object v4

    .line 498
    if-eqz v4, :cond_19

    .line 499
    .line 500
    const-string v14, "--trace-skia-allowlist="

    .line 501
    .line 502
    invoke-virtual {v14, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 503
    .line 504
    .line 505
    move-result-object v4

    .line 506
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 507
    .line 508
    .line 509
    :cond_19
    const-string v4, "trace-systrace"

    .line 510
    .line 511
    invoke-virtual {v8, v4, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 512
    .line 513
    .line 514
    move-result v4

    .line 515
    if-eqz v4, :cond_1a

    .line 516
    .line 517
    const-string v4, "--trace-systrace"

    .line 518
    .line 519
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 520
    .line 521
    .line 522
    :cond_1a
    invoke-virtual {v8, v12}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 523
    .line 524
    .line 525
    move-result v4

    .line 526
    if-eqz v4, :cond_1b

    .line 527
    .line 528
    new-instance v4, Ljava/lang/StringBuilder;

    .line 529
    .line 530
    const-string v14, "--trace-to-file="

    .line 531
    .line 532
    invoke-direct {v4, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 533
    .line 534
    .line 535
    invoke-virtual {v8, v12}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 536
    .line 537
    .line 538
    move-result-object v12

    .line 539
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 540
    .line 541
    .line 542
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 543
    .line 544
    .line 545
    move-result-object v4

    .line 546
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 547
    .line 548
    .line 549
    :cond_1b
    const-string v4, "profile-microtasks"

    .line 550
    .line 551
    invoke-virtual {v8, v4}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 552
    .line 553
    .line 554
    move-result v4

    .line 555
    if-eqz v4, :cond_1c

    .line 556
    .line 557
    const-string v4, "--profile-microtasks"

    .line 558
    .line 559
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 560
    .line 561
    .line 562
    :cond_1c
    invoke-virtual {v8, v11}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 563
    .line 564
    .line 565
    move-result v4

    .line 566
    if-eqz v4, :cond_1e

    .line 567
    .line 568
    invoke-virtual {v8, v11, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 569
    .line 570
    .line 571
    move-result v4

    .line 572
    if-eqz v4, :cond_1d

    .line 573
    .line 574
    const-string v4, "--enable-impeller=true"

    .line 575
    .line 576
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 577
    .line 578
    .line 579
    goto :goto_5

    .line 580
    :cond_1d
    const-string v4, "--enable-impeller=false"

    .line 581
    .line 582
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 583
    .line 584
    .line 585
    :cond_1e
    :goto_5
    const-string v4, "enable-flutter-gpu"

    .line 586
    .line 587
    invoke-virtual {v8, v4, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 588
    .line 589
    .line 590
    move-result v4

    .line 591
    if-eqz v4, :cond_1f

    .line 592
    .line 593
    const-string v4, "--enable-flutter-gpu"

    .line 594
    .line 595
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 596
    .line 597
    .line 598
    :cond_1f
    const-string v4, "enable-vulkan-validation"

    .line 599
    .line 600
    invoke-virtual {v8, v4, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 601
    .line 602
    .line 603
    move-result v4

    .line 604
    if-eqz v4, :cond_20

    .line 605
    .line 606
    const-string v4, "--enable-vulkan-validation"

    .line 607
    .line 608
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 609
    .line 610
    .line 611
    :cond_20
    invoke-virtual {v8, v10}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 612
    .line 613
    .line 614
    move-result v4

    .line 615
    if-eqz v4, :cond_22

    .line 616
    .line 617
    invoke-virtual {v8, v10, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 618
    .line 619
    .line 620
    move-result v4

    .line 621
    if-eqz v4, :cond_21

    .line 622
    .line 623
    const-string v4, "--enable-hcpp-and-surface-control=true"

    .line 624
    .line 625
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 626
    .line 627
    .line 628
    goto :goto_6

    .line 629
    :cond_21
    const-string v4, "--enable-hcpp-and-surface-control=false"

    .line 630
    .line 631
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 632
    .line 633
    .line 634
    :cond_22
    :goto_6
    const-string v4, "dump-skp-on-shader-compilation"

    .line 635
    .line 636
    invoke-virtual {v8, v4, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 637
    .line 638
    .line 639
    move-result v4

    .line 640
    if-eqz v4, :cond_23

    .line 641
    .line 642
    const-string v4, "--dump-skp-on-shader-compilation"

    .line 643
    .line 644
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 645
    .line 646
    .line 647
    :cond_23
    const-string v4, "cache-sksl"

    .line 648
    .line 649
    invoke-virtual {v8, v4, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 650
    .line 651
    .line 652
    move-result v4

    .line 653
    if-eqz v4, :cond_24

    .line 654
    .line 655
    const-string v4, "--cache-sksl"

    .line 656
    .line 657
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 658
    .line 659
    .line 660
    :cond_24
    const-string v4, "purge-persistent-cache"

    .line 661
    .line 662
    invoke-virtual {v8, v4, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 663
    .line 664
    .line 665
    move-result v4

    .line 666
    if-eqz v4, :cond_25

    .line 667
    .line 668
    const-string v4, "--purge-persistent-cache"

    .line 669
    .line 670
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 671
    .line 672
    .line 673
    :cond_25
    const-string v4, "verbose-logging"

    .line 674
    .line 675
    invoke-virtual {v8, v4, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 676
    .line 677
    .line 678
    move-result v4

    .line 679
    if-eqz v4, :cond_26

    .line 680
    .line 681
    const-string v4, "--verbose-logging"

    .line 682
    .line 683
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 684
    .line 685
    .line 686
    :cond_26
    const-string v4, "test-flag"

    .line 687
    .line 688
    invoke-virtual {v8, v4, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 689
    .line 690
    .line 691
    move-result v4

    .line 692
    if-eqz v4, :cond_27

    .line 693
    .line 694
    const-string v4, "--test-flag"

    .line 695
    .line 696
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 697
    .line 698
    .line 699
    :cond_27
    invoke-virtual {v8, v9}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 700
    .line 701
    .line 702
    move-result v4

    .line 703
    if-eqz v4, :cond_28

    .line 704
    .line 705
    new-instance v4, Ljava/lang/StringBuilder;

    .line 706
    .line 707
    const-string v10, "--dart-flags="

    .line 708
    .line 709
    invoke-direct {v4, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 710
    .line 711
    .line 712
    invoke-virtual {v8, v9}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 713
    .line 714
    .line 715
    move-result-object v8

    .line 716
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 717
    .line 718
    .line 719
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 720
    .line 721
    .line 722
    move-result-object v4

    .line 723
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 724
    .line 725
    .line 726
    :cond_28
    new-instance v4, Ljava/util/HashSet;

    .line 727
    .line 728
    invoke-direct {v4, v13}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 729
    .line 730
    .line 731
    invoke-virtual {v4}, Ljava/util/HashSet;->size()I

    .line 732
    .line 733
    .line 734
    move-result v8

    .line 735
    new-array v8, v8, [Ljava/lang/String;

    .line 736
    .line 737
    invoke-virtual {v4, v8}, Ljava/util/HashSet;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 738
    .line 739
    .line 740
    move-result-object v4

    .line 741
    check-cast v4, [Ljava/lang/String;

    .line 742
    .line 743
    invoke-direct {v3, v7, v4}, Lb1/h;-><init>(La1/e;[Ljava/lang/String;)V

    .line 744
    .line 745
    .line 746
    new-instance v4, Lb1/g;

    .line 747
    .line 748
    iget-object v7, v2, La1/i;->a:La1/e;

    .line 749
    .line 750
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 751
    .line 752
    .line 753
    invoke-direct {v4, v7}, Lb1/g;-><init>(La1/e;)V

    .line 754
    .line 755
    .line 756
    iput-boolean v5, v4, Lb1/g;->j:Z

    .line 757
    .line 758
    iget-object v7, v2, La1/i;->a:La1/e;

    .line 759
    .line 760
    invoke-virtual {v7}, La1/e;->j()Z

    .line 761
    .line 762
    .line 763
    move-result v7

    .line 764
    iput-boolean v7, v4, Lb1/g;->k:Z

    .line 765
    .line 766
    invoke-virtual {v2, v4}, La1/i;->a(Lb1/g;)V

    .line 767
    .line 768
    .line 769
    invoke-virtual {v3, v4}, Lb1/h;->a(Lb1/g;)Lb1/c;

    .line 770
    .line 771
    .line 772
    move-result-object v3

    .line 773
    iput-object v3, v2, La1/i;->b:Lb1/c;

    .line 774
    .line 775
    iput-boolean v5, v2, La1/i;->g:Z

    .line 776
    .line 777
    :cond_29
    :goto_7
    iget-object v3, v2, La1/i;->a:La1/e;

    .line 778
    .line 779
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 780
    .line 781
    .line 782
    iget-object v3, v2, La1/i;->b:Lb1/c;

    .line 783
    .line 784
    iget-object v3, v3, Lb1/c;->d:LC0/b;

    .line 785
    .line 786
    iget-object v4, v2, La1/i;->a:La1/e;

    .line 787
    .line 788
    iget-object v4, v4, La1/e;->c:Landroidx/lifecycle/j;

    .line 789
    .line 790
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 791
    .line 792
    .line 793
    const-string v7, "FlutterEngineConnectionRegistry#attachToActivity"

    .line 794
    .line 795
    invoke-static {v7}, Lt1/a;->b(Ljava/lang/String;)V

    .line 796
    .line 797
    .line 798
    :try_start_2
    iget-object v7, v3, LC0/b;->g:Ljava/lang/Object;

    .line 799
    .line 800
    check-cast v7, La1/i;

    .line 801
    .line 802
    if-eqz v7, :cond_2a

    .line 803
    .line 804
    invoke-virtual {v7}, La1/i;->b()V

    .line 805
    .line 806
    .line 807
    goto :goto_8

    .line 808
    :catchall_1
    move-exception v0

    .line 809
    move-object v2, v0

    .line 810
    goto/16 :goto_1d

    .line 811
    .line 812
    :cond_2a
    :goto_8
    invoke-virtual {v3}, LC0/b;->e()V

    .line 813
    .line 814
    .line 815
    iput-object v2, v3, LC0/b;->g:Ljava/lang/Object;

    .line 816
    .line 817
    iget-object v7, v2, La1/i;->a:La1/e;

    .line 818
    .line 819
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 820
    .line 821
    .line 822
    invoke-virtual {v3, v7, v4}, LC0/b;->b(La1/e;Landroidx/lifecycle/j;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 823
    .line 824
    .line 825
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 826
    .line 827
    .line 828
    iget-object v3, v2, La1/i;->a:La1/e;

    .line 829
    .line 830
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 831
    .line 832
    .line 833
    iget-object v4, v2, La1/i;->a:La1/e;

    .line 834
    .line 835
    iget-object v7, v2, La1/i;->b:Lb1/c;

    .line 836
    .line 837
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 838
    .line 839
    .line 840
    new-instance v8, LE/d;

    .line 841
    .line 842
    iget-object v7, v7, Lb1/c;->l:LC/d;

    .line 843
    .line 844
    invoke-direct {v8, v4, v7, v4}, LE/d;-><init>(La1/e;LC/d;La1/e;)V

    .line 845
    .line 846
    .line 847
    iput-object v8, v2, La1/i;->d:LE/d;

    .line 848
    .line 849
    iget-object v4, v2, La1/i;->a:La1/e;

    .line 850
    .line 851
    iget-object v7, v2, La1/i;->b:Lb1/c;

    .line 852
    .line 853
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 854
    .line 855
    .line 856
    new-instance v4, LH/p;

    .line 857
    .line 858
    sget v8, La1/e;->e:I

    .line 859
    .line 860
    iget-object v7, v7, Lb1/c;->n:Le1/b;

    .line 861
    .line 862
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 863
    .line 864
    .line 865
    iput-object v3, v4, LH/p;->k:Ljava/lang/Object;

    .line 866
    .line 867
    iput v8, v4, LH/p;->j:I

    .line 868
    .line 869
    iput-object v7, v4, LH/p;->l:Ljava/lang/Object;

    .line 870
    .line 871
    iput-object v4, v7, Le1/b;->k:Ljava/lang/Object;

    .line 872
    .line 873
    iput-object v4, v2, La1/i;->e:LH/p;

    .line 874
    .line 875
    iget-object v3, v2, La1/i;->a:La1/e;

    .line 876
    .line 877
    iget-object v4, v2, La1/i;->b:Lb1/c;

    .line 878
    .line 879
    iget-object v3, v3, La1/e;->b:La1/i;

    .line 880
    .line 881
    iget-boolean v3, v3, La1/i;->g:Z

    .line 882
    .line 883
    if-eqz v3, :cond_2b

    .line 884
    .line 885
    goto :goto_9

    .line 886
    :cond_2b
    invoke-static {v4}, Le1/d;->B(Lb1/c;)V

    .line 887
    .line 888
    .line 889
    :goto_9
    iput-boolean v6, v2, La1/i;->j:Z

    .line 890
    .line 891
    iget-object v2, v1, La1/e;->b:La1/i;

    .line 892
    .line 893
    invoke-virtual {v2}, La1/i;->c()V

    .line 894
    .line 895
    .line 896
    if-eqz v0, :cond_2c

    .line 897
    .line 898
    const-string v3, "plugins"

    .line 899
    .line 900
    invoke-virtual {v0, v3}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 901
    .line 902
    .line 903
    const-string v3, "framework"

    .line 904
    .line 905
    invoke-virtual {v0, v3}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 906
    .line 907
    .line 908
    move-result-object v0

    .line 909
    goto :goto_a

    .line 910
    :cond_2c
    const/4 v0, 0x0

    .line 911
    :goto_a
    iget-object v3, v2, La1/i;->a:La1/e;

    .line 912
    .line 913
    invoke-virtual {v3}, La1/e;->j()Z

    .line 914
    .line 915
    .line 916
    move-result v3

    .line 917
    if-eqz v3, :cond_2f

    .line 918
    .line 919
    iget-object v3, v2, La1/i;->b:Lb1/c;

    .line 920
    .line 921
    iget-object v3, v3, Lb1/c;->k:Lk1/l;

    .line 922
    .line 923
    iput-boolean v6, v3, Lk1/l;->e:Z

    .line 924
    .line 925
    iget-object v4, v3, Lk1/l;->d:Lk1/k;

    .line 926
    .line 927
    if-eqz v4, :cond_2d

    .line 928
    .line 929
    invoke-static {v0}, Lk1/l;->a([B)Ljava/util/HashMap;

    .line 930
    .line 931
    .line 932
    move-result-object v7

    .line 933
    invoke-virtual {v4, v7}, Lk1/k;->d(Ljava/lang/Object;)V

    .line 934
    .line 935
    .line 936
    const/4 v4, 0x0

    .line 937
    iput-object v4, v3, Lk1/l;->d:Lk1/k;

    .line 938
    .line 939
    iput-object v0, v3, Lk1/l;->b:[B

    .line 940
    .line 941
    goto :goto_b

    .line 942
    :cond_2d
    iget-boolean v4, v3, Lk1/l;->f:Z

    .line 943
    .line 944
    if-eqz v4, :cond_2e

    .line 945
    .line 946
    iget-object v4, v3, Lk1/l;->c:Ll1/i;

    .line 947
    .line 948
    const-string v7, "push"

    .line 949
    .line 950
    invoke-static {v0}, Lk1/l;->a([B)Ljava/util/HashMap;

    .line 951
    .line 952
    .line 953
    move-result-object v9

    .line 954
    new-instance v10, Lk1/k;

    .line 955
    .line 956
    invoke-direct {v10, v5, v3, v0}, Lk1/k;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 957
    .line 958
    .line 959
    invoke-virtual {v4, v7, v9, v10}, Ll1/i;->a(Ljava/lang/String;Ljava/lang/Object;Lk1/k;)V

    .line 960
    .line 961
    .line 962
    goto :goto_b

    .line 963
    :cond_2e
    iput-object v0, v3, Lk1/l;->b:[B

    .line 964
    .line 965
    :cond_2f
    :goto_b
    iget-object v0, v2, La1/i;->a:La1/e;

    .line 966
    .line 967
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 968
    .line 969
    .line 970
    iget-object v0, v2, La1/i;->b:Lb1/c;

    .line 971
    .line 972
    iget-object v0, v0, Lb1/c;->d:LC0/b;

    .line 973
    .line 974
    invoke-virtual {v0}, LC0/b;->f()Z

    .line 975
    .line 976
    .line 977
    move-result v2

    .line 978
    if-eqz v2, :cond_32

    .line 979
    .line 980
    const-string v2, "FlutterEngineConnectionRegistry#onRestoreInstanceState"

    .line 981
    .line 982
    invoke-static {v2}, Lt1/a;->b(Ljava/lang/String;)V

    .line 983
    .line 984
    .line 985
    :try_start_3
    iget-object v0, v0, LC0/b;->h:Ljava/lang/Object;

    .line 986
    .line 987
    check-cast v0, LE/l;

    .line 988
    .line 989
    iget-object v0, v0, LE/l;->f:Ljava/lang/Object;

    .line 990
    .line 991
    check-cast v0, Ljava/util/HashSet;

    .line 992
    .line 993
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 994
    .line 995
    .line 996
    move-result-object v0

    .line 997
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 998
    .line 999
    .line 1000
    move-result v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 1001
    if-nez v2, :cond_30

    .line 1002
    .line 1003
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 1004
    .line 1005
    .line 1006
    goto :goto_d

    .line 1007
    :cond_30
    :try_start_4
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1008
    .line 1009
    .line 1010
    move-result-object v0

    .line 1011
    if-nez v0, :cond_31

    .line 1012
    .line 1013
    const/16 v16, 0x0

    .line 1014
    .line 1015
    throw v16

    .line 1016
    :cond_31
    new-instance v0, Ljava/lang/ClassCastException;

    .line 1017
    .line 1018
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 1019
    .line 1020
    .line 1021
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 1022
    :catchall_2
    move-exception v0

    .line 1023
    move-object v2, v0

    .line 1024
    :try_start_5
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 1025
    .line 1026
    .line 1027
    goto :goto_c

    .line 1028
    :catchall_3
    move-exception v0

    .line 1029
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 1030
    .line 1031
    .line 1032
    :goto_c
    throw v2

    .line 1033
    :cond_32
    const-string v0, "FlutterEngineCxnRegstry"

    .line 1034
    .line 1035
    const-string v2, "Attempted to notify ActivityAware plugins of onRestoreInstanceState, but no Activity was attached."

    .line 1036
    .line 1037
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1038
    .line 1039
    .line 1040
    :goto_d
    iget-object v0, v1, La1/e;->c:Landroidx/lifecycle/j;

    .line 1041
    .line 1042
    sget-object v2, Landroidx/lifecycle/d;->ON_CREATE:Landroidx/lifecycle/d;

    .line 1043
    .line 1044
    invoke-virtual {v0, v2}, Landroidx/lifecycle/j;->a(Landroidx/lifecycle/d;)V

    .line 1045
    .line 1046
    .line 1047
    invoke-virtual {v1}, La1/e;->c()I

    .line 1048
    .line 1049
    .line 1050
    move-result v0

    .line 1051
    const/4 v2, 0x2

    .line 1052
    if-ne v0, v2, :cond_33

    .line 1053
    .line 1054
    invoke-virtual {v1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 1055
    .line 1056
    .line 1057
    move-result-object v0

    .line 1058
    new-instance v3, Landroid/graphics/drawable/ColorDrawable;

    .line 1059
    .line 1060
    invoke-direct {v3, v5}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 1061
    .line 1062
    .line 1063
    invoke-virtual {v0, v3}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 1064
    .line 1065
    .line 1066
    :cond_33
    iget-object v0, v1, La1/e;->b:La1/i;

    .line 1067
    .line 1068
    invoke-virtual {v1}, La1/e;->c()I

    .line 1069
    .line 1070
    .line 1071
    move-result v3

    .line 1072
    if-ne v3, v6, :cond_34

    .line 1073
    .line 1074
    move v3, v6

    .line 1075
    goto :goto_e

    .line 1076
    :cond_34
    move v3, v2

    .line 1077
    :goto_e
    if-ne v3, v6, :cond_35

    .line 1078
    .line 1079
    move v3, v6

    .line 1080
    goto :goto_f

    .line 1081
    :cond_35
    move v3, v5

    .line 1082
    :goto_f
    invoke-virtual {v0}, La1/i;->c()V

    .line 1083
    .line 1084
    .line 1085
    iget-object v4, v0, La1/i;->a:La1/e;

    .line 1086
    .line 1087
    invoke-virtual {v4}, La1/e;->c()I

    .line 1088
    .line 1089
    .line 1090
    move-result v4

    .line 1091
    if-ne v4, v6, :cond_37

    .line 1092
    .line 1093
    new-instance v4, La1/l;

    .line 1094
    .line 1095
    iget-object v7, v0, La1/i;->a:La1/e;

    .line 1096
    .line 1097
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1098
    .line 1099
    .line 1100
    iget-object v9, v0, La1/i;->a:La1/e;

    .line 1101
    .line 1102
    invoke-virtual {v9}, La1/e;->c()I

    .line 1103
    .line 1104
    .line 1105
    move-result v9

    .line 1106
    if-ne v9, v6, :cond_36

    .line 1107
    .line 1108
    move v9, v5

    .line 1109
    goto :goto_10

    .line 1110
    :cond_36
    move v9, v6

    .line 1111
    :goto_10
    invoke-direct {v4, v7, v9}, La1/l;-><init>(La1/e;Z)V

    .line 1112
    .line 1113
    .line 1114
    iget-object v7, v0, La1/i;->a:La1/e;

    .line 1115
    .line 1116
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1117
    .line 1118
    .line 1119
    new-instance v7, La1/r;

    .line 1120
    .line 1121
    iget-object v9, v0, La1/i;->a:La1/e;

    .line 1122
    .line 1123
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1124
    .line 1125
    .line 1126
    invoke-direct {v7, v9, v4}, La1/r;-><init>(La1/e;La1/l;)V

    .line 1127
    .line 1128
    .line 1129
    iput-object v7, v0, La1/i;->c:La1/r;

    .line 1130
    .line 1131
    goto :goto_12

    .line 1132
    :cond_37
    new-instance v4, La1/n;

    .line 1133
    .line 1134
    iget-object v7, v0, La1/i;->a:La1/e;

    .line 1135
    .line 1136
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1137
    .line 1138
    .line 1139
    invoke-direct {v4, v7}, La1/n;-><init>(La1/e;)V

    .line 1140
    .line 1141
    .line 1142
    iget-object v7, v0, La1/i;->a:La1/e;

    .line 1143
    .line 1144
    invoke-virtual {v7}, La1/e;->c()I

    .line 1145
    .line 1146
    .line 1147
    move-result v7

    .line 1148
    if-ne v7, v6, :cond_38

    .line 1149
    .line 1150
    move v7, v6

    .line 1151
    goto :goto_11

    .line 1152
    :cond_38
    move v7, v5

    .line 1153
    :goto_11
    invoke-virtual {v4, v7}, Landroid/view/TextureView;->setOpaque(Z)V

    .line 1154
    .line 1155
    .line 1156
    iget-object v7, v0, La1/i;->a:La1/e;

    .line 1157
    .line 1158
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1159
    .line 1160
    .line 1161
    new-instance v7, La1/r;

    .line 1162
    .line 1163
    iget-object v9, v0, La1/i;->a:La1/e;

    .line 1164
    .line 1165
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1166
    .line 1167
    .line 1168
    invoke-direct {v7, v9, v4}, La1/r;-><init>(La1/e;La1/n;)V

    .line 1169
    .line 1170
    .line 1171
    iput-object v7, v0, La1/i;->c:La1/r;

    .line 1172
    .line 1173
    :goto_12
    iget-object v4, v0, La1/i;->c:La1/r;

    .line 1174
    .line 1175
    iget-object v7, v0, La1/i;->l:La1/f;

    .line 1176
    .line 1177
    iget-object v4, v4, La1/r;->g:Ljava/util/HashSet;

    .line 1178
    .line 1179
    invoke-virtual {v4, v7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 1180
    .line 1181
    .line 1182
    iget-object v4, v0, La1/i;->a:La1/e;

    .line 1183
    .line 1184
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1185
    .line 1186
    .line 1187
    iget-object v10, v0, La1/i;->c:La1/r;

    .line 1188
    .line 1189
    iget-object v4, v0, La1/i;->b:Lb1/c;

    .line 1190
    .line 1191
    iget-object v7, v10, La1/r;->x:La1/f;

    .line 1192
    .line 1193
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1194
    .line 1195
    .line 1196
    invoke-virtual {v10}, La1/r;->c()Z

    .line 1197
    .line 1198
    .line 1199
    move-result v9

    .line 1200
    if-eqz v9, :cond_3a

    .line 1201
    .line 1202
    iget-object v9, v10, La1/r;->i:Lb1/c;

    .line 1203
    .line 1204
    if-ne v4, v9, :cond_39

    .line 1205
    .line 1206
    goto/16 :goto_1b

    .line 1207
    .line 1208
    :cond_39
    invoke-virtual {v10}, La1/r;->a()V

    .line 1209
    .line 1210
    .line 1211
    :cond_3a
    iput-object v4, v10, La1/r;->i:Lb1/c;

    .line 1212
    .line 1213
    iget-object v9, v4, Lb1/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 1214
    .line 1215
    iget-boolean v11, v9, Lio/flutter/embedding/engine/renderer/j;->d:Z

    .line 1216
    .line 1217
    iput-boolean v11, v10, La1/r;->h:Z

    .line 1218
    .line 1219
    iget-object v11, v10, La1/r;->e:Landroid/view/View;

    .line 1220
    .line 1221
    invoke-interface {v11, v9}, Lio/flutter/embedding/engine/renderer/m;->c(Lio/flutter/embedding/engine/renderer/j;)V

    .line 1222
    .line 1223
    .line 1224
    invoke-virtual {v9, v7}, Lio/flutter/embedding/engine/renderer/j;->a(Lio/flutter/embedding/engine/renderer/k;)V

    .line 1225
    .line 1226
    .line 1227
    iget-boolean v11, v10, La1/r;->a:Z

    .line 1228
    .line 1229
    if-eqz v11, :cond_3b

    .line 1230
    .line 1231
    iget-object v11, v10, La1/r;->w:La1/p;

    .line 1232
    .line 1233
    iget-object v9, v9, Lio/flutter/embedding/engine/renderer/j;->a:Lio/flutter/embedding/engine/FlutterJNI;

    .line 1234
    .line 1235
    invoke-virtual {v9, v11}, Lio/flutter/embedding/engine/FlutterJNI;->addResizingFlutterUiListener(Lio/flutter/embedding/engine/renderer/l;)V

    .line 1236
    .line 1237
    .line 1238
    :cond_3b
    new-instance v9, Ll1/n;

    .line 1239
    .line 1240
    iget-object v11, v10, La1/r;->i:Lb1/c;

    .line 1241
    .line 1242
    iget-object v11, v11, Lb1/c;->h:Le1/b;

    .line 1243
    .line 1244
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 1245
    .line 1246
    .line 1247
    iput-object v10, v9, Ll1/n;->j:Ljava/lang/Object;

    .line 1248
    .line 1249
    iput-object v11, v9, Ll1/n;->k:Ljava/lang/Object;

    .line 1250
    .line 1251
    new-instance v12, Le1/b;

    .line 1252
    .line 1253
    const/16 v13, 0x18

    .line 1254
    .line 1255
    invoke-direct {v12, v9, v13}, Le1/b;-><init>(Ljava/lang/Object;I)V

    .line 1256
    .line 1257
    .line 1258
    iput-object v12, v11, Le1/b;->k:Ljava/lang/Object;

    .line 1259
    .line 1260
    iput-object v9, v10, La1/r;->k:Ll1/n;

    .line 1261
    .line 1262
    new-instance v9, Lio/flutter/plugin/editing/m;

    .line 1263
    .line 1264
    iget-object v11, v10, La1/r;->i:Lb1/c;

    .line 1265
    .line 1266
    iget-object v12, v11, Lb1/c;->r:LC/d;

    .line 1267
    .line 1268
    move-object v13, v12

    .line 1269
    iget-object v12, v11, Lb1/c;->m:Le1/b;

    .line 1270
    .line 1271
    move-object v14, v13

    .line 1272
    iget-object v13, v11, Lb1/c;->s:Lio/flutter/plugin/platform/r;

    .line 1273
    .line 1274
    iget-object v11, v11, Lb1/c;->t:Lio/flutter/plugin/platform/q;

    .line 1275
    .line 1276
    move-object/from16 v17, v14

    .line 1277
    .line 1278
    move-object v14, v11

    .line 1279
    move-object/from16 v11, v17

    .line 1280
    .line 1281
    invoke-direct/range {v9 .. v14}, Lio/flutter/plugin/editing/m;-><init>(Landroid/view/View;LC/d;Le1/b;Lio/flutter/plugin/platform/r;Lio/flutter/plugin/platform/q;)V

    .line 1282
    .line 1283
    .line 1284
    iput-object v9, v10, La1/r;->l:Lio/flutter/plugin/editing/m;

    .line 1285
    .line 1286
    :try_start_6
    invoke-virtual {v10}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 1287
    .line 1288
    .line 1289
    move-result-object v9

    .line 1290
    const-string v11, "textservices"

    .line 1291
    .line 1292
    invoke-virtual {v9, v11}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 1293
    .line 1294
    .line 1295
    move-result-object v9

    .line 1296
    check-cast v9, Landroid/view/textservice/TextServicesManager;

    .line 1297
    .line 1298
    iput-object v9, v10, La1/r;->r:Landroid/view/textservice/TextServicesManager;

    .line 1299
    .line 1300
    new-instance v11, Lio/flutter/plugin/editing/i;

    .line 1301
    .line 1302
    iget-object v12, v10, La1/r;->i:Lb1/c;

    .line 1303
    .line 1304
    iget-object v12, v12, Lb1/c;->p:Le1/b;

    .line 1305
    .line 1306
    invoke-direct {v11, v9, v12}, Lio/flutter/plugin/editing/i;-><init>(Landroid/view/textservice/TextServicesManager;Le1/b;)V

    .line 1307
    .line 1308
    .line 1309
    iput-object v11, v10, La1/r;->m:Lio/flutter/plugin/editing/i;
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1

    .line 1310
    .line 1311
    goto :goto_13

    .line 1312
    :catch_1
    const-string v9, "FlutterView"

    .line 1313
    .line 1314
    const-string v11, "TextServicesManager not supported by device, spell check disabled."

    .line 1315
    .line 1316
    invoke-static {v9, v11}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1317
    .line 1318
    .line 1319
    :goto_13
    new-instance v9, LC/d;

    .line 1320
    .line 1321
    iget-object v11, v10, La1/r;->l:Lio/flutter/plugin/editing/m;

    .line 1322
    .line 1323
    iget-object v11, v11, Lio/flutter/plugin/editing/m;->b:Landroid/view/inputmethod/InputMethodManager;

    .line 1324
    .line 1325
    iget-object v12, v10, La1/r;->i:Lb1/c;

    .line 1326
    .line 1327
    iget-object v12, v12, Lb1/c;->m:Le1/b;

    .line 1328
    .line 1329
    invoke-direct {v9, v10, v11, v12}, LC/d;-><init>(Landroid/view/View;Landroid/view/inputmethod/InputMethodManager;Le1/b;)V

    .line 1330
    .line 1331
    .line 1332
    iget-object v9, v10, La1/r;->i:Lb1/c;

    .line 1333
    .line 1334
    iget-object v9, v9, Lb1/c;->e:Lm1/a;

    .line 1335
    .line 1336
    iput-object v9, v10, La1/r;->n:Lm1/a;

    .line 1337
    .line 1338
    new-instance v9, LC/p;

    .line 1339
    .line 1340
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 1341
    .line 1342
    .line 1343
    new-instance v11, Ljava/util/HashSet;

    .line 1344
    .line 1345
    invoke-direct {v11}, Ljava/util/HashSet;-><init>()V

    .line 1346
    .line 1347
    .line 1348
    iput-object v11, v9, LC/p;->k:Ljava/lang/Object;

    .line 1349
    .line 1350
    iput-object v10, v9, LC/p;->l:Ljava/lang/Object;

    .line 1351
    .line 1352
    new-instance v11, La1/w;

    .line 1353
    .line 1354
    invoke-virtual {v10}, La1/r;->getBinaryMessenger()Ll1/f;

    .line 1355
    .line 1356
    .line 1357
    move-result-object v12

    .line 1358
    invoke-direct {v11, v12}, La1/w;-><init>(Ll1/f;)V

    .line 1359
    .line 1360
    .line 1361
    new-instance v12, LC/d;

    .line 1362
    .line 1363
    new-instance v13, Lk1/b;

    .line 1364
    .line 1365
    invoke-virtual {v10}, La1/r;->getBinaryMessenger()Ll1/f;

    .line 1366
    .line 1367
    .line 1368
    move-result-object v14

    .line 1369
    invoke-direct {v13, v14}, Lk1/b;-><init>(Ll1/f;)V

    .line 1370
    .line 1371
    .line 1372
    invoke-direct {v12, v13}, LC/d;-><init>(Lk1/b;)V

    .line 1373
    .line 1374
    .line 1375
    new-array v2, v2, [La1/y;

    .line 1376
    .line 1377
    aput-object v11, v2, v5

    .line 1378
    .line 1379
    aput-object v12, v2, v6

    .line 1380
    .line 1381
    iput-object v2, v9, LC/p;->j:Ljava/lang/Object;

    .line 1382
    .line 1383
    new-instance v2, Le1/b;

    .line 1384
    .line 1385
    invoke-virtual {v10}, La1/r;->getBinaryMessenger()Ll1/f;

    .line 1386
    .line 1387
    .line 1388
    move-result-object v11

    .line 1389
    invoke-direct {v2, v11}, Le1/b;-><init>(Ll1/f;)V

    .line 1390
    .line 1391
    .line 1392
    iput-object v9, v2, Le1/b;->k:Ljava/lang/Object;

    .line 1393
    .line 1394
    iput-object v9, v10, La1/r;->o:LC/p;

    .line 1395
    .line 1396
    new-instance v2, La1/a;

    .line 1397
    .line 1398
    iget-object v9, v10, La1/r;->i:Lb1/c;

    .line 1399
    .line 1400
    iget-object v9, v9, Lb1/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 1401
    .line 1402
    invoke-direct {v2, v9, v5}, La1/a;-><init>(Lio/flutter/embedding/engine/renderer/j;Z)V

    .line 1403
    .line 1404
    .line 1405
    iput-object v2, v10, La1/r;->p:La1/a;

    .line 1406
    .line 1407
    new-instance v9, Lio/flutter/view/n;

    .line 1408
    .line 1409
    iget-object v11, v4, Lb1/c;->f:LC/p;

    .line 1410
    .line 1411
    invoke-virtual {v10}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 1412
    .line 1413
    .line 1414
    move-result-object v2

    .line 1415
    const-string v12, "accessibility"

    .line 1416
    .line 1417
    invoke-virtual {v2, v12}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 1418
    .line 1419
    .line 1420
    move-result-object v2

    .line 1421
    move-object v12, v2

    .line 1422
    check-cast v12, Landroid/view/accessibility/AccessibilityManager;

    .line 1423
    .line 1424
    invoke-virtual {v10}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 1425
    .line 1426
    .line 1427
    move-result-object v2

    .line 1428
    invoke-virtual {v2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 1429
    .line 1430
    .line 1431
    move-result-object v13

    .line 1432
    iget-object v14, v4, Lb1/c;->u:LC/d;

    .line 1433
    .line 1434
    invoke-direct/range {v9 .. v14}, Lio/flutter/view/n;-><init>(Landroid/view/View;LC/p;Landroid/view/accessibility/AccessibilityManager;Landroid/content/ContentResolver;Lio/flutter/plugin/platform/j;)V

    .line 1435
    .line 1436
    .line 1437
    iput-object v9, v10, La1/r;->q:Lio/flutter/view/n;

    .line 1438
    .line 1439
    iget-object v2, v10, La1/r;->u:LA/c;

    .line 1440
    .line 1441
    iput-object v2, v9, Lio/flutter/view/n;->s:LA/c;

    .line 1442
    .line 1443
    iget-object v2, v9, Lio/flutter/view/n;->c:Landroid/view/accessibility/AccessibilityManager;

    .line 1444
    .line 1445
    invoke-virtual {v2}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 1446
    .line 1447
    .line 1448
    move-result v2

    .line 1449
    iget-object v9, v10, La1/r;->q:Lio/flutter/view/n;

    .line 1450
    .line 1451
    iget-object v9, v9, Lio/flutter/view/n;->c:Landroid/view/accessibility/AccessibilityManager;

    .line 1452
    .line 1453
    invoke-virtual {v9}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    .line 1454
    .line 1455
    .line 1456
    move-result v9

    .line 1457
    iget-object v11, v10, La1/r;->i:Lb1/c;

    .line 1458
    .line 1459
    iget-object v11, v11, Lb1/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 1460
    .line 1461
    iget-object v11, v11, Lio/flutter/embedding/engine/renderer/j;->a:Lio/flutter/embedding/engine/FlutterJNI;

    .line 1462
    .line 1463
    invoke-virtual {v11}, Lio/flutter/embedding/engine/FlutterJNI;->getIsSoftwareRenderingEnabled()Z

    .line 1464
    .line 1465
    .line 1466
    move-result v11

    .line 1467
    if-nez v11, :cond_3d

    .line 1468
    .line 1469
    if-nez v2, :cond_3c

    .line 1470
    .line 1471
    if-nez v9, :cond_3c

    .line 1472
    .line 1473
    move v2, v6

    .line 1474
    goto :goto_14

    .line 1475
    :cond_3c
    move v2, v5

    .line 1476
    :goto_14
    invoke-virtual {v10, v2}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 1477
    .line 1478
    .line 1479
    goto :goto_15

    .line 1480
    :cond_3d
    invoke-virtual {v10, v5}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 1481
    .line 1482
    .line 1483
    :goto_15
    iget-object v2, v10, La1/r;->i:Lb1/c;

    .line 1484
    .line 1485
    iget-object v9, v2, Lb1/c;->s:Lio/flutter/plugin/platform/r;

    .line 1486
    .line 1487
    iget-object v11, v10, La1/r;->q:Lio/flutter/view/n;

    .line 1488
    .line 1489
    iget-object v12, v9, Lio/flutter/plugin/platform/r;->r:Lio/flutter/plugin/platform/a;

    .line 1490
    .line 1491
    iput-object v11, v12, Lio/flutter/plugin/platform/a;->a:Lio/flutter/view/n;

    .line 1492
    .line 1493
    iget-object v2, v2, Lb1/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 1494
    .line 1495
    new-instance v11, La1/a;

    .line 1496
    .line 1497
    invoke-direct {v11, v2, v6}, La1/a;-><init>(Lio/flutter/embedding/engine/renderer/j;Z)V

    .line 1498
    .line 1499
    .line 1500
    iput-object v11, v9, Lio/flutter/plugin/platform/r;->k:La1/a;

    .line 1501
    .line 1502
    iget-object v2, v10, La1/r;->i:Lb1/c;

    .line 1503
    .line 1504
    iget-object v9, v2, Lb1/c;->t:Lio/flutter/plugin/platform/q;

    .line 1505
    .line 1506
    iget-object v11, v10, La1/r;->q:Lio/flutter/view/n;

    .line 1507
    .line 1508
    iget-object v12, v9, Lio/flutter/plugin/platform/q;->q:Lio/flutter/plugin/platform/a;

    .line 1509
    .line 1510
    iput-object v11, v12, Lio/flutter/plugin/platform/a;->a:Lio/flutter/view/n;

    .line 1511
    .line 1512
    iget-object v2, v2, Lb1/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 1513
    .line 1514
    new-instance v11, La1/a;

    .line 1515
    .line 1516
    invoke-direct {v11, v2, v6}, La1/a;-><init>(Lio/flutter/embedding/engine/renderer/j;Z)V

    .line 1517
    .line 1518
    .line 1519
    iput-object v11, v9, Lio/flutter/plugin/platform/q;->k:La1/a;

    .line 1520
    .line 1521
    iget-object v2, v10, La1/r;->l:Lio/flutter/plugin/editing/m;

    .line 1522
    .line 1523
    iget-object v2, v2, Lio/flutter/plugin/editing/m;->b:Landroid/view/inputmethod/InputMethodManager;

    .line 1524
    .line 1525
    invoke-virtual {v2, v10}, Landroid/view/inputmethod/InputMethodManager;->restartInput(Landroid/view/View;)V

    .line 1526
    .line 1527
    .line 1528
    invoke-virtual {v10}, La1/r;->d()V

    .line 1529
    .line 1530
    .line 1531
    invoke-virtual {v10}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 1532
    .line 1533
    .line 1534
    move-result-object v2

    .line 1535
    invoke-virtual {v2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 1536
    .line 1537
    .line 1538
    move-result-object v2

    .line 1539
    const-string v9, "show_password"

    .line 1540
    .line 1541
    invoke-static {v9}, Landroid/provider/Settings$System;->getUriFor(Ljava/lang/String;)Landroid/net/Uri;

    .line 1542
    .line 1543
    .line 1544
    move-result-object v9

    .line 1545
    iget-object v11, v10, La1/r;->v:La1/o;

    .line 1546
    .line 1547
    invoke-virtual {v2, v9, v5, v11}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 1548
    .line 1549
    .line 1550
    invoke-virtual {v10}, La1/r;->e()V

    .line 1551
    .line 1552
    .line 1553
    iget-object v2, v4, Lb1/c;->s:Lio/flutter/plugin/platform/r;

    .line 1554
    .line 1555
    iget-object v9, v2, Lio/flutter/plugin/platform/r;->u:Landroid/util/SparseArray;

    .line 1556
    .line 1557
    iget-object v11, v2, Lio/flutter/plugin/platform/r;->v:Landroid/util/SparseArray;

    .line 1558
    .line 1559
    iget-object v12, v2, Lio/flutter/plugin/platform/r;->x:Landroid/util/SparseArray;

    .line 1560
    .line 1561
    iput-object v10, v2, Lio/flutter/plugin/platform/r;->m:La1/r;

    .line 1562
    .line 1563
    move v13, v5

    .line 1564
    :goto_16
    invoke-virtual {v12}, Landroid/util/SparseArray;->size()I

    .line 1565
    .line 1566
    .line 1567
    move-result v14

    .line 1568
    if-ge v13, v14, :cond_3e

    .line 1569
    .line 1570
    invoke-virtual {v12, v13}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 1571
    .line 1572
    .line 1573
    move-result-object v14

    .line 1574
    check-cast v14, Lio/flutter/plugin/platform/i;

    .line 1575
    .line 1576
    iget-object v15, v2, Lio/flutter/plugin/platform/r;->m:La1/r;

    .line 1577
    .line 1578
    invoke-virtual {v15, v14}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 1579
    .line 1580
    .line 1581
    add-int/lit8 v13, v13, 0x1

    .line 1582
    .line 1583
    goto :goto_16

    .line 1584
    :cond_3e
    move v12, v5

    .line 1585
    :goto_17
    invoke-virtual {v11}, Landroid/util/SparseArray;->size()I

    .line 1586
    .line 1587
    .line 1588
    move-result v13

    .line 1589
    if-ge v12, v13, :cond_3f

    .line 1590
    .line 1591
    invoke-virtual {v11, v12}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 1592
    .line 1593
    .line 1594
    move-result-object v13

    .line 1595
    check-cast v13, Lg1/b;

    .line 1596
    .line 1597
    iget-object v14, v2, Lio/flutter/plugin/platform/r;->m:La1/r;

    .line 1598
    .line 1599
    invoke-virtual {v14, v13}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 1600
    .line 1601
    .line 1602
    add-int/lit8 v12, v12, 0x1

    .line 1603
    .line 1604
    goto :goto_17

    .line 1605
    :cond_3f
    move v2, v5

    .line 1606
    :goto_18
    invoke-virtual {v9}, Landroid/util/SparseArray;->size()I

    .line 1607
    .line 1608
    .line 1609
    move-result v11

    .line 1610
    if-ge v2, v11, :cond_40

    .line 1611
    .line 1612
    invoke-virtual {v9, v2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 1613
    .line 1614
    .line 1615
    move-result-object v11

    .line 1616
    check-cast v11, Lio/flutter/plugin/platform/g;

    .line 1617
    .line 1618
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1619
    .line 1620
    .line 1621
    add-int/lit8 v2, v2, 0x1

    .line 1622
    .line 1623
    goto :goto_18

    .line 1624
    :cond_40
    iget-object v2, v4, Lb1/c;->t:Lio/flutter/plugin/platform/q;

    .line 1625
    .line 1626
    iget-object v4, v2, Lio/flutter/plugin/platform/q;->r:Landroid/util/SparseArray;

    .line 1627
    .line 1628
    iget-object v9, v2, Lio/flutter/plugin/platform/q;->s:Landroid/util/SparseArray;

    .line 1629
    .line 1630
    iput-object v10, v2, Lio/flutter/plugin/platform/q;->m:La1/r;

    .line 1631
    .line 1632
    move v11, v5

    .line 1633
    :goto_19
    invoke-virtual {v9}, Landroid/util/SparseArray;->size()I

    .line 1634
    .line 1635
    .line 1636
    move-result v12

    .line 1637
    if-ge v11, v12, :cond_41

    .line 1638
    .line 1639
    invoke-virtual {v9, v11}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 1640
    .line 1641
    .line 1642
    move-result-object v12

    .line 1643
    check-cast v12, Lg1/b;

    .line 1644
    .line 1645
    iget-object v13, v2, Lio/flutter/plugin/platform/q;->m:La1/r;

    .line 1646
    .line 1647
    invoke-virtual {v13, v12}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 1648
    .line 1649
    .line 1650
    add-int/lit8 v11, v11, 0x1

    .line 1651
    .line 1652
    goto :goto_19

    .line 1653
    :cond_41
    :goto_1a
    invoke-virtual {v4}, Landroid/util/SparseArray;->size()I

    .line 1654
    .line 1655
    .line 1656
    move-result v2

    .line 1657
    if-ge v5, v2, :cond_42

    .line 1658
    .line 1659
    invoke-virtual {v4, v5}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 1660
    .line 1661
    .line 1662
    move-result-object v2

    .line 1663
    check-cast v2, Lio/flutter/plugin/platform/g;

    .line 1664
    .line 1665
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1666
    .line 1667
    .line 1668
    add-int/lit8 v5, v5, 0x1

    .line 1669
    .line 1670
    goto :goto_1a

    .line 1671
    :cond_42
    iget-object v2, v10, La1/r;->j:Ljava/util/HashSet;

    .line 1672
    .line 1673
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 1674
    .line 1675
    .line 1676
    move-result-object v2

    .line 1677
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 1678
    .line 1679
    .line 1680
    move-result v4

    .line 1681
    if-nez v4, :cond_48

    .line 1682
    .line 1683
    iget-boolean v2, v10, La1/r;->h:Z

    .line 1684
    .line 1685
    if-eqz v2, :cond_43

    .line 1686
    .line 1687
    invoke-virtual {v7}, La1/f;->b()V

    .line 1688
    .line 1689
    .line 1690
    :cond_43
    :goto_1b
    iget-object v2, v0, La1/i;->c:La1/r;

    .line 1691
    .line 1692
    invoke-virtual {v2, v8}, Landroid/view/View;->setId(I)V

    .line 1693
    .line 1694
    .line 1695
    if-eqz v3, :cond_46

    .line 1696
    .line 1697
    iget-object v2, v0, La1/i;->c:La1/r;

    .line 1698
    .line 1699
    iget-object v3, v0, La1/i;->a:La1/e;

    .line 1700
    .line 1701
    invoke-virtual {v3}, La1/e;->c()I

    .line 1702
    .line 1703
    .line 1704
    move-result v3

    .line 1705
    if-ne v3, v6, :cond_45

    .line 1706
    .line 1707
    iget-object v3, v0, La1/i;->f:La1/g;

    .line 1708
    .line 1709
    if-eqz v3, :cond_44

    .line 1710
    .line 1711
    invoke-virtual {v2}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 1712
    .line 1713
    .line 1714
    move-result-object v3

    .line 1715
    iget-object v4, v0, La1/i;->f:La1/g;

    .line 1716
    .line 1717
    invoke-virtual {v3, v4}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 1718
    .line 1719
    .line 1720
    :cond_44
    new-instance v3, La1/g;

    .line 1721
    .line 1722
    invoke-direct {v3, v0, v2}, La1/g;-><init>(La1/i;La1/r;)V

    .line 1723
    .line 1724
    .line 1725
    iput-object v3, v0, La1/i;->f:La1/g;

    .line 1726
    .line 1727
    invoke-virtual {v2}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 1728
    .line 1729
    .line 1730
    move-result-object v2

    .line 1731
    iget-object v3, v0, La1/i;->f:La1/g;

    .line 1732
    .line 1733
    invoke-virtual {v2, v3}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 1734
    .line 1735
    .line 1736
    goto :goto_1c

    .line 1737
    :cond_45
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1738
    .line 1739
    const-string v2, "Cannot delay the first Android view draw when the render mode is not set to `RenderMode.surface`."

    .line 1740
    .line 1741
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1742
    .line 1743
    .line 1744
    throw v0

    .line 1745
    :cond_46
    :goto_1c
    iget-object v0, v0, La1/i;->c:La1/r;

    .line 1746
    .line 1747
    invoke-virtual {v1, v0}, Landroid/app/Activity;->setContentView(Landroid/view/View;)V

    .line 1748
    .line 1749
    .line 1750
    invoke-virtual {v1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 1751
    .line 1752
    .line 1753
    move-result-object v0

    .line 1754
    const/high16 v2, -0x80000000

    .line 1755
    .line 1756
    invoke-virtual {v0, v2}, Landroid/view/Window;->addFlags(I)V

    .line 1757
    .line 1758
    .line 1759
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1760
    .line 1761
    const/16 v3, 0x23

    .line 1762
    .line 1763
    if-ge v2, v3, :cond_47

    .line 1764
    .line 1765
    const/high16 v2, 0x40000000    # 2.0f

    .line 1766
    .line 1767
    invoke-virtual {v0, v2}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 1768
    .line 1769
    .line 1770
    :cond_47
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 1771
    .line 1772
    .line 1773
    move-result-object v0

    .line 1774
    const/16 v2, 0x500

    .line 1775
    .line 1776
    invoke-virtual {v0, v2}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 1777
    .line 1778
    .line 1779
    return-void

    .line 1780
    :cond_48
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1781
    .line 1782
    .line 1783
    move-result-object v0

    .line 1784
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1785
    .line 1786
    .line 1787
    new-instance v0, Ljava/lang/ClassCastException;

    .line 1788
    .line 1789
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 1790
    .line 1791
    .line 1792
    throw v0

    .line 1793
    :goto_1d
    :try_start_7
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 1794
    .line 1795
    .line 1796
    goto :goto_1e

    .line 1797
    :catchall_4
    move-exception v0

    .line 1798
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 1799
    .line 1800
    .line 1801
    :goto_1e
    throw v2
.end method

.method public final onDestroy()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onDestroy()V

    .line 2
    .line 3
    .line 4
    const-string v0, "onDestroy"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, La1/e;->k(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, La1/e;->b:La1/i;

    .line 13
    .line 14
    invoke-virtual {v0}, La1/i;->e()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, La1/e;->b:La1/i;

    .line 18
    .line 19
    invoke-virtual {v0}, La1/i;->f()V

    .line 20
    .line 21
    .line 22
    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 23
    .line 24
    const/16 v1, 0x21

    .line 25
    .line 26
    if-lt v0, v1, :cond_1

    .line 27
    .line 28
    invoke-static {p0}, La1/b;->e(La1/e;)Landroid/window/OnBackInvokedDispatcher;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v1, p0, La1/e;->d:Landroid/window/OnBackInvokedCallback;

    .line 33
    .line 34
    invoke-static {v0, v1}, La1/b;->s(Landroid/window/OnBackInvokedDispatcher;Landroid/window/OnBackInvokedCallback;)V

    .line 35
    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    iput-boolean v0, p0, La1/e;->a:Z

    .line 39
    .line 40
    :cond_1
    iget-object v0, p0, La1/e;->b:La1/i;

    .line 41
    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    const/4 v1, 0x0

    .line 45
    iput-object v1, v0, La1/i;->a:La1/e;

    .line 46
    .line 47
    iput-object v1, v0, La1/i;->b:Lb1/c;

    .line 48
    .line 49
    iput-object v1, v0, La1/i;->c:La1/r;

    .line 50
    .line 51
    iput-object v1, v0, La1/i;->d:LE/d;

    .line 52
    .line 53
    iput-object v1, v0, La1/i;->e:LH/p;

    .line 54
    .line 55
    iput-object v1, p0, La1/e;->b:La1/i;

    .line 56
    .line 57
    :cond_2
    iget-object v0, p0, La1/e;->c:Landroidx/lifecycle/j;

    .line 58
    .line 59
    sget-object v1, Landroidx/lifecycle/d;->ON_DESTROY:Landroidx/lifecycle/d;

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Landroidx/lifecycle/j;->a(Landroidx/lifecycle/d;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public final onNewIntent(Landroid/content/Intent;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onNewIntent(Landroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "onNewIntent"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, La1/e;->k(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_4

    .line 11
    .line 12
    iget-object v0, p0, La1/e;->b:La1/i;

    .line 13
    .line 14
    invoke-virtual {v0}, La1/i;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, La1/i;->b:Lb1/c;

    .line 18
    .line 19
    if-eqz v1, :cond_3

    .line 20
    .line 21
    iget-object v1, v1, Lb1/c;->d:LC0/b;

    .line 22
    .line 23
    invoke-virtual {v1}, LC0/b;->f()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    const/4 v3, 0x0

    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    const-string v2, "FlutterEngineConnectionRegistry#onNewIntent"

    .line 31
    .line 32
    invoke-static {v2}, Lt1/a;->b(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    :try_start_0
    iget-object v1, v1, LC0/b;->h:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v1, LE/l;

    .line 38
    .line 39
    iget-object v1, v1, LE/l;->d:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v1, Ljava/util/HashSet;

    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    if-nez v2, :cond_0

    .line 52
    .line 53
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_0
    :try_start_1
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-nez p1, :cond_1

    .line 62
    .line 63
    throw v3

    .line 64
    :cond_1
    new-instance p1, Ljava/lang/ClassCastException;

    .line 65
    .line 66
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 67
    .line 68
    .line 69
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 70
    :catchall_0
    move-exception p1

    .line 71
    :try_start_2
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :catchall_1
    move-exception v0

    .line 76
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 77
    .line 78
    .line 79
    :goto_0
    throw p1

    .line 80
    :cond_2
    const-string v1, "FlutterEngineCxnRegstry"

    .line 81
    .line 82
    const-string v2, "Attempted to notify ActivityAware plugins of onNewIntent, but no Activity was attached."

    .line 83
    .line 84
    invoke-static {v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 85
    .line 86
    .line 87
    :goto_1
    invoke-virtual {v0, p1}, La1/i;->d(Landroid/content/Intent;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    if-eqz p1, :cond_4

    .line 92
    .line 93
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    if-nez v1, :cond_4

    .line 98
    .line 99
    iget-object v0, v0, La1/i;->b:Lb1/c;

    .line 100
    .line 101
    iget-object v0, v0, Lb1/c;->i:Lk1/a;

    .line 102
    .line 103
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    new-instance v1, Ljava/util/HashMap;

    .line 107
    .line 108
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 109
    .line 110
    .line 111
    const-string v2, "location"

    .line 112
    .line 113
    invoke-virtual {v1, v2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    iget-object p1, v0, Lk1/a;->a:Ll1/i;

    .line 117
    .line 118
    const-string v0, "pushRouteInformation"

    .line 119
    .line 120
    invoke-virtual {p1, v0, v1, v3}, Ll1/i;->a(Ljava/lang/String;Ljava/lang/Object;Lk1/k;)V

    .line 121
    .line 122
    .line 123
    return-void

    .line 124
    :cond_3
    const-string p1, "FlutterActivityAndFragmentDelegate"

    .line 125
    .line 126
    const-string v0, "onNewIntent() invoked before FlutterFragment was attached to an Activity."

    .line 127
    .line 128
    invoke-static {p1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 129
    .line 130
    .line 131
    :cond_4
    return-void
.end method

.method public final onPause()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onPause()V

    .line 2
    .line 3
    .line 4
    const-string v0, "onPause"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, La1/e;->k(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, La1/e;->b:La1/i;

    .line 13
    .line 14
    invoke-virtual {v0}, La1/i;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, La1/i;->a:La1/e;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    iget-object v0, v0, La1/i;->b:Lb1/c;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    iget-object v0, v0, Lb1/c;->g:LH/m;

    .line 27
    .line 28
    const/4 v1, 0x3

    .line 29
    iget-boolean v2, v0, LH/m;->c:Z

    .line 30
    .line 31
    invoke-virtual {v0, v1, v2}, LH/m;->e(IZ)V

    .line 32
    .line 33
    .line 34
    :cond_0
    iget-object v0, p0, La1/e;->c:Landroidx/lifecycle/j;

    .line 35
    .line 36
    sget-object v1, Landroidx/lifecycle/d;->ON_PAUSE:Landroidx/lifecycle/d;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroidx/lifecycle/j;->a(Landroidx/lifecycle/d;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final onPostResume()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onPostResume()V

    .line 2
    .line 3
    .line 4
    const-string v0, "onPostResume"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, La1/e;->k(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    iget-object v0, p0, La1/e;->b:La1/i;

    .line 13
    .line 14
    invoke-virtual {v0}, La1/i;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, La1/i;->b:Lb1/c;

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    iget-object v1, v0, La1/i;->d:LE/d;

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-virtual {v1}, LE/d;->j()V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object v0, v0, La1/i;->b:Lb1/c;

    .line 29
    .line 30
    iget-object v0, v0, Lb1/c;->s:Lio/flutter/plugin/platform/r;

    .line 31
    .line 32
    invoke-virtual {v0}, Lio/flutter/plugin/platform/r;->h()V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    const-string v0, "FlutterActivityAndFragmentDelegate"

    .line 37
    .line 38
    const-string v1, "onPostResume() invoked before FlutterFragment was attached to an Activity."

    .line 39
    .line 40
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    :cond_2
    return-void
.end method

.method public final onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 1

    .line 1
    const-string p1, "onRequestPermissionsResult"

    .line 2
    .line 3
    invoke-virtual {p0, p1}, La1/e;->k(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_4

    .line 8
    .line 9
    iget-object p1, p0, La1/e;->b:La1/i;

    .line 10
    .line 11
    invoke-virtual {p1}, La1/i;->c()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p1, La1/i;->b:Lb1/c;

    .line 15
    .line 16
    if-eqz v0, :cond_3

    .line 17
    .line 18
    invoke-static {p2}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    invoke-static {p3}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    iget-object p1, p1, La1/i;->b:Lb1/c;

    .line 25
    .line 26
    iget-object p1, p1, Lb1/c;->d:LC0/b;

    .line 27
    .line 28
    invoke-virtual {p1}, LC0/b;->f()Z

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    if-eqz p2, :cond_2

    .line 33
    .line 34
    const-string p2, "FlutterEngineConnectionRegistry#onRequestPermissionsResult"

    .line 35
    .line 36
    invoke-static {p2}, Lt1/a;->b(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    :try_start_0
    iget-object p1, p1, LC0/b;->h:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p1, LE/l;

    .line 42
    .line 43
    iget-object p1, p1, LE/l;->b:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p1, Ljava/util/HashSet;

    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    if-nez p2, :cond_0

    .line 56
    .line 57
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_0
    :try_start_1
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-nez p1, :cond_1

    .line 66
    .line 67
    const/4 p1, 0x0

    .line 68
    throw p1

    .line 69
    :cond_1
    new-instance p1, Ljava/lang/ClassCastException;

    .line 70
    .line 71
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 72
    .line 73
    .line 74
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 75
    :catchall_0
    move-exception p1

    .line 76
    :try_start_2
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :catchall_1
    move-exception p2

    .line 81
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 82
    .line 83
    .line 84
    :goto_0
    throw p1

    .line 85
    :cond_2
    const-string p1, "FlutterEngineCxnRegstry"

    .line 86
    .line 87
    const-string p2, "Attempted to notify ActivityAware plugins of onRequestPermissionsResult, but no Activity was attached."

    .line 88
    .line 89
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_3
    const-string p1, "FlutterActivityAndFragmentDelegate"

    .line 94
    .line 95
    const-string p2, "onRequestPermissionResult() invoked before FlutterFragment was attached to an Activity."

    .line 96
    .line 97
    invoke-static {p1, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 98
    .line 99
    .line 100
    :cond_4
    return-void
.end method

.method public final onResume()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, La1/e;->c:Landroidx/lifecycle/j;

    .line 5
    .line 6
    sget-object v1, Landroidx/lifecycle/d;->ON_RESUME:Landroidx/lifecycle/d;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroidx/lifecycle/j;->a(Landroidx/lifecycle/d;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "onResume"

    .line 12
    .line 13
    invoke-virtual {p0, v0}, La1/e;->k(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, La1/e;->b:La1/i;

    .line 20
    .line 21
    invoke-virtual {v0}, La1/i;->c()V

    .line 22
    .line 23
    .line 24
    iget-object v1, v0, La1/i;->b:Lb1/c;

    .line 25
    .line 26
    iget-object v1, v1, Lb1/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 27
    .line 28
    invoke-virtual {v1}, Lio/flutter/embedding/engine/renderer/j;->i()V

    .line 29
    .line 30
    .line 31
    iget-object v1, v0, La1/i;->a:La1/e;

    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    iget-object v0, v0, La1/i;->b:Lb1/c;

    .line 37
    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    iget-object v0, v0, Lb1/c;->g:LH/m;

    .line 41
    .line 42
    const/4 v1, 0x2

    .line 43
    iget-boolean v2, v0, LH/m;->c:Z

    .line 44
    .line 45
    invoke-virtual {v0, v1, v2}, LH/m;->e(IZ)V

    .line 46
    .line 47
    .line 48
    :cond_0
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "onSaveInstanceState"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, La1/e;->k(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_4

    .line 11
    .line 12
    iget-object v0, p0, La1/e;->b:La1/i;

    .line 13
    .line 14
    invoke-virtual {v0}, La1/i;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, La1/i;->a:La1/e;

    .line 18
    .line 19
    invoke-virtual {v1}, La1/e;->j()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    iget-object v1, v0, La1/i;->b:Lb1/c;

    .line 26
    .line 27
    iget-object v1, v1, Lb1/c;->k:Lk1/l;

    .line 28
    .line 29
    iget-object v1, v1, Lk1/l;->b:[B

    .line 30
    .line 31
    const-string v2, "framework"

    .line 32
    .line 33
    invoke-virtual {p1, v2, v1}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object v1, v0, La1/i;->a:La1/e;

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    new-instance v1, Landroid/os/Bundle;

    .line 42
    .line 43
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 44
    .line 45
    .line 46
    iget-object v2, v0, La1/i;->b:Lb1/c;

    .line 47
    .line 48
    iget-object v2, v2, Lb1/c;->d:LC0/b;

    .line 49
    .line 50
    invoke-virtual {v2}, LC0/b;->f()Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-eqz v3, :cond_3

    .line 55
    .line 56
    const-string v3, "FlutterEngineConnectionRegistry#onSaveInstanceState"

    .line 57
    .line 58
    invoke-static {v3}, Lt1/a;->b(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    :try_start_0
    iget-object v2, v2, LC0/b;->h:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v2, LE/l;

    .line 64
    .line 65
    iget-object v2, v2, LE/l;->f:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v2, Ljava/util/HashSet;

    .line 68
    .line 69
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 74
    .line 75
    .line 76
    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 77
    if-nez v3, :cond_1

    .line 78
    .line 79
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_1
    :try_start_1
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    if-nez p1, :cond_2

    .line 88
    .line 89
    const/4 p1, 0x0

    .line 90
    throw p1

    .line 91
    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    .line 92
    .line 93
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 94
    .line 95
    .line 96
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 97
    :catchall_0
    move-exception p1

    .line 98
    :try_start_2
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :catchall_1
    move-exception v0

    .line 103
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 104
    .line 105
    .line 106
    :goto_0
    throw p1

    .line 107
    :cond_3
    const-string v2, "FlutterEngineCxnRegstry"

    .line 108
    .line 109
    const-string v3, "Attempted to notify ActivityAware plugins of onSaveInstanceState, but no Activity was attached."

    .line 110
    .line 111
    invoke-static {v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 112
    .line 113
    .line 114
    :goto_1
    const-string v2, "plugins"

    .line 115
    .line 116
    invoke-virtual {p1, v2, v1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 117
    .line 118
    .line 119
    iget-object v1, v0, La1/i;->a:La1/e;

    .line 120
    .line 121
    invoke-virtual {v1}, La1/e;->d()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    if-eqz v1, :cond_4

    .line 126
    .line 127
    iget-object v1, v0, La1/i;->a:La1/e;

    .line 128
    .line 129
    invoke-virtual {v1}, La1/e;->i()Z

    .line 130
    .line 131
    .line 132
    move-result v1

    .line 133
    if-nez v1, :cond_4

    .line 134
    .line 135
    iget-object v0, v0, La1/i;->a:La1/e;

    .line 136
    .line 137
    iget-boolean v0, v0, La1/e;->a:Z

    .line 138
    .line 139
    const-string v1, "enableOnBackInvokedCallbackState"

    .line 140
    .line 141
    invoke-virtual {p1, v1, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 142
    .line 143
    .line 144
    :cond_4
    return-void
.end method

.method public final onStart()V
    .locals 6

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, La1/e;->c:Landroidx/lifecycle/j;

    .line 5
    .line 6
    sget-object v1, Landroidx/lifecycle/d;->ON_START:Landroidx/lifecycle/d;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroidx/lifecycle/j;->a(Landroidx/lifecycle/d;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "onStart"

    .line 12
    .line 13
    invoke-virtual {p0, v0}, La1/e;->k(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_7

    .line 18
    .line 19
    iget-object v0, p0, La1/e;->b:La1/i;

    .line 20
    .line 21
    invoke-virtual {v0}, La1/i;->c()V

    .line 22
    .line 23
    .line 24
    iget-object v1, v0, La1/i;->a:La1/e;

    .line 25
    .line 26
    invoke-virtual {v1}, La1/e;->d()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    goto/16 :goto_2

    .line 33
    .line 34
    :cond_0
    iget-object v1, v0, La1/i;->b:Lb1/c;

    .line 35
    .line 36
    iget-object v1, v1, Lb1/c;->c:Lc1/b;

    .line 37
    .line 38
    iget-boolean v1, v1, Lc1/b;->o:Z

    .line 39
    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    goto/16 :goto_2

    .line 43
    .line 44
    :cond_1
    iget-object v1, v0, La1/i;->a:La1/e;

    .line 45
    .line 46
    invoke-virtual {v1}, La1/e;->f()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    if-nez v1, :cond_2

    .line 51
    .line 52
    iget-object v1, v0, La1/i;->a:La1/e;

    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v0, v1}, La1/i;->d(Landroid/content/Intent;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    if-nez v1, :cond_2

    .line 66
    .line 67
    const-string v1, "/"

    .line 68
    .line 69
    :cond_2
    iget-object v2, v0, La1/i;->a:La1/e;

    .line 70
    .line 71
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    const/4 v3, 0x0

    .line 75
    :try_start_0
    invoke-virtual {v2}, La1/e;->g()Landroid/os/Bundle;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    if-eqz v2, :cond_3

    .line 80
    .line 81
    const-string v4, "io.flutter.EntrypointUri"

    .line 82
    .line 83
    invoke-virtual {v2, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v2
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 87
    goto :goto_0

    .line 88
    :catch_0
    :cond_3
    move-object v2, v3

    .line 89
    :goto_0
    iget-object v4, v0, La1/i;->a:La1/e;

    .line 90
    .line 91
    invoke-virtual {v4}, La1/e;->e()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    iget-object v4, v0, La1/i;->b:Lb1/c;

    .line 95
    .line 96
    iget-object v4, v4, Lb1/c;->i:Lk1/a;

    .line 97
    .line 98
    iget-object v4, v4, Lk1/a;->a:Ll1/i;

    .line 99
    .line 100
    const-string v5, "setInitialRoute"

    .line 101
    .line 102
    invoke-virtual {v4, v5, v1, v3}, Ll1/i;->a(Ljava/lang/String;Ljava/lang/Object;Lk1/k;)V

    .line 103
    .line 104
    .line 105
    iget-object v1, v0, La1/i;->a:La1/e;

    .line 106
    .line 107
    invoke-virtual {v1}, La1/e;->b()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    if-eqz v1, :cond_4

    .line 112
    .line 113
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    if-eqz v3, :cond_5

    .line 118
    .line 119
    :cond_4
    invoke-static {}, LC/d;->X()LC/d;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    iget-object v1, v1, LC/d;->k:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast v1, Lf1/c;

    .line 126
    .line 127
    iget-object v1, v1, Lf1/c;->e:LC/p;

    .line 128
    .line 129
    iget-object v1, v1, LC/p;->j:Ljava/lang/Object;

    .line 130
    .line 131
    check-cast v1, Ljava/lang/String;

    .line 132
    .line 133
    :cond_5
    if-nez v2, :cond_6

    .line 134
    .line 135
    new-instance v2, Lc1/a;

    .line 136
    .line 137
    iget-object v3, v0, La1/i;->a:La1/e;

    .line 138
    .line 139
    invoke-virtual {v3}, La1/e;->e()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    invoke-direct {v2, v1, v3}, Lc1/a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_6
    new-instance v3, Lc1/a;

    .line 148
    .line 149
    iget-object v4, v0, La1/i;->a:La1/e;

    .line 150
    .line 151
    invoke-virtual {v4}, La1/e;->e()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v4

    .line 155
    invoke-direct {v3, v1, v2, v4}, Lc1/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    move-object v2, v3

    .line 159
    :goto_1
    iget-object v1, v0, La1/i;->b:Lb1/c;

    .line 160
    .line 161
    iget-object v1, v1, Lb1/c;->c:Lc1/b;

    .line 162
    .line 163
    iget-object v3, v0, La1/i;->a:La1/e;

    .line 164
    .line 165
    invoke-virtual {v3}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    const-string v4, "dart_entrypoint_args"

    .line 170
    .line 171
    invoke-virtual {v3, v4}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    check-cast v3, Ljava/util/List;

    .line 176
    .line 177
    invoke-virtual {v1, v2, v3}, Lc1/b;->a(Lc1/a;Ljava/util/List;)V

    .line 178
    .line 179
    .line 180
    :goto_2
    iget-object v1, v0, La1/i;->k:Ljava/lang/Integer;

    .line 181
    .line 182
    if-eqz v1, :cond_7

    .line 183
    .line 184
    iget-object v0, v0, La1/i;->c:La1/r;

    .line 185
    .line 186
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 187
    .line 188
    .line 189
    move-result v1

    .line 190
    invoke-virtual {v0, v1}, La1/r;->setVisibility(I)V

    .line 191
    .line 192
    .line 193
    :cond_7
    return-void
.end method

.method public final onStop()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onStop()V

    .line 2
    .line 3
    .line 4
    const-string v0, "onStop"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, La1/e;->k(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, La1/e;->b:La1/i;

    .line 13
    .line 14
    invoke-virtual {v0}, La1/i;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, La1/i;->a:La1/e;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    iget-object v1, v0, La1/i;->b:Lb1/c;

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    iget-object v1, v1, Lb1/c;->g:LH/m;

    .line 27
    .line 28
    const/4 v2, 0x5

    .line 29
    iget-boolean v3, v1, LH/m;->c:Z

    .line 30
    .line 31
    invoke-virtual {v1, v2, v3}, LH/m;->e(IZ)V

    .line 32
    .line 33
    .line 34
    :cond_0
    iget-object v1, v0, La1/i;->c:La1/r;

    .line 35
    .line 36
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iput-object v1, v0, La1/i;->k:Ljava/lang/Integer;

    .line 45
    .line 46
    iget-object v1, v0, La1/i;->c:La1/r;

    .line 47
    .line 48
    const/16 v2, 0x8

    .line 49
    .line 50
    invoke-virtual {v1, v2}, La1/r;->setVisibility(I)V

    .line 51
    .line 52
    .line 53
    iget-object v0, v0, La1/i;->b:Lb1/c;

    .line 54
    .line 55
    if-eqz v0, :cond_1

    .line 56
    .line 57
    iget-object v0, v0, Lb1/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 58
    .line 59
    const/16 v1, 0x28

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Lio/flutter/embedding/engine/renderer/j;->f(I)V

    .line 62
    .line 63
    .line 64
    :cond_1
    iget-object v0, p0, La1/e;->c:Landroidx/lifecycle/j;

    .line 65
    .line 66
    sget-object v1, Landroidx/lifecycle/d;->ON_STOP:Landroidx/lifecycle/d;

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroidx/lifecycle/j;->a(Landroidx/lifecycle/d;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public final onTrimMemory(I)V
    .locals 6

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onTrimMemory(I)V

    .line 2
    .line 3
    .line 4
    const-string v0, "onTrimMemory"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, La1/e;->k(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_3

    .line 11
    .line 12
    iget-object v0, p0, La1/e;->b:La1/i;

    .line 13
    .line 14
    invoke-virtual {v0}, La1/i;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, La1/i;->b:Lb1/c;

    .line 18
    .line 19
    if-eqz v1, :cond_3

    .line 20
    .line 21
    iget-boolean v2, v0, La1/i;->i:Z

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    const/16 v2, 0xa

    .line 27
    .line 28
    if-lt p1, v2, :cond_1

    .line 29
    .line 30
    iget-object v1, v1, Lb1/c;->c:Lc1/b;

    .line 31
    .line 32
    iget-object v1, v1, Lc1/b;->j:Lio/flutter/embedding/engine/FlutterJNI;

    .line 33
    .line 34
    invoke-virtual {v1}, Lio/flutter/embedding/engine/FlutterJNI;->isAttached()Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_0

    .line 39
    .line 40
    invoke-virtual {v1}, Lio/flutter/embedding/engine/FlutterJNI;->notifyLowMemoryWarning()V

    .line 41
    .line 42
    .line 43
    :cond_0
    iget-object v1, v0, La1/i;->b:Lb1/c;

    .line 44
    .line 45
    iget-object v1, v1, Lb1/c;->q:Lk1/b;

    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    new-instance v2, Ljava/util/HashMap;

    .line 51
    .line 52
    const/4 v4, 0x1

    .line 53
    invoke-direct {v2, v4}, Ljava/util/HashMap;-><init>(I)V

    .line 54
    .line 55
    .line 56
    const-string v4, "type"

    .line 57
    .line 58
    const-string v5, "memoryPressure"

    .line 59
    .line 60
    invoke-virtual {v2, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    iget-object v1, v1, Lk1/b;->a:LC/p;

    .line 64
    .line 65
    invoke-virtual {v1, v2, v3}, LC/p;->v(Ljava/io/Serializable;Ll1/c;)V

    .line 66
    .line 67
    .line 68
    :cond_1
    iget-object v1, v0, La1/i;->b:Lb1/c;

    .line 69
    .line 70
    iget-object v1, v1, Lb1/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 71
    .line 72
    invoke-virtual {v1, p1}, Lio/flutter/embedding/engine/renderer/j;->f(I)V

    .line 73
    .line 74
    .line 75
    iget-object v0, v0, La1/i;->b:Lb1/c;

    .line 76
    .line 77
    iget-object v0, v0, Lb1/c;->s:Lio/flutter/plugin/platform/r;

    .line 78
    .line 79
    const/16 v1, 0x28

    .line 80
    .line 81
    if-ge p1, v1, :cond_2

    .line 82
    .line 83
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_2
    iget-object p1, v0, Lio/flutter/plugin/platform/r;->s:Ljava/util/HashMap;

    .line 88
    .line 89
    invoke-virtual {p1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_3

    .line 102
    .line 103
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    check-cast v0, Lio/flutter/plugin/platform/C;

    .line 108
    .line 109
    iget-object v0, v0, Lio/flutter/plugin/platform/C;->h:Landroid/hardware/display/VirtualDisplay;

    .line 110
    .line 111
    invoke-virtual {v0, v3}, Landroid/hardware/display/VirtualDisplay;->setSurface(Landroid/view/Surface;)V

    .line 112
    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_3
    return-void
.end method

.method public final onUserLeaveHint()V
    .locals 2

    .line 1
    const-string v0, "onUserLeaveHint"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, La1/e;->k(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_4

    .line 8
    .line 9
    iget-object v0, p0, La1/e;->b:La1/i;

    .line 10
    .line 11
    invoke-virtual {v0}, La1/i;->c()V

    .line 12
    .line 13
    .line 14
    iget-object v0, v0, La1/i;->b:Lb1/c;

    .line 15
    .line 16
    if-eqz v0, :cond_3

    .line 17
    .line 18
    iget-object v0, v0, Lb1/c;->d:LC0/b;

    .line 19
    .line 20
    invoke-virtual {v0}, LC0/b;->f()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    const-string v1, "FlutterEngineConnectionRegistry#onUserLeaveHint"

    .line 27
    .line 28
    invoke-static {v1}, Lt1/a;->b(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    :try_start_0
    iget-object v0, v0, LC0/b;->h:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, LE/l;

    .line 34
    .line 35
    iget-object v0, v0, LE/l;->e:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v0, Ljava/util/HashSet;

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    if-nez v1, :cond_0

    .line 48
    .line 49
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_0
    :try_start_1
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    if-nez v0, :cond_1

    .line 58
    .line 59
    const/4 v0, 0x0

    .line 60
    throw v0

    .line 61
    :cond_1
    new-instance v0, Ljava/lang/ClassCastException;

    .line 62
    .line 63
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 64
    .line 65
    .line 66
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 67
    :catchall_0
    move-exception v0

    .line 68
    :try_start_2
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :catchall_1
    move-exception v1

    .line 73
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 74
    .line 75
    .line 76
    :goto_0
    throw v0

    .line 77
    :cond_2
    const-string v0, "FlutterEngineCxnRegstry"

    .line 78
    .line 79
    const-string v1, "Attempted to notify ActivityAware plugins of onUserLeaveHint, but no Activity was attached."

    .line 80
    .line 81
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_3
    const-string v0, "FlutterActivityAndFragmentDelegate"

    .line 86
    .line 87
    const-string v1, "onUserLeaveHint() invoked before FlutterFragment was attached to an Activity."

    .line 88
    .line 89
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 90
    .line 91
    .line 92
    :cond_4
    return-void
.end method

.method public final onWindowFocusChanged(Z)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onWindowFocusChanged(Z)V

    .line 2
    .line 3
    .line 4
    const-string v0, "onWindowFocusChanged"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, La1/e;->k(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, La1/e;->b:La1/i;

    .line 13
    .line 14
    invoke-virtual {v0}, La1/i;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, La1/i;->a:La1/e;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    iget-object v0, v0, La1/i;->b:Lb1/c;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object v0, v0, Lb1/c;->g:LH/m;

    .line 27
    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    iget p1, v0, LH/m;->a:I

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    invoke-virtual {v0, p1, v1}, LH/m;->e(IZ)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    iget p1, v0, LH/m;->a:I

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-virtual {v0, p1, v1}, LH/m;->e(IZ)V

    .line 41
    .line 42
    .line 43
    :cond_1
    return-void
.end method

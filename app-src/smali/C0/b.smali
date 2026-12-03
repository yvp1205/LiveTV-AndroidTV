.class public final LC0/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Z

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public final f:Ljava/io/Serializable;

.field public g:Ljava/lang/Object;

.field public h:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lb1/c;Lf1/c;)V
    .locals 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LC0/b;->b:Ljava/lang/Object;

    .line 3
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LC0/b;->f:Ljava/io/Serializable;

    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, LC0/b;->a:Z

    .line 5
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 6
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 8
    iput-object p2, p0, LC0/b;->c:Ljava/lang/Object;

    .line 9
    iput-object p3, p0, LC0/b;->d:Ljava/lang/Object;

    .line 10
    new-instance v1, Lh1/a;

    .line 11
    iget-object v4, p2, Lb1/c;->c:Lc1/b;

    .line 12
    iget-object v5, p2, Lb1/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 13
    iget-object p3, p2, Lb1/c;->s:Lio/flutter/plugin/platform/r;

    .line 14
    iget-object v6, p3, Lio/flutter/plugin/platform/r;->j:Lio/flutter/plugin/platform/n;

    move-object v2, p1

    move-object v3, p2

    .line 15
    invoke-direct/range {v1 .. v6}, Lh1/a;-><init>(Landroid/content/Context;Lb1/c;Ll1/f;Lio/flutter/embedding/engine/renderer/j;Lio/flutter/plugin/platform/n;)V

    iput-object v1, p0, LC0/b;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/res/AssetManager;Ljava/util/concurrent/Executor;LC0/e;Ljava/lang/String;Ljava/io/File;)V
    .locals 0

    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    .line 17
    iput-boolean p1, p0, LC0/b;->a:Z

    .line 18
    iput-object p2, p0, LC0/b;->b:Ljava/lang/Object;

    .line 19
    iput-object p3, p0, LC0/b;->c:Ljava/lang/Object;

    .line 20
    iput-object p4, p0, LC0/b;->g:Ljava/lang/Object;

    .line 21
    iput-object p5, p0, LC0/b;->f:Ljava/io/Serializable;

    .line 22
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p2, 0x22

    const/4 p3, 0x0

    if-le p1, p2, :cond_0

    goto :goto_0

    :cond_0
    packed-switch p1, :pswitch_data_0

    goto :goto_0

    .line 23
    :pswitch_0
    sget-object p3, LC0/f;->d:[B

    goto :goto_0

    .line 24
    :pswitch_1
    sget-object p3, LC0/f;->e:[B

    goto :goto_0

    .line 25
    :pswitch_2
    sget-object p3, LC0/f;->f:[B

    goto :goto_0

    .line 26
    :pswitch_3
    sget-object p3, LC0/f;->g:[B

    goto :goto_0

    .line 27
    :pswitch_4
    sget-object p3, LC0/f;->h:[B

    .line 28
    :goto_0
    iput-object p3, p0, LC0/b;->d:Ljava/lang/Object;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x18
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public a(Lh1/b;)V
    .locals 4

    .line 1
    iget-object v0, p0, LC0/b;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/HashMap;

    .line 4
    .line 5
    const-string v1, "Attempted to register plugin ("

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const-string v3, "FlutterEngineConnectionRegistry#add "

    .line 16
    .line 17
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-static {v2}, Lt1/a;->b(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    const-string v0, "FlutterEngineCxnRegstry"

    .line 35
    .line 36
    new-instance v2, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string p1, ") but it was already registered with this FlutterEngine ("

    .line 45
    .line 46
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, LC0/b;->c:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p1, Lb1/c;

    .line 52
    .line 53
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string p1, ")."

    .line 57
    .line 58
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-static {v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 66
    .line 67
    .line 68
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :catchall_0
    move-exception p1

    .line 73
    goto :goto_0

    .line 74
    :cond_0
    :try_start_1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, LC0/b;->e:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v0, Lh1/a;

    .line 87
    .line 88
    invoke-interface {p1, v0}, Lh1/b;->onAttachedToEngine(Lh1/a;)V

    .line 89
    .line 90
    .line 91
    instance-of v0, p1, Li1/a;

    .line 92
    .line 93
    if-eqz v0, :cond_1

    .line 94
    .line 95
    move-object v0, p1

    .line 96
    check-cast v0, Li1/a;

    .line 97
    .line 98
    iget-object v1, p0, LC0/b;->f:Ljava/io/Serializable;

    .line 99
    .line 100
    check-cast v1, Ljava/util/HashMap;

    .line 101
    .line 102
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0}, LC0/b;->f()Z

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    if-eqz p1, :cond_1

    .line 114
    .line 115
    iget-object p1, p0, LC0/b;->h:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast p1, LE/l;

    .line 118
    .line 119
    invoke-interface {v0, p1}, Li1/a;->onAttachedToActivity(Li1/b;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 120
    .line 121
    .line 122
    :cond_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :goto_0
    :try_start_2
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 127
    .line 128
    .line 129
    goto :goto_1

    .line 130
    :catchall_1
    move-exception v0

    .line 131
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 132
    .line 133
    .line 134
    :goto_1
    throw p1
.end method

.method public b(La1/e;Landroidx/lifecycle/j;)V
    .locals 6

    .line 1
    new-instance v0, LE/l;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, LE/l;-><init>(Landroid/app/Activity;Landroidx/lifecycle/f;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, LC0/b;->h:Ljava/lang/Object;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    const/4 v0, 0x0

    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    const-string v1, "enable-software-rendering"

    .line 16
    .line 17
    invoke-virtual {p2, v1, v0}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move p2, v0

    .line 23
    :goto_0
    if-eqz p2, :cond_1

    .line 24
    .line 25
    sget-object v1, Lb1/e;->h:Lb1/d;

    .line 26
    .line 27
    iget-object v1, v1, Lb1/d;->b:Ljava/lang/String;

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    iget-object p2, p0, LC0/b;->d:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p2, Lf1/c;

    .line 33
    .line 34
    iget-boolean p2, p2, Lf1/c;->a:Z

    .line 35
    .line 36
    :goto_1
    iget-object v1, p0, LC0/b;->c:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v1, Lb1/c;

    .line 39
    .line 40
    iget-object v2, v1, Lb1/c;->s:Lio/flutter/plugin/platform/r;

    .line 41
    .line 42
    iput-boolean p2, v2, Lio/flutter/plugin/platform/r;->E:Z

    .line 43
    .line 44
    iget-object p2, v1, Lb1/c;->u:LC/d;

    .line 45
    .line 46
    iget-object v2, v1, Lb1/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 47
    .line 48
    iget-object v1, v1, Lb1/c;->c:Lc1/b;

    .line 49
    .line 50
    iget-object v3, p2, LC/d;->k:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v3, Lio/flutter/plugin/platform/r;

    .line 53
    .line 54
    iget-object v4, v3, Lio/flutter/plugin/platform/r;->l:La1/e;

    .line 55
    .line 56
    const-string v5, "A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached."

    .line 57
    .line 58
    if-nez v4, :cond_5

    .line 59
    .line 60
    iput-object p1, v3, Lio/flutter/plugin/platform/r;->l:La1/e;

    .line 61
    .line 62
    iput-object v2, v3, Lio/flutter/plugin/platform/r;->o:Lio/flutter/embedding/engine/renderer/j;

    .line 63
    .line 64
    new-instance v2, LC/d;

    .line 65
    .line 66
    const/16 v4, 0x18

    .line 67
    .line 68
    invoke-direct {v2, v1, v4}, LC/d;-><init>(Lc1/b;I)V

    .line 69
    .line 70
    .line 71
    iput-object v2, v3, Lio/flutter/plugin/platform/r;->q:LC/d;

    .line 72
    .line 73
    iget-object v2, p2, LC/d;->l:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v2, Lio/flutter/plugin/platform/q;

    .line 76
    .line 77
    iget-object v4, v2, Lio/flutter/plugin/platform/q;->l:La1/e;

    .line 78
    .line 79
    if-nez v4, :cond_4

    .line 80
    .line 81
    iput-object p1, v2, Lio/flutter/plugin/platform/q;->l:La1/e;

    .line 82
    .line 83
    new-instance p1, LC/d;

    .line 84
    .line 85
    const/16 v4, 0x17

    .line 86
    .line 87
    invoke-direct {p1, v1, v4}, LC/d;-><init>(Lc1/b;I)V

    .line 88
    .line 89
    .line 90
    iput-object p1, v2, Lio/flutter/plugin/platform/q;->p:LC/d;

    .line 91
    .line 92
    iget-object v1, v2, Lio/flutter/plugin/platform/q;->z:Lio/flutter/plugin/platform/n;

    .line 93
    .line 94
    iput-object v1, p1, LC/d;->l:Ljava/lang/Object;

    .line 95
    .line 96
    iget-object p1, v3, Lio/flutter/plugin/platform/r;->q:LC/d;

    .line 97
    .line 98
    iput-object p2, p1, LC/d;->l:Ljava/lang/Object;

    .line 99
    .line 100
    iget-object p1, p0, LC0/b;->f:Ljava/io/Serializable;

    .line 101
    .line 102
    check-cast p1, Ljava/util/HashMap;

    .line 103
    .line 104
    invoke-virtual {p1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 113
    .line 114
    .line 115
    move-result p2

    .line 116
    if-eqz p2, :cond_3

    .line 117
    .line 118
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p2

    .line 122
    check-cast p2, Li1/a;

    .line 123
    .line 124
    iget-boolean v1, p0, LC0/b;->a:Z

    .line 125
    .line 126
    if-eqz v1, :cond_2

    .line 127
    .line 128
    iget-object v1, p0, LC0/b;->h:Ljava/lang/Object;

    .line 129
    .line 130
    check-cast v1, LE/l;

    .line 131
    .line 132
    invoke-interface {p2, v1}, Li1/a;->onReattachedToActivityForConfigChanges(Li1/b;)V

    .line 133
    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_2
    iget-object v1, p0, LC0/b;->h:Ljava/lang/Object;

    .line 137
    .line 138
    check-cast v1, LE/l;

    .line 139
    .line 140
    invoke-interface {p2, v1}, Li1/a;->onAttachedToActivity(Li1/b;)V

    .line 141
    .line 142
    .line 143
    goto :goto_2

    .line 144
    :cond_3
    iput-boolean v0, p0, LC0/b;->a:Z

    .line 145
    .line 146
    return-void

    .line 147
    :cond_4
    new-instance p1, Ljava/lang/AssertionError;

    .line 148
    .line 149
    invoke-direct {p1, v5}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    throw p1

    .line 153
    :cond_5
    new-instance p1, Ljava/lang/AssertionError;

    .line 154
    .line 155
    invoke-direct {p1, v5}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    throw p1
.end method

.method public c()V
    .locals 2

    .line 1
    invoke-virtual {p0}, LC0/b;->f()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    const-string v0, "FlutterEngineConnectionRegistry#detachFromActivity"

    .line 8
    .line 9
    invoke-static {v0}, Lt1/a;->b(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :try_start_0
    iget-object v0, p0, LC0/b;->f:Ljava/io/Serializable;

    .line 13
    .line 14
    check-cast v0, Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Li1/a;

    .line 35
    .line 36
    invoke-interface {v1}, Li1/a;->onDetachedFromActivity()V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception v0

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    invoke-virtual {p0}, LC0/b;->d()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    .line 44
    .line 45
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :goto_1
    :try_start_1
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 50
    .line 51
    .line 52
    goto :goto_2

    .line 53
    :catchall_1
    move-exception v1

    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    :goto_2
    throw v0

    .line 58
    :cond_1
    const-string v0, "FlutterEngineCxnRegstry"

    .line 59
    .line 60
    const-string v1, "Attempted to detach plugins from an Activity when no Activity was attached."

    .line 61
    .line 62
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public d()V
    .locals 4

    .line 1
    iget-object v0, p0, LC0/b;->c:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lb1/c;

    .line 4
    .line 5
    iget-object v1, v0, Lb1/c;->s:Lio/flutter/plugin/platform/r;

    .line 6
    .line 7
    iget-object v2, v1, Lio/flutter/plugin/platform/r;->q:LC/d;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    iput-object v3, v2, LC/d;->l:Ljava/lang/Object;

    .line 13
    .line 14
    :cond_0
    invoke-virtual {v1}, Lio/flutter/plugin/platform/r;->c()V

    .line 15
    .line 16
    .line 17
    iput-object v3, v1, Lio/flutter/plugin/platform/r;->q:LC/d;

    .line 18
    .line 19
    iput-object v3, v1, Lio/flutter/plugin/platform/r;->l:La1/e;

    .line 20
    .line 21
    iput-object v3, v1, Lio/flutter/plugin/platform/r;->o:Lio/flutter/embedding/engine/renderer/j;

    .line 22
    .line 23
    iget-object v0, v0, Lb1/c;->t:Lio/flutter/plugin/platform/q;

    .line 24
    .line 25
    iget-object v1, v0, Lio/flutter/plugin/platform/q;->p:LC/d;

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    iput-object v3, v1, LC/d;->l:Ljava/lang/Object;

    .line 30
    .line 31
    :cond_1
    iget-object v1, v0, Lio/flutter/plugin/platform/q;->w:Landroid/view/Surface;

    .line 32
    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    invoke-virtual {v1}, Landroid/view/Surface;->release()V

    .line 36
    .line 37
    .line 38
    iput-object v3, v0, Lio/flutter/plugin/platform/q;->w:Landroid/view/Surface;

    .line 39
    .line 40
    iput-object v3, v0, Lio/flutter/plugin/platform/q;->x:Landroid/view/SurfaceControl;

    .line 41
    .line 42
    :cond_2
    iput-object v3, v0, Lio/flutter/plugin/platform/q;->p:LC/d;

    .line 43
    .line 44
    iput-object v3, v0, Lio/flutter/plugin/platform/q;->l:La1/e;

    .line 45
    .line 46
    iput-object v3, p0, LC0/b;->g:Ljava/lang/Object;

    .line 47
    .line 48
    iput-object v3, p0, LC0/b;->h:Ljava/lang/Object;

    .line 49
    .line 50
    return-void
.end method

.method public e()V
    .locals 1

    .line 1
    invoke-virtual {p0}, LC0/b;->f()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LC0/b;->c()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public f()Z
    .locals 1

    .line 1
    iget-object v0, p0, LC0/b;->g:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, La1/i;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public g(Landroid/content/res/AssetManager;Ljava/lang/String;)Ljava/io/FileInputStream;
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p1, p2}, Landroid/content/res/AssetManager;->openFd(Ljava/lang/String;)Landroid/content/res/AssetFileDescriptor;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Landroid/content/res/AssetFileDescriptor;->createInputStream()Ljava/io/FileInputStream;

    .line 6
    .line 7
    .line 8
    move-result-object p1
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-object p1

    .line 10
    :catch_0
    move-exception p1

    .line 11
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    const-string p2, "compressed"

    .line 18
    .line 19
    invoke-virtual {p1, p2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    iget-object p1, p0, LC0/b;->c:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p1, LC0/e;

    .line 28
    .line 29
    invoke-interface {p1}, LC0/e;->t()V

    .line 30
    .line 31
    .line 32
    :cond_0
    const/4 p1, 0x0

    .line 33
    return-object p1
.end method

.method public h(ILjava/io/Serializable;)V
    .locals 3

    .line 1
    iget-object v0, p0, LC0/b;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/concurrent/Executor;

    .line 4
    .line 5
    new-instance v1, LC0/a;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, p1, p2, v2}, LC0/a;-><init>(Ljava/lang/Object;ILjava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

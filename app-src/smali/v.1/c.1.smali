.class public final synthetic Lv/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR0/h;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;I)V
    .locals 0

    .line 1
    iput p2, p0, Lv/c;->j:I

    iput-object p1, p0, Lv/c;->k:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 9

    .line 1
    iget v0, p0, Lv/c;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lv/c;->k:Landroid/content/Context;

    .line 7
    .line 8
    sget-object v1, LP/h;->n:LS0/Z;

    .line 9
    .line 10
    const-class v1, LP/h;

    .line 11
    .line 12
    monitor-enter v1

    .line 13
    :try_start_0
    sget-object v2, LP/h;->t:LP/h;

    .line 14
    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    new-instance v2, LP/g;

    .line 18
    .line 19
    invoke-direct {v2, v0}, LP/g;-><init>(Landroid/content/Context;)V

    .line 20
    .line 21
    .line 22
    new-instance v3, LP/h;

    .line 23
    .line 24
    iget-object v4, v2, LP/g;->a:Landroid/content/Context;

    .line 25
    .line 26
    iget-object v5, v2, LP/g;->b:Ljava/util/HashMap;

    .line 27
    .line 28
    iget v6, v2, LP/g;->c:I

    .line 29
    .line 30
    iget-object v7, v2, LP/g;->d:Lr/q;

    .line 31
    .line 32
    iget-boolean v8, v2, LP/g;->e:Z

    .line 33
    .line 34
    invoke-direct/range {v3 .. v8}, LP/h;-><init>(Landroid/content/Context;Ljava/util/Map;ILr/q;Z)V

    .line 35
    .line 36
    .line 37
    sput-object v3, LP/h;->t:LP/h;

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
    :goto_0
    sget-object v0, LP/h;->t:LP/h;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    .line 44
    monitor-exit v1

    .line 45
    return-object v0

    .line 46
    :goto_1
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    throw v0

    .line 48
    :pswitch_0
    iget-object v0, p0, Lv/c;->k:Landroid/content/Context;

    .line 49
    .line 50
    new-instance v1, LO/r;

    .line 51
    .line 52
    invoke-direct {v1, v0}, LO/r;-><init>(Landroid/content/Context;)V

    .line 53
    .line 54
    .line 55
    return-object v1

    .line 56
    :pswitch_1
    iget-object v0, p0, Lv/c;->k:Landroid/content/Context;

    .line 57
    .line 58
    new-instance v1, LL/q;

    .line 59
    .line 60
    new-instance v2, LT/m;

    .line 61
    .line 62
    invoke-direct {v2}, LT/m;-><init>()V

    .line 63
    .line 64
    .line 65
    new-instance v3, Ll1/n;

    .line 66
    .line 67
    const/4 v4, 0x4

    .line 68
    invoke-direct {v3, v0, v4}, Ll1/n;-><init>(Landroid/content/Context;I)V

    .line 69
    .line 70
    .line 71
    invoke-direct {v1, v3, v2}, LL/q;-><init>(Ll1/n;LT/m;)V

    .line 72
    .line 73
    .line 74
    return-object v1

    .line 75
    :pswitch_2
    iget-object v0, p0, Lv/c;->k:Landroid/content/Context;

    .line 76
    .line 77
    new-instance v1, Lv/l;

    .line 78
    .line 79
    invoke-direct {v1, v0}, Lv/l;-><init>(Landroid/content/Context;)V

    .line 80
    .line 81
    .line 82
    return-object v1

    .line 83
    :pswitch_3
    iget-object v0, p0, Lv/c;->k:Landroid/content/Context;

    .line 84
    .line 85
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    const-string v1, "audio"

    .line 90
    .line 91
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    check-cast v0, Landroid/media/AudioManager;

    .line 96
    .line 97
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    return-object v0

    .line 101
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

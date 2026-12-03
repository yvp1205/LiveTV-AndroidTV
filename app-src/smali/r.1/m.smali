.class public final Lr/m;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lr/m;->a:I

    iput-object p1, p0, Lr/m;->b:Ljava/lang/Object;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 8

    .line 1
    iget v0, p0, Lr/m;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/content/BroadcastReceiver;->isInitialStickyBroadcast()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lr/m;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lx/e;

    .line 15
    .line 16
    iget-object v1, v0, Lx/e;->i:Lo/c;

    .line 17
    .line 18
    iget-object v2, v0, Lx/e;->h:Le1/b;

    .line 19
    .line 20
    invoke-static {p1, p2, v1, v2}, Lx/b;->b(Landroid/content/Context;Landroid/content/Intent;Lo/c;Le1/b;)Lx/b;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {v0, p1}, Lx/e;->a(Lx/b;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void

    .line 28
    :pswitch_0
    iget-object p2, p0, Lr/m;->b:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast p2, Lr/n;

    .line 31
    .line 32
    const-string v0, "connectivity"

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Landroid/net/ConnectivityManager;

    .line 39
    .line 40
    const/4 v1, 0x5

    .line 41
    const/4 v2, 0x0

    .line 42
    if-nez v0, :cond_1

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    :try_start_0
    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    .line 46
    .line 47
    .line 48
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 49
    const/4 v3, 0x1

    .line 50
    if-eqz v0, :cond_7

    .line 51
    .line 52
    invoke-virtual {v0}, Landroid/net/NetworkInfo;->isConnected()Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-nez v4, :cond_2

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    invoke-virtual {v0}, Landroid/net/NetworkInfo;->getType()I

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    const/16 v5, 0x9

    .line 64
    .line 65
    const/4 v6, 0x6

    .line 66
    const/4 v7, 0x4

    .line 67
    if-eqz v4, :cond_4

    .line 68
    .line 69
    if-eq v4, v3, :cond_5

    .line 70
    .line 71
    if-eq v4, v7, :cond_4

    .line 72
    .line 73
    if-eq v4, v1, :cond_4

    .line 74
    .line 75
    if-eq v4, v6, :cond_6

    .line 76
    .line 77
    if-eq v4, v5, :cond_3

    .line 78
    .line 79
    const/16 v2, 0x8

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_3
    const/4 v2, 0x7

    .line 83
    goto :goto_1

    .line 84
    :cond_4
    invoke-virtual {v0}, Landroid/net/NetworkInfo;->getSubtype()I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    packed-switch v0, :pswitch_data_1

    .line 89
    .line 90
    .line 91
    :pswitch_1
    move v2, v6

    .line 92
    goto :goto_1

    .line 93
    :pswitch_2
    sget v0, Lr/w;->a:I

    .line 94
    .line 95
    const/16 v3, 0x1d

    .line 96
    .line 97
    if-lt v0, v3, :cond_8

    .line 98
    .line 99
    move v2, v5

    .line 100
    goto :goto_1

    .line 101
    :cond_5
    :pswitch_3
    const/4 v2, 0x2

    .line 102
    goto :goto_1

    .line 103
    :cond_6
    :pswitch_4
    move v2, v1

    .line 104
    goto :goto_1

    .line 105
    :pswitch_5
    move v2, v7

    .line 106
    goto :goto_1

    .line 107
    :pswitch_6
    const/4 v2, 0x3

    .line 108
    goto :goto_1

    .line 109
    :cond_7
    :goto_0
    move v2, v3

    .line 110
    :catch_0
    :cond_8
    :goto_1
    sget v0, Lr/w;->a:I

    .line 111
    .line 112
    const/16 v3, 0x1f

    .line 113
    .line 114
    if-lt v0, v3, :cond_9

    .line 115
    .line 116
    if-ne v2, v1, :cond_9

    .line 117
    .line 118
    :try_start_1
    const-string v0, "phone"

    .line 119
    .line 120
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    check-cast v0, Landroid/telephony/TelephonyManager;

    .line 125
    .line 126
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 127
    .line 128
    .line 129
    new-instance v2, Lr/l;

    .line 130
    .line 131
    invoke-direct {v2, p2}, Lr/l;-><init>(Lr/n;)V

    .line 132
    .line 133
    .line 134
    invoke-static {p1}, LK0/o;->m(Landroid/content/Context;)Ljava/util/concurrent/Executor;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    invoke-static {v0, p1, v2}, LE/s;->q(Landroid/telephony/TelephonyManager;Ljava/util/concurrent/Executor;Lr/l;)V

    .line 139
    .line 140
    .line 141
    invoke-static {v0, v2}, LE/s;->r(Landroid/telephony/TelephonyManager;Lr/l;)V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    .line 142
    .line 143
    .line 144
    goto :goto_2

    .line 145
    :catch_1
    invoke-static {v1, p2}, Lr/n;->a(ILr/n;)V

    .line 146
    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_9
    invoke-static {v2, p2}, Lr/n;->a(ILr/n;)V

    .line 150
    .line 151
    .line 152
    :goto_2
    return-void

    .line 153
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch

    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_6
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_5
        :pswitch_5
        :pswitch_1
        :pswitch_5
        :pswitch_3
        :pswitch_1
        :pswitch_2
    .end packed-switch
.end method

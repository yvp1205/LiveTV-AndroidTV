.class public final synthetic LB/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LB/r;->j:I

    iput-object p1, p0, LB/r;->k:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lv/J;Lv/e0;)V
    .locals 0

    .line 2
    const/16 p1, 0x8

    iput p1, p0, LB/r;->j:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LB/r;->k:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget v0, p0, LB/r;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LB/r;->k:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lx/v;

    .line 9
    .line 10
    iget-wide v1, v0, Lx/v;->h0:J

    .line 11
    .line 12
    const-wide/32 v3, 0x493e0

    .line 13
    .line 14
    .line 15
    cmp-long v1, v1, v3

    .line 16
    .line 17
    if-ltz v1, :cond_0

    .line 18
    .line 19
    iget-object v1, v0, Lx/v;->r:Lx/x;

    .line 20
    .line 21
    iget-object v1, v1, Lx/x;->j:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v1, Lx/y;

    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    iput-boolean v2, v1, Lx/y;->X0:Z

    .line 27
    .line 28
    const-wide/16 v1, 0x0

    .line 29
    .line 30
    iput-wide v1, v0, Lx/v;->h0:J

    .line 31
    .line 32
    :cond_0
    return-void

    .line 33
    :pswitch_0
    iget-object v0, p0, LB/r;->k:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v0, Lw/c;

    .line 36
    .line 37
    invoke-virtual {v0}, Lw/c;->E()Lw/a;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    new-instance v2, Lw/b;

    .line 42
    .line 43
    const/4 v3, 0x6

    .line 44
    invoke-direct {v2, v3}, Lw/b;-><init>(I)V

    .line 45
    .line 46
    .line 47
    const/16 v3, 0x404

    .line 48
    .line 49
    invoke-virtual {v0, v1, v3, v2}, Lw/c;->J(Lw/a;ILr/g;)V

    .line 50
    .line 51
    .line 52
    iget-object v0, v0, Lw/c;->f:Lr/j;

    .line 53
    .line 54
    invoke-virtual {v0}, Lr/j;->d()V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :pswitch_1
    iget-object v0, p0, LB/r;->k:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v0, Lv/e0;

    .line 61
    .line 62
    :try_start_0
    monitor-enter v0

    .line 63
    monitor-exit v0
    :try_end_0
    .catch Lv/m; {:try_start_0 .. :try_end_0} :catch_0

    .line 64
    const/4 v1, 0x1

    .line 65
    :try_start_1
    iget-object v2, v0, Lv/e0;->a:Lv/d0;

    .line 66
    .line 67
    iget v3, v0, Lv/e0;->d:I

    .line 68
    .line 69
    iget-object v4, v0, Lv/e0;->e:Ljava/lang/Object;

    .line 70
    .line 71
    invoke-interface {v2, v3, v4}, Lv/d0;->b(ILjava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 72
    .line 73
    .line 74
    :try_start_2
    invoke-virtual {v0, v1}, Lv/e0;->b(Z)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :catchall_0
    move-exception v2

    .line 79
    invoke-virtual {v0, v1}, Lv/e0;->b(Z)V

    .line 80
    .line 81
    .line 82
    throw v2
    :try_end_2
    .catch Lv/m; {:try_start_2 .. :try_end_2} :catch_0

    .line 83
    :catch_0
    move-exception v0

    .line 84
    const-string v1, "ExoPlayerImplInternal"

    .line 85
    .line 86
    const-string v2, "Unexpected error delivering message on external thread."

    .line 87
    .line 88
    invoke-static {v1, v2, v0}, Lr/k;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 89
    .line 90
    .line 91
    new-instance v1, Ljava/lang/RuntimeException;

    .line 92
    .line 93
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 94
    .line 95
    .line 96
    throw v1

    .line 97
    :pswitch_2
    iget-object v0, p0, LB/r;->k:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v0, Lio/flutter/plugin/platform/r;

    .line 100
    .line 101
    const/4 v1, 0x0

    .line 102
    invoke-virtual {v0, v1}, Lio/flutter/plugin/platform/r;->d(Z)V

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :pswitch_3
    iget-object v0, p0, LB/r;->k:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v0, Lf1/a;

    .line 109
    .line 110
    iget-object v0, v0, Lf1/a;->b:Lf1/c;

    .line 111
    .line 112
    iget-object v0, v0, Lf1/c;->f:Lio/flutter/embedding/engine/FlutterJNI;

    .line 113
    .line 114
    invoke-virtual {v0}, Lio/flutter/embedding/engine/FlutterJNI;->prefetchDefaultFontManager()V

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :pswitch_4
    iget-object v0, p0, LB/r;->k:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v0, Landroidx/lifecycle/m;

    .line 121
    .line 122
    iget-object v1, v0, Landroidx/lifecycle/m;->f:Landroidx/lifecycle/j;

    .line 123
    .line 124
    iget v2, v0, Landroidx/lifecycle/m;->b:I

    .line 125
    .line 126
    const/4 v3, 0x1

    .line 127
    if-nez v2, :cond_1

    .line 128
    .line 129
    iput-boolean v3, v0, Landroidx/lifecycle/m;->c:Z

    .line 130
    .line 131
    sget-object v2, Landroidx/lifecycle/d;->ON_PAUSE:Landroidx/lifecycle/d;

    .line 132
    .line 133
    invoke-virtual {v1, v2}, Landroidx/lifecycle/j;->a(Landroidx/lifecycle/d;)V

    .line 134
    .line 135
    .line 136
    :cond_1
    iget v2, v0, Landroidx/lifecycle/m;->a:I

    .line 137
    .line 138
    if-nez v2, :cond_2

    .line 139
    .line 140
    iget-boolean v2, v0, Landroidx/lifecycle/m;->c:Z

    .line 141
    .line 142
    if-eqz v2, :cond_2

    .line 143
    .line 144
    sget-object v2, Landroidx/lifecycle/d;->ON_STOP:Landroidx/lifecycle/d;

    .line 145
    .line 146
    invoke-virtual {v1, v2}, Landroidx/lifecycle/j;->a(Landroidx/lifecycle/d;)V

    .line 147
    .line 148
    .line 149
    iput-boolean v3, v0, Landroidx/lifecycle/m;->d:Z

    .line 150
    .line 151
    :cond_2
    return-void

    .line 152
    :pswitch_5
    iget-object v0, p0, LB/r;->k:Ljava/lang/Object;

    .line 153
    .line 154
    check-cast v0, LR/p;

    .line 155
    .line 156
    iget v1, v0, LR/p;->m:I

    .line 157
    .line 158
    add-int/lit8 v1, v1, -0x1

    .line 159
    .line 160
    iput v1, v0, LR/p;->m:I

    .line 161
    .line 162
    return-void

    .line 163
    :pswitch_6
    iget-object v0, p0, LB/r;->k:Ljava/lang/Object;

    .line 164
    .line 165
    check-cast v0, LJ/d;

    .line 166
    .line 167
    invoke-virtual {v0}, LJ/d;->x()V

    .line 168
    .line 169
    .line 170
    return-void

    .line 171
    :pswitch_7
    iget-object v0, p0, LB/r;->k:Ljava/lang/Object;

    .line 172
    .line 173
    check-cast v0, Landroid/os/HandlerThread;

    .line 174
    .line 175
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    .line 176
    .line 177
    .line 178
    return-void

    .line 179
    :pswitch_8
    iget-object v0, p0, LB/r;->k:Ljava/lang/Object;

    .line 180
    .line 181
    check-cast v0, LE/h;

    .line 182
    .line 183
    iget-object v1, v0, LE/h;->a:Ljava/lang/Object;

    .line 184
    .line 185
    monitor-enter v1

    .line 186
    :try_start_3
    iget-boolean v2, v0, LE/h;->m:Z

    .line 187
    .line 188
    if-eqz v2, :cond_3

    .line 189
    .line 190
    monitor-exit v1

    .line 191
    goto :goto_0

    .line 192
    :catchall_1
    move-exception v0

    .line 193
    goto :goto_1

    .line 194
    :cond_3
    iget-wide v2, v0, LE/h;->l:J

    .line 195
    .line 196
    const-wide/16 v4, 0x1

    .line 197
    .line 198
    sub-long/2addr v2, v4

    .line 199
    iput-wide v2, v0, LE/h;->l:J

    .line 200
    .line 201
    const-wide/16 v4, 0x0

    .line 202
    .line 203
    cmp-long v2, v2, v4

    .line 204
    .line 205
    if-lez v2, :cond_4

    .line 206
    .line 207
    monitor-exit v1

    .line 208
    goto :goto_0

    .line 209
    :cond_4
    if-gez v2, :cond_5

    .line 210
    .line 211
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 212
    .line 213
    invoke-direct {v2}, Ljava/lang/IllegalStateException;-><init>()V

    .line 214
    .line 215
    .line 216
    iget-object v3, v0, LE/h;->a:Ljava/lang/Object;

    .line 217
    .line 218
    monitor-enter v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 219
    :try_start_4
    iput-object v2, v0, LE/h;->n:Ljava/lang/IllegalStateException;

    .line 220
    .line 221
    monitor-exit v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 222
    :try_start_5
    monitor-exit v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 223
    goto :goto_0

    .line 224
    :catchall_2
    move-exception v0

    .line 225
    :try_start_6
    monitor-exit v3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 226
    :try_start_7
    throw v0

    .line 227
    :cond_5
    invoke-virtual {v0}, LE/h;->a()V

    .line 228
    .line 229
    .line 230
    monitor-exit v1

    .line 231
    :goto_0
    return-void

    .line 232
    :goto_1
    monitor-exit v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 233
    throw v0

    .line 234
    :pswitch_9
    iget-object v0, p0, LB/r;->k:Ljava/lang/Object;

    .line 235
    .line 236
    check-cast v0, LA/c;

    .line 237
    .line 238
    invoke-virtual {v0}, LA/c;->H()V

    .line 239
    .line 240
    .line 241
    return-void

    .line 242
    nop

    .line 243
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.class public final Ly/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP/j;
.implements LP/q;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ly/g;


# direct methods
.method public synthetic constructor <init>(Ly/g;I)V
    .locals 0

    .line 1
    iput p2, p0, Ly/d;->j:I

    iput-object p1, p0, Ly/d;->k:Ly/g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->k:Ly/g;

    .line 2
    .line 3
    iget-object v1, v0, Ly/g;->J:LP/p;

    .line 4
    .line 5
    invoke-virtual {v1}, LP/p;->a()V

    .line 6
    .line 7
    .line 8
    iget-object v0, v0, Ly/g;->L:LB/y;

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    throw v0
.end method

.method public b()V
    .locals 4

    .line 1
    iget-object v0, p0, Ly/d;->k:Ly/g;

    .line 2
    .line 3
    sget-object v1, LQ/b;->b:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    sget-boolean v2, LQ/b;->c:Z

    .line 7
    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    sget-wide v2, LQ/b;->d:J

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    :goto_0
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    iput-wide v2, v0, Ly/g;->U:J

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    invoke-virtual {v0, v1}, Ly/g;->A(Z)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :goto_1
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    throw v0
.end method

.method public c(LP/l;JJLjava/io/IOException;I)LA0/g;
    .locals 4

    .line 1
    iget p2, p0, Ly/d;->j:I

    .line 2
    .line 3
    const/4 p3, 0x1

    .line 4
    iget-object v0, p0, Ly/d;->k:Ly/g;

    .line 5
    .line 6
    packed-switch p2, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast p1, LP/s;

    .line 10
    .line 11
    iget-object p2, v0, Ly/g;->z:LA/f;

    .line 12
    .line 13
    new-instance p7, LL/u;

    .line 14
    .line 15
    iget-wide v1, p1, LP/s;->j:J

    .line 16
    .line 17
    iget-object v1, p1, LP/s;->m:Lt/y;

    .line 18
    .line 19
    iget-object v1, v1, Lt/y;->l:Landroid/net/Uri;

    .line 20
    .line 21
    invoke-direct {p7, p4, p5}, LL/u;-><init>(J)V

    .line 22
    .line 23
    .line 24
    iget p1, p1, LP/s;->l:I

    .line 25
    .line 26
    invoke-virtual {p2, p7, p1, p6, p3}, LA/f;->g(LL/u;ILjava/io/IOException;Z)V

    .line 27
    .line 28
    .line 29
    iget-object p1, v0, Ly/g;->v:LB/k;

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, p6}, Ly/g;->z(Ljava/io/IOException;)V

    .line 35
    .line 36
    .line 37
    sget-object p1, LP/p;->n:LA0/g;

    .line 38
    .line 39
    return-object p1

    .line 40
    :pswitch_0
    check-cast p1, LP/s;

    .line 41
    .line 42
    new-instance p2, LL/u;

    .line 43
    .line 44
    iget-wide v1, p1, LP/s;->j:J

    .line 45
    .line 46
    iget-object v1, p1, LP/s;->m:Lt/y;

    .line 47
    .line 48
    iget-object v1, v1, Lt/y;->l:Landroid/net/Uri;

    .line 49
    .line 50
    invoke-direct {p2, p4, p5}, LL/u;-><init>(J)V

    .line 51
    .line 52
    .line 53
    iget p1, p1, LP/s;->l:I

    .line 54
    .line 55
    iget-object p4, v0, Ly/g;->v:LB/k;

    .line 56
    .line 57
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    .line 59
    .line 60
    instance-of p4, p6, Lo/D;

    .line 61
    .line 62
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    if-nez p4, :cond_2

    .line 68
    .line 69
    instance-of p4, p6, Ljava/io/FileNotFoundException;

    .line 70
    .line 71
    if-nez p4, :cond_2

    .line 72
    .line 73
    instance-of p4, p6, Lt/r;

    .line 74
    .line 75
    if-nez p4, :cond_2

    .line 76
    .line 77
    instance-of p4, p6, LP/o;

    .line 78
    .line 79
    if-nez p4, :cond_2

    .line 80
    .line 81
    sget p4, Lt/i;->k:I

    .line 82
    .line 83
    move-object p4, p6

    .line 84
    :goto_0
    if-eqz p4, :cond_1

    .line 85
    .line 86
    instance-of p5, p4, Lt/i;

    .line 87
    .line 88
    if-eqz p5, :cond_0

    .line 89
    .line 90
    move-object p5, p4

    .line 91
    check-cast p5, Lt/i;

    .line 92
    .line 93
    iget p5, p5, Lt/i;->j:I

    .line 94
    .line 95
    const/16 v3, 0x7d8

    .line 96
    .line 97
    if-ne p5, v3, :cond_0

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_0
    invoke-virtual {p4}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 101
    .line 102
    .line 103
    move-result-object p4

    .line 104
    goto :goto_0

    .line 105
    :cond_1
    sub-int/2addr p7, p3

    .line 106
    mul-int/lit16 p7, p7, 0x3e8

    .line 107
    .line 108
    const/16 p4, 0x1388

    .line 109
    .line 110
    invoke-static {p7, p4}, Ljava/lang/Math;->min(II)I

    .line 111
    .line 112
    .line 113
    move-result p4

    .line 114
    int-to-long p4, p4

    .line 115
    goto :goto_2

    .line 116
    :cond_2
    :goto_1
    move-wide p4, v1

    .line 117
    :goto_2
    cmp-long p7, p4, v1

    .line 118
    .line 119
    if-nez p7, :cond_3

    .line 120
    .line 121
    sget-object p4, LP/p;->o:LA0/g;

    .line 122
    .line 123
    goto :goto_3

    .line 124
    :cond_3
    new-instance p7, LA0/g;

    .line 125
    .line 126
    const/4 v1, 0x0

    .line 127
    invoke-direct {p7, v1, p4, p5, v1}, LA0/g;-><init>(IJZ)V

    .line 128
    .line 129
    .line 130
    move-object p4, p7

    .line 131
    :goto_3
    invoke-virtual {p4}, LA0/g;->a()Z

    .line 132
    .line 133
    .line 134
    move-result p5

    .line 135
    xor-int/2addr p3, p5

    .line 136
    iget-object p5, v0, Ly/g;->z:LA/f;

    .line 137
    .line 138
    invoke-virtual {p5, p2, p1, p6, p3}, LA/f;->g(LL/u;ILjava/io/IOException;Z)V

    .line 139
    .line 140
    .line 141
    return-object p4

    .line 142
    nop

    .line 143
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method

.method public l(LP/l;JJ)V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-wide/from16 v2, p2

    .line 4
    .line 5
    move-wide/from16 v4, p4

    .line 6
    .line 7
    iget v0, v1, Ly/d;->j:I

    .line 8
    .line 9
    const/4 v6, 0x1

    .line 10
    packed-switch v0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    move-object/from16 v0, p1

    .line 14
    .line 15
    check-cast v0, LP/s;

    .line 16
    .line 17
    iget-object v7, v1, Ly/d;->k:Ly/g;

    .line 18
    .line 19
    new-instance v8, LL/u;

    .line 20
    .line 21
    iget-wide v9, v0, LP/s;->j:J

    .line 22
    .line 23
    iget-object v9, v0, LP/s;->m:Lt/y;

    .line 24
    .line 25
    iget-object v9, v9, Lt/y;->l:Landroid/net/Uri;

    .line 26
    .line 27
    invoke-direct {v8, v4, v5}, LL/u;-><init>(J)V

    .line 28
    .line 29
    .line 30
    iget-object v4, v7, Ly/g;->v:LB/k;

    .line 31
    .line 32
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    iget-object v4, v7, Ly/g;->z:LA/f;

    .line 36
    .line 37
    iget v5, v0, LP/s;->l:I

    .line 38
    .line 39
    invoke-virtual {v4, v8, v5}, LA/f;->d(LL/u;I)V

    .line 40
    .line 41
    .line 42
    iget-object v0, v0, LP/s;->o:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v0, Ljava/lang/Long;

    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 47
    .line 48
    .line 49
    move-result-wide v4

    .line 50
    sub-long/2addr v4, v2

    .line 51
    iput-wide v4, v7, Ly/g;->U:J

    .line 52
    .line 53
    invoke-virtual {v7, v6}, Ly/g;->A(Z)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :pswitch_0
    move-object/from16 v0, p1

    .line 58
    .line 59
    check-cast v0, LP/s;

    .line 60
    .line 61
    iget-object v7, v1, Ly/d;->k:Ly/g;

    .line 62
    .line 63
    new-instance v8, LL/u;

    .line 64
    .line 65
    iget-wide v9, v0, LP/s;->j:J

    .line 66
    .line 67
    iget-object v9, v0, LP/s;->m:Lt/y;

    .line 68
    .line 69
    iget-object v9, v9, Lt/y;->l:Landroid/net/Uri;

    .line 70
    .line 71
    invoke-direct {v8, v4, v5}, LL/u;-><init>(J)V

    .line 72
    .line 73
    .line 74
    iget-object v9, v7, Ly/g;->v:LB/k;

    .line 75
    .line 76
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    .line 78
    .line 79
    iget-object v9, v7, Ly/g;->z:LA/f;

    .line 80
    .line 81
    iget v10, v0, LP/s;->l:I

    .line 82
    .line 83
    invoke-virtual {v9, v8, v10}, LA/f;->d(LL/u;I)V

    .line 84
    .line 85
    .line 86
    iget-object v8, v0, LP/s;->o:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v8, Lz/c;

    .line 89
    .line 90
    iget-object v9, v7, Ly/g;->Q:Lz/c;

    .line 91
    .line 92
    const/4 v10, 0x0

    .line 93
    if-nez v9, :cond_0

    .line 94
    .line 95
    move v9, v10

    .line 96
    goto :goto_0

    .line 97
    :cond_0
    iget-object v9, v9, Lz/c;->m:Ljava/util/List;

    .line 98
    .line 99
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 100
    .line 101
    .line 102
    move-result v9

    .line 103
    :goto_0
    invoke-virtual {v8, v10}, Lz/c;->b(I)Lz/h;

    .line 104
    .line 105
    .line 106
    move-result-object v11

    .line 107
    iget-wide v11, v11, Lz/h;->b:J

    .line 108
    .line 109
    move v13, v10

    .line 110
    :goto_1
    if-ge v13, v9, :cond_1

    .line 111
    .line 112
    iget-object v14, v7, Ly/g;->Q:Lz/c;

    .line 113
    .line 114
    invoke-virtual {v14, v13}, Lz/c;->b(I)Lz/h;

    .line 115
    .line 116
    .line 117
    move-result-object v14

    .line 118
    iget-wide v14, v14, Lz/h;->b:J

    .line 119
    .line 120
    cmp-long v14, v14, v11

    .line 121
    .line 122
    if-gez v14, :cond_1

    .line 123
    .line 124
    add-int/lit8 v13, v13, 0x1

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_1
    iget-boolean v11, v8, Lz/c;->d:Z

    .line 128
    .line 129
    const-wide v14, -0x7fffffffffffffffL    # -4.9E-324

    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    if-eqz v11, :cond_5

    .line 135
    .line 136
    sub-int/2addr v9, v13

    .line 137
    iget-object v11, v8, Lz/c;->m:Ljava/util/List;

    .line 138
    .line 139
    invoke-interface {v11}, Ljava/util/List;->size()I

    .line 140
    .line 141
    .line 142
    move-result v11

    .line 143
    if-le v9, v11, :cond_2

    .line 144
    .line 145
    const-string v2, "DashMediaSource"

    .line 146
    .line 147
    const-string v3, "Loaded out of sync manifest"

    .line 148
    .line 149
    invoke-static {v2, v3}, Lr/k;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    goto :goto_2

    .line 153
    :cond_2
    iget-wide v11, v7, Ly/g;->W:J

    .line 154
    .line 155
    cmp-long v9, v11, v14

    .line 156
    .line 157
    move-wide/from16 v16, v14

    .line 158
    .line 159
    if-eqz v9, :cond_4

    .line 160
    .line 161
    iget-wide v14, v8, Lz/c;->h:J

    .line 162
    .line 163
    const-wide/16 v18, 0x3e8

    .line 164
    .line 165
    mul-long v14, v14, v18

    .line 166
    .line 167
    cmp-long v9, v14, v11

    .line 168
    .line 169
    if-gtz v9, :cond_4

    .line 170
    .line 171
    const-string v2, "DashMediaSource"

    .line 172
    .line 173
    new-instance v3, Ljava/lang/StringBuilder;

    .line 174
    .line 175
    const-string v4, "Loaded stale dynamic manifest: "

    .line 176
    .line 177
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    iget-wide v4, v8, Lz/c;->h:J

    .line 181
    .line 182
    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    const-string v4, ", "

    .line 186
    .line 187
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    iget-wide v4, v7, Ly/g;->W:J

    .line 191
    .line 192
    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v3

    .line 199
    invoke-static {v2, v3}, Lr/k;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    :goto_2
    iget v2, v7, Ly/g;->V:I

    .line 203
    .line 204
    add-int/lit8 v3, v2, 0x1

    .line 205
    .line 206
    iput v3, v7, Ly/g;->V:I

    .line 207
    .line 208
    iget-object v3, v7, Ly/g;->v:LB/k;

    .line 209
    .line 210
    iget v0, v0, LP/s;->l:I

    .line 211
    .line 212
    invoke-virtual {v3, v0}, LB/k;->H(I)I

    .line 213
    .line 214
    .line 215
    move-result v0

    .line 216
    if-ge v2, v0, :cond_3

    .line 217
    .line 218
    iget v0, v7, Ly/g;->V:I

    .line 219
    .line 220
    sub-int/2addr v0, v6

    .line 221
    mul-int/lit16 v0, v0, 0x3e8

    .line 222
    .line 223
    const/16 v2, 0x1388

    .line 224
    .line 225
    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    .line 226
    .line 227
    .line 228
    move-result v0

    .line 229
    int-to-long v2, v0

    .line 230
    iget-object v0, v7, Ly/g;->M:Landroid/os/Handler;

    .line 231
    .line 232
    iget-object v4, v7, Ly/g;->E:Ly/c;

    .line 233
    .line 234
    invoke-virtual {v0, v4, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 235
    .line 236
    .line 237
    goto/16 :goto_a

    .line 238
    .line 239
    :cond_3
    new-instance v0, LB/y;

    .line 240
    .line 241
    invoke-direct {v0}, Ljava/io/IOException;-><init>()V

    .line 242
    .line 243
    .line 244
    iput-object v0, v7, Ly/g;->L:LB/y;

    .line 245
    .line 246
    goto/16 :goto_a

    .line 247
    .line 248
    :cond_4
    iput v10, v7, Ly/g;->V:I

    .line 249
    .line 250
    goto :goto_3

    .line 251
    :cond_5
    move-wide/from16 v16, v14

    .line 252
    .line 253
    :goto_3
    iput-object v8, v7, Ly/g;->Q:Lz/c;

    .line 254
    .line 255
    iget-boolean v9, v7, Ly/g;->R:Z

    .line 256
    .line 257
    iget-boolean v8, v8, Lz/c;->d:Z

    .line 258
    .line 259
    and-int/2addr v8, v9

    .line 260
    iput-boolean v8, v7, Ly/g;->R:Z

    .line 261
    .line 262
    sub-long v4, v2, v4

    .line 263
    .line 264
    iput-wide v4, v7, Ly/g;->S:J

    .line 265
    .line 266
    iput-wide v2, v7, Ly/g;->T:J

    .line 267
    .line 268
    iget v2, v7, Ly/g;->X:I

    .line 269
    .line 270
    add-int/2addr v2, v13

    .line 271
    iput v2, v7, Ly/g;->X:I

    .line 272
    .line 273
    iget-object v2, v7, Ly/g;->C:Ljava/lang/Object;

    .line 274
    .line 275
    monitor-enter v2

    .line 276
    :try_start_0
    iget-object v3, v0, LP/s;->k:Lt/k;

    .line 277
    .line 278
    iget-object v3, v3, Lt/k;->a:Landroid/net/Uri;

    .line 279
    .line 280
    iget-object v4, v7, Ly/g;->O:Landroid/net/Uri;

    .line 281
    .line 282
    if-ne v3, v4, :cond_7

    .line 283
    .line 284
    iget-object v3, v7, Ly/g;->Q:Lz/c;

    .line 285
    .line 286
    iget-object v3, v3, Lz/c;->k:Landroid/net/Uri;

    .line 287
    .line 288
    if-eqz v3, :cond_6

    .line 289
    .line 290
    goto :goto_4

    .line 291
    :cond_6
    iget-object v0, v0, LP/s;->m:Lt/y;

    .line 292
    .line 293
    iget-object v3, v0, Lt/y;->l:Landroid/net/Uri;

    .line 294
    .line 295
    :goto_4
    iput-object v3, v7, Ly/g;->O:Landroid/net/Uri;

    .line 296
    .line 297
    goto :goto_5

    .line 298
    :catchall_0
    move-exception v0

    .line 299
    goto/16 :goto_b

    .line 300
    .line 301
    :cond_7
    :goto_5
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 302
    iget-object v0, v7, Ly/g;->Q:Lz/c;

    .line 303
    .line 304
    iget-boolean v2, v0, Lz/c;->d:Z

    .line 305
    .line 306
    if-eqz v2, :cond_11

    .line 307
    .line 308
    iget-wide v2, v7, Ly/g;->U:J

    .line 309
    .line 310
    cmp-long v2, v2, v16

    .line 311
    .line 312
    if-nez v2, :cond_11

    .line 313
    .line 314
    iget-object v0, v0, Lz/c;->i:LH/D;

    .line 315
    .line 316
    if-eqz v0, :cond_10

    .line 317
    .line 318
    iget-object v2, v0, LH/D;->b:Ljava/lang/String;

    .line 319
    .line 320
    const-string v3, "urn:mpeg:dash:utc:direct:2014"

    .line 321
    .line 322
    sget v4, Lr/w;->a:I

    .line 323
    .line 324
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 325
    .line 326
    .line 327
    move-result v3

    .line 328
    if-nez v3, :cond_f

    .line 329
    .line 330
    const-string v3, "urn:mpeg:dash:utc:direct:2012"

    .line 331
    .line 332
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    move-result v3

    .line 336
    if-eqz v3, :cond_8

    .line 337
    .line 338
    goto/16 :goto_9

    .line 339
    .line 340
    :cond_8
    const-string v3, "urn:mpeg:dash:utc:http-iso:2014"

    .line 341
    .line 342
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 343
    .line 344
    .line 345
    move-result v3

    .line 346
    const/4 v4, 0x4

    .line 347
    const/4 v5, 0x5

    .line 348
    if-nez v3, :cond_e

    .line 349
    .line 350
    const-string v3, "urn:mpeg:dash:utc:http-iso:2012"

    .line 351
    .line 352
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 353
    .line 354
    .line 355
    move-result v3

    .line 356
    if-eqz v3, :cond_9

    .line 357
    .line 358
    goto :goto_8

    .line 359
    :cond_9
    const-string v3, "urn:mpeg:dash:utc:http-xsdate:2014"

    .line 360
    .line 361
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 362
    .line 363
    .line 364
    move-result v3

    .line 365
    if-nez v3, :cond_d

    .line 366
    .line 367
    const-string v3, "urn:mpeg:dash:utc:http-xsdate:2012"

    .line 368
    .line 369
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 370
    .line 371
    .line 372
    move-result v3

    .line 373
    if-eqz v3, :cond_a

    .line 374
    .line 375
    goto :goto_7

    .line 376
    :cond_a
    const-string v0, "urn:mpeg:dash:utc:ntp:2014"

    .line 377
    .line 378
    invoke-static {v2, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 379
    .line 380
    .line 381
    move-result v0

    .line 382
    if-nez v0, :cond_c

    .line 383
    .line 384
    const-string v0, "urn:mpeg:dash:utc:ntp:2012"

    .line 385
    .line 386
    invoke-static {v2, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 387
    .line 388
    .line 389
    move-result v0

    .line 390
    if-eqz v0, :cond_b

    .line 391
    .line 392
    goto :goto_6

    .line 393
    :cond_b
    new-instance v0, Ljava/io/IOException;

    .line 394
    .line 395
    const-string v2, "Unsupported UTC timing scheme"

    .line 396
    .line 397
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 398
    .line 399
    .line 400
    invoke-virtual {v7, v0}, Ly/g;->z(Ljava/io/IOException;)V

    .line 401
    .line 402
    .line 403
    goto/16 :goto_a

    .line 404
    .line 405
    :cond_c
    :goto_6
    invoke-virtual {v7}, Ly/g;->x()V

    .line 406
    .line 407
    .line 408
    goto/16 :goto_a

    .line 409
    .line 410
    :cond_d
    :goto_7
    new-instance v2, Lk1/c;

    .line 411
    .line 412
    const/16 v3, 0x9

    .line 413
    .line 414
    invoke-direct {v2, v3}, Lk1/c;-><init>(I)V

    .line 415
    .line 416
    .line 417
    new-instance v3, LP/s;

    .line 418
    .line 419
    iget-object v8, v7, Ly/g;->I:Lt/h;

    .line 420
    .line 421
    iget-object v0, v0, LH/D;->c:Ljava/lang/String;

    .line 422
    .line 423
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 424
    .line 425
    .line 426
    move-result-object v0

    .line 427
    invoke-direct {v3, v8, v0, v5, v2}, LP/s;-><init>(Lt/h;Landroid/net/Uri;ILP/r;)V

    .line 428
    .line 429
    .line 430
    new-instance v0, Ly/d;

    .line 431
    .line 432
    invoke-direct {v0, v7, v4}, Ly/d;-><init>(Ly/g;I)V

    .line 433
    .line 434
    .line 435
    iget-object v2, v7, Ly/g;->J:LP/p;

    .line 436
    .line 437
    invoke-virtual {v2, v3, v0, v6}, LP/p;->f(LP/l;LP/j;I)J

    .line 438
    .line 439
    .line 440
    iget-object v8, v7, Ly/g;->z:LA/f;

    .line 441
    .line 442
    new-instance v9, LL/u;

    .line 443
    .line 444
    iget-object v0, v3, LP/s;->k:Lt/k;

    .line 445
    .line 446
    invoke-direct {v9, v0}, LL/u;-><init>(Lt/k;)V

    .line 447
    .line 448
    .line 449
    iget v10, v3, LP/s;->l:I

    .line 450
    .line 451
    const-wide v15, -0x7fffffffffffffffL    # -4.9E-324

    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    const-wide v17, -0x7fffffffffffffffL    # -4.9E-324

    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    const/4 v11, -0x1

    .line 462
    const/4 v12, 0x0

    .line 463
    const/4 v13, 0x0

    .line 464
    const/4 v14, 0x0

    .line 465
    invoke-virtual/range {v8 .. v18}, LA/f;->h(LL/u;IILo/n;ILjava/lang/Object;JJ)V

    .line 466
    .line 467
    .line 468
    goto :goto_a

    .line 469
    :cond_e
    :goto_8
    new-instance v2, Ly/f;

    .line 470
    .line 471
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 472
    .line 473
    .line 474
    new-instance v3, LP/s;

    .line 475
    .line 476
    iget-object v8, v7, Ly/g;->I:Lt/h;

    .line 477
    .line 478
    iget-object v0, v0, LH/D;->c:Ljava/lang/String;

    .line 479
    .line 480
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 481
    .line 482
    .line 483
    move-result-object v0

    .line 484
    invoke-direct {v3, v8, v0, v5, v2}, LP/s;-><init>(Lt/h;Landroid/net/Uri;ILP/r;)V

    .line 485
    .line 486
    .line 487
    new-instance v0, Ly/d;

    .line 488
    .line 489
    invoke-direct {v0, v7, v4}, Ly/d;-><init>(Ly/g;I)V

    .line 490
    .line 491
    .line 492
    iget-object v2, v7, Ly/g;->J:LP/p;

    .line 493
    .line 494
    invoke-virtual {v2, v3, v0, v6}, LP/p;->f(LP/l;LP/j;I)J

    .line 495
    .line 496
    .line 497
    iget-object v8, v7, Ly/g;->z:LA/f;

    .line 498
    .line 499
    new-instance v9, LL/u;

    .line 500
    .line 501
    iget-object v0, v3, LP/s;->k:Lt/k;

    .line 502
    .line 503
    invoke-direct {v9, v0}, LL/u;-><init>(Lt/k;)V

    .line 504
    .line 505
    .line 506
    iget v10, v3, LP/s;->l:I

    .line 507
    .line 508
    const-wide v15, -0x7fffffffffffffffL    # -4.9E-324

    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    const-wide v17, -0x7fffffffffffffffL    # -4.9E-324

    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    const/4 v11, -0x1

    .line 519
    const/4 v12, 0x0

    .line 520
    const/4 v13, 0x0

    .line 521
    const/4 v14, 0x0

    .line 522
    invoke-virtual/range {v8 .. v18}, LA/f;->h(LL/u;IILo/n;ILjava/lang/Object;JJ)V

    .line 523
    .line 524
    .line 525
    goto :goto_a

    .line 526
    :cond_f
    :goto_9
    :try_start_1
    iget-object v0, v0, LH/D;->c:Ljava/lang/String;

    .line 527
    .line 528
    invoke-static {v0}, Lr/w;->M(Ljava/lang/String;)J

    .line 529
    .line 530
    .line 531
    move-result-wide v2

    .line 532
    iget-wide v4, v7, Ly/g;->T:J

    .line 533
    .line 534
    sub-long/2addr v2, v4

    .line 535
    iput-wide v2, v7, Ly/g;->U:J

    .line 536
    .line 537
    invoke-virtual {v7, v6}, Ly/g;->A(Z)V
    :try_end_1
    .catch Lo/D; {:try_start_1 .. :try_end_1} :catch_0

    .line 538
    .line 539
    .line 540
    goto :goto_a

    .line 541
    :catch_0
    move-exception v0

    .line 542
    invoke-virtual {v7, v0}, Ly/g;->z(Ljava/io/IOException;)V

    .line 543
    .line 544
    .line 545
    goto :goto_a

    .line 546
    :cond_10
    invoke-virtual {v7}, Ly/g;->x()V

    .line 547
    .line 548
    .line 549
    goto :goto_a

    .line 550
    :cond_11
    invoke-virtual {v7, v6}, Ly/g;->A(Z)V

    .line 551
    .line 552
    .line 553
    :goto_a
    return-void

    .line 554
    :goto_b
    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 555
    throw v0

    .line 556
    nop

    .line 557
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method

.method public m(LP/l;JJZ)V
    .locals 0

    .line 1
    iget p2, p0, Ly/d;->j:I

    .line 2
    .line 3
    packed-switch p2, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LP/s;

    .line 7
    .line 8
    iget-object p2, p0, Ly/d;->k:Ly/g;

    .line 9
    .line 10
    invoke-virtual {p2, p1, p4, p5}, Ly/g;->y(LP/s;J)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    check-cast p1, LP/s;

    .line 15
    .line 16
    iget-object p2, p0, Ly/d;->k:Ly/g;

    .line 17
    .line 18
    invoke-virtual {p2, p1, p4, p5}, Ly/g;->y(LP/s;J)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    nop

    .line 23
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method

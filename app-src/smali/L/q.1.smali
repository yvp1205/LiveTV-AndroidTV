.class public final LL/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LL/B;


# instance fields
.field public final a:LL/p;

.field public b:Ll1/n;

.field public final c:J

.field public final d:J

.field public final e:J

.field public final f:F

.field public final g:F

.field public h:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    new-instance v0, Ll1/n;

    const/4 v1, 0x4

    invoke-direct {v0, p1, v1}, Ll1/n;-><init>(Landroid/content/Context;I)V

    .line 2
    new-instance p1, LT/m;

    invoke-direct {p1}, LT/m;-><init>()V

    invoke-direct {p0, v0, p1}, LL/q;-><init>(Ll1/n;LT/m;)V

    return-void
.end method

.method public constructor <init>(Ll1/n;LT/m;)V
    .locals 2

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, LL/q;->b:Ll1/n;

    .line 5
    new-instance v0, Lk1/c;

    const/4 v1, 0x5

    .line 6
    invoke-direct {v0, v1}, Lk1/c;-><init>(I)V

    .line 7
    new-instance v1, LL/p;

    invoke-direct {v1, p2, v0}, LL/p;-><init>(LT/m;Lk1/c;)V

    iput-object v1, p0, LL/q;->a:LL/p;

    .line 8
    iget-object p2, v1, LL/p;->d:Ll1/n;

    if-eq p1, p2, :cond_0

    .line 9
    iput-object p1, v1, LL/p;->d:Ll1/n;

    .line 10
    iget-object p1, v1, LL/p;->b:Ljava/util/HashMap;

    invoke-virtual {p1}, Ljava/util/HashMap;->clear()V

    .line 11
    iget-object p1, v1, LL/p;->c:Ljava/util/HashMap;

    invoke-virtual {p1}, Ljava/util/HashMap;->clear()V

    :cond_0
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    iput-wide p1, p0, LL/q;->c:J

    .line 13
    iput-wide p1, p0, LL/q;->d:J

    .line 14
    iput-wide p1, p0, LL/q;->e:J

    const p1, -0x800001

    .line 15
    iput p1, p0, LL/q;->f:F

    .line 16
    iput p1, p0, LL/q;->g:F

    const/4 p1, 0x1

    .line 17
    iput-boolean p1, p0, LL/q;->h:Z

    return-void
.end method

.method public static d(Ljava/lang/Class;Lt/g;)LL/B;
    .locals 1

    .line 1
    :try_start_0
    const-class v0, Lt/g;

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, LL/B;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    return-object p0

    .line 22
    :catch_0
    move-exception p0

    .line 23
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    throw p1
.end method


# virtual methods
.method public final a(Lk1/c;)V
    .locals 2

    .line 1
    iget-object v0, p0, LL/q;->a:LL/p;

    .line 2
    .line 3
    iput-object p1, v0, LL/p;->f:Lk1/c;

    .line 4
    .line 5
    iget-object v1, v0, LL/p;->a:LT/m;

    .line 6
    .line 7
    monitor-enter v1

    .line 8
    :try_start_0
    iput-object p1, v1, LT/m;->l:Lk1/c;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    monitor-exit v1

    .line 11
    iget-object v0, v0, LL/p;->c:Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, LL/B;

    .line 32
    .line 33
    invoke-interface {v1, p1}, LL/B;->a(Lk1/c;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    return-void

    .line 38
    :catchall_0
    move-exception p1

    .line 39
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 40
    throw p1
.end method

.method public final b(Z)V
    .locals 2

    .line 1
    iput-boolean p1, p0, LL/q;->h:Z

    .line 2
    .line 3
    iget-object v0, p0, LL/q;->a:LL/p;

    .line 4
    .line 5
    iput-boolean p1, v0, LL/p;->e:Z

    .line 6
    .line 7
    iget-object v1, v0, LL/p;->a:LT/m;

    .line 8
    .line 9
    monitor-enter v1

    .line 10
    :try_start_0
    iput-boolean p1, v1, LT/m;->k:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    monitor-exit v1

    .line 13
    iget-object v0, v0, LL/p;->c:Ljava/util/HashMap;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, LL/B;

    .line 34
    .line 35
    invoke-interface {v1, p1}, LL/B;->b(Z)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    return-void

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    throw p1
.end method

.method public final c(Lo/w;)LL/a;
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget-object v2, v0, Lo/w;->b:Lo/t;

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object v2, v0, Lo/w;->b:Lo/t;

    .line 11
    .line 12
    iget-object v2, v2, Lo/t;->a:Landroid/net/Uri;

    .line 13
    .line 14
    invoke-virtual {v2}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    const/4 v3, 0x0

    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    const-string v4, "ssai"

    .line 22
    .line 23
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    throw v3

    .line 31
    :cond_1
    :goto_0
    iget-object v2, v0, Lo/w;->b:Lo/t;

    .line 32
    .line 33
    iget-object v2, v2, Lo/t;->b:Ljava/lang/String;

    .line 34
    .line 35
    const-string v4, "application/x-image-uri"

    .line 36
    .line 37
    invoke-static {v2, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-nez v2, :cond_12

    .line 42
    .line 43
    iget-object v2, v0, Lo/w;->b:Lo/t;

    .line 44
    .line 45
    iget-object v4, v2, Lo/t;->a:Landroid/net/Uri;

    .line 46
    .line 47
    iget-object v2, v2, Lo/t;->b:Ljava/lang/String;

    .line 48
    .line 49
    invoke-static {v4, v2}, Lr/w;->D(Landroid/net/Uri;Ljava/lang/String;)I

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    iget-object v4, v0, Lo/w;->b:Lo/t;

    .line 54
    .line 55
    iget-wide v4, v4, Lo/t;->e:J

    .line 56
    .line 57
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    cmp-long v4, v4, v6

    .line 63
    .line 64
    const/4 v5, 0x1

    .line 65
    if-eqz v4, :cond_2

    .line 66
    .line 67
    iget-object v4, v1, LL/q;->a:LL/p;

    .line 68
    .line 69
    iget-object v4, v4, LL/p;->a:LT/m;

    .line 70
    .line 71
    monitor-enter v4

    .line 72
    :try_start_0
    iput v5, v4, LT/m;->m:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    .line 74
    monitor-exit v4

    .line 75
    goto :goto_1

    .line 76
    :catchall_0
    move-exception v0

    .line 77
    :try_start_1
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 78
    throw v0

    .line 79
    :cond_2
    :goto_1
    :try_start_2
    iget-object v4, v1, LL/q;->a:LL/p;

    .line 80
    .line 81
    iget-object v8, v4, LL/p;->c:Ljava/util/HashMap;

    .line 82
    .line 83
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 84
    .line 85
    .line 86
    move-result-object v9

    .line 87
    invoke-virtual {v8, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v9

    .line 91
    check-cast v9, LL/B;

    .line 92
    .line 93
    if-eqz v9, :cond_3

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_3
    invoke-virtual {v4, v2}, LL/p;->a(I)LR0/h;

    .line 97
    .line 98
    .line 99
    move-result-object v9

    .line 100
    invoke-interface {v9}, LR0/h;->get()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v9

    .line 104
    check-cast v9, LL/B;

    .line 105
    .line 106
    iget-object v10, v4, LL/p;->f:Lk1/c;

    .line 107
    .line 108
    invoke-interface {v9, v10}, LL/B;->a(Lk1/c;)V

    .line 109
    .line 110
    .line 111
    iget-boolean v4, v4, LL/p;->e:Z

    .line 112
    .line 113
    invoke-interface {v9, v4}, LL/B;->b(Z)V

    .line 114
    .line 115
    .line 116
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    invoke-virtual {v8, v2, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_2 .. :try_end_2} :catch_0

    .line 121
    .line 122
    .line 123
    :goto_2
    iget-object v2, v0, Lo/w;->c:Lo/s;

    .line 124
    .line 125
    invoke-virtual {v2}, Lo/s;->a()Lo/r;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    iget-object v4, v0, Lo/w;->c:Lo/s;

    .line 130
    .line 131
    iget-wide v10, v4, Lo/s;->a:J

    .line 132
    .line 133
    cmp-long v8, v10, v6

    .line 134
    .line 135
    if-nez v8, :cond_4

    .line 136
    .line 137
    iget-wide v10, v1, LL/q;->c:J

    .line 138
    .line 139
    iput-wide v10, v2, Lo/r;->a:J

    .line 140
    .line 141
    :cond_4
    iget v8, v4, Lo/s;->d:F

    .line 142
    .line 143
    const v10, -0x800001

    .line 144
    .line 145
    .line 146
    cmpl-float v8, v8, v10

    .line 147
    .line 148
    if-nez v8, :cond_5

    .line 149
    .line 150
    iget v8, v1, LL/q;->f:F

    .line 151
    .line 152
    iput v8, v2, Lo/r;->d:F

    .line 153
    .line 154
    :cond_5
    iget v8, v4, Lo/s;->e:F

    .line 155
    .line 156
    cmpl-float v8, v8, v10

    .line 157
    .line 158
    if-nez v8, :cond_6

    .line 159
    .line 160
    iget v8, v1, LL/q;->g:F

    .line 161
    .line 162
    iput v8, v2, Lo/r;->e:F

    .line 163
    .line 164
    :cond_6
    iget-wide v10, v4, Lo/s;->b:J

    .line 165
    .line 166
    cmp-long v8, v10, v6

    .line 167
    .line 168
    if-nez v8, :cond_7

    .line 169
    .line 170
    iget-wide v10, v1, LL/q;->d:J

    .line 171
    .line 172
    iput-wide v10, v2, Lo/r;->b:J

    .line 173
    .line 174
    :cond_7
    iget-wide v10, v4, Lo/s;->c:J

    .line 175
    .line 176
    cmp-long v4, v10, v6

    .line 177
    .line 178
    if-nez v4, :cond_8

    .line 179
    .line 180
    iget-wide v10, v1, LL/q;->e:J

    .line 181
    .line 182
    iput-wide v10, v2, Lo/r;->c:J

    .line 183
    .line 184
    :cond_8
    new-instance v4, Lo/s;

    .line 185
    .line 186
    invoke-direct {v4, v2}, Lo/s;-><init>(Lo/r;)V

    .line 187
    .line 188
    .line 189
    iget-object v2, v0, Lo/w;->c:Lo/s;

    .line 190
    .line 191
    invoke-virtual {v4, v2}, Lo/s;->equals(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    move-result v2

    .line 195
    if-nez v2, :cond_d

    .line 196
    .line 197
    new-instance v2, Lk1/c;

    .line 198
    .line 199
    invoke-direct {v2}, Lk1/c;-><init>()V

    .line 200
    .line 201
    .line 202
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 203
    .line 204
    sget-object v8, LS0/Z;->n:LS0/Z;

    .line 205
    .line 206
    sget-object v10, Lo/u;->a:Lo/u;

    .line 207
    .line 208
    iget-object v10, v0, Lo/w;->e:Lo/q;

    .line 209
    .line 210
    new-instance v11, LT/s;

    .line 211
    .line 212
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 213
    .line 214
    .line 215
    iget-wide v12, v10, Lo/p;->a:J

    .line 216
    .line 217
    iput-wide v12, v11, LT/s;->a:J

    .line 218
    .line 219
    iget-object v10, v0, Lo/w;->a:Ljava/lang/String;

    .line 220
    .line 221
    iget-object v12, v0, Lo/w;->d:Lo/z;

    .line 222
    .line 223
    iget-object v13, v0, Lo/w;->c:Lo/s;

    .line 224
    .line 225
    invoke-virtual {v13}, Lo/s;->a()Lo/r;

    .line 226
    .line 227
    .line 228
    iget-object v13, v0, Lo/w;->f:Lo/u;

    .line 229
    .line 230
    iget-object v0, v0, Lo/w;->b:Lo/t;

    .line 231
    .line 232
    if-eqz v0, :cond_9

    .line 233
    .line 234
    iget-object v2, v0, Lo/t;->b:Ljava/lang/String;

    .line 235
    .line 236
    iget-object v6, v0, Lo/t;->a:Landroid/net/Uri;

    .line 237
    .line 238
    iget-object v7, v0, Lo/t;->c:Ljava/util/List;

    .line 239
    .line 240
    iget-object v8, v0, Lo/t;->d:LS0/I;

    .line 241
    .line 242
    new-instance v14, Lk1/c;

    .line 243
    .line 244
    invoke-direct {v14}, Lk1/c;-><init>()V

    .line 245
    .line 246
    .line 247
    iget-wide v14, v0, Lo/t;->e:J

    .line 248
    .line 249
    move-object/from16 v18, v2

    .line 250
    .line 251
    move-object/from16 v17, v6

    .line 252
    .line 253
    move-object/from16 v20, v7

    .line 254
    .line 255
    move-wide/from16 v22, v14

    .line 256
    .line 257
    :goto_3
    move-object/from16 v21, v8

    .line 258
    .line 259
    goto :goto_4

    .line 260
    :cond_9
    move-object/from16 v20, v2

    .line 261
    .line 262
    move-object/from16 v17, v3

    .line 263
    .line 264
    move-object/from16 v18, v17

    .line 265
    .line 266
    move-wide/from16 v22, v6

    .line 267
    .line 268
    goto :goto_3

    .line 269
    :goto_4
    invoke-virtual {v4}, Lo/s;->a()Lo/r;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    const/16 v19, 0x0

    .line 274
    .line 275
    if-eqz v17, :cond_a

    .line 276
    .line 277
    new-instance v16, Lo/t;

    .line 278
    .line 279
    invoke-direct/range {v16 .. v23}, Lo/t;-><init>(Landroid/net/Uri;Ljava/lang/String;Le1/d;Ljava/util/List;LS0/I;J)V

    .line 280
    .line 281
    .line 282
    move-object/from16 v17, v16

    .line 283
    .line 284
    goto :goto_5

    .line 285
    :cond_a
    move-object/from16 v17, v19

    .line 286
    .line 287
    :goto_5
    new-instance v14, Lo/w;

    .line 288
    .line 289
    if-eqz v10, :cond_b

    .line 290
    .line 291
    :goto_6
    move-object v15, v10

    .line 292
    goto :goto_7

    .line 293
    :cond_b
    const-string v10, ""

    .line 294
    .line 295
    goto :goto_6

    .line 296
    :goto_7
    new-instance v2, Lo/q;

    .line 297
    .line 298
    invoke-direct {v2, v11}, Lo/p;-><init>(LT/s;)V

    .line 299
    .line 300
    .line 301
    new-instance v4, Lo/s;

    .line 302
    .line 303
    invoke-direct {v4, v0}, Lo/s;-><init>(Lo/r;)V

    .line 304
    .line 305
    .line 306
    if-eqz v12, :cond_c

    .line 307
    .line 308
    :goto_8
    move-object/from16 v16, v2

    .line 309
    .line 310
    move-object/from16 v18, v4

    .line 311
    .line 312
    move-object/from16 v19, v12

    .line 313
    .line 314
    move-object/from16 v20, v13

    .line 315
    .line 316
    goto :goto_9

    .line 317
    :cond_c
    sget-object v12, Lo/z;->B:Lo/z;

    .line 318
    .line 319
    goto :goto_8

    .line 320
    :goto_9
    invoke-direct/range {v14 .. v20}, Lo/w;-><init>(Ljava/lang/String;Lo/q;Lo/t;Lo/s;Lo/z;Lo/u;)V

    .line 321
    .line 322
    .line 323
    goto :goto_a

    .line 324
    :cond_d
    move-object v14, v0

    .line 325
    :goto_a
    invoke-interface {v9, v14}, LL/B;->c(Lo/w;)LL/a;

    .line 326
    .line 327
    .line 328
    move-result-object v0

    .line 329
    iget-object v2, v14, Lo/w;->b:Lo/t;

    .line 330
    .line 331
    iget-object v2, v2, Lo/t;->d:LS0/I;

    .line 332
    .line 333
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 334
    .line 335
    .line 336
    move-result v4

    .line 337
    if-nez v4, :cond_10

    .line 338
    .line 339
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 340
    .line 341
    .line 342
    move-result v4

    .line 343
    add-int/2addr v4, v5

    .line 344
    new-array v4, v4, [LL/a;

    .line 345
    .line 346
    const/4 v6, 0x0

    .line 347
    aput-object v0, v4, v6

    .line 348
    .line 349
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 350
    .line 351
    .line 352
    move-result v0

    .line 353
    if-lez v0, :cond_f

    .line 354
    .line 355
    iget-boolean v0, v1, LL/q;->h:Z

    .line 356
    .line 357
    if-eqz v0, :cond_e

    .line 358
    .line 359
    new-instance v0, Lo/m;

    .line 360
    .line 361
    invoke-direct {v0}, Lo/m;-><init>()V

    .line 362
    .line 363
    .line 364
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v4

    .line 368
    check-cast v4, Lo/v;

    .line 369
    .line 370
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 371
    .line 372
    .line 373
    sget-object v4, Lo/C;->a:Ljava/util/ArrayList;

    .line 374
    .line 375
    iput-object v3, v0, Lo/m;->m:Ljava/lang/String;

    .line 376
    .line 377
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 378
    .line 379
    .line 380
    move-result-object v4

    .line 381
    check-cast v4, Lo/v;

    .line 382
    .line 383
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 384
    .line 385
    .line 386
    iput-object v3, v0, Lo/m;->d:Ljava/lang/String;

    .line 387
    .line 388
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 389
    .line 390
    .line 391
    move-result-object v4

    .line 392
    check-cast v4, Lo/v;

    .line 393
    .line 394
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 395
    .line 396
    .line 397
    iput v6, v0, Lo/m;->e:I

    .line 398
    .line 399
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 400
    .line 401
    .line 402
    move-result-object v4

    .line 403
    check-cast v4, Lo/v;

    .line 404
    .line 405
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 406
    .line 407
    .line 408
    iput v6, v0, Lo/m;->f:I

    .line 409
    .line 410
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 411
    .line 412
    .line 413
    move-result-object v4

    .line 414
    check-cast v4, Lo/v;

    .line 415
    .line 416
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 417
    .line 418
    .line 419
    iput-object v3, v0, Lo/m;->b:Ljava/lang/String;

    .line 420
    .line 421
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 422
    .line 423
    .line 424
    move-result-object v4

    .line 425
    check-cast v4, Lo/v;

    .line 426
    .line 427
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 428
    .line 429
    .line 430
    iput-object v3, v0, Lo/m;->a:Ljava/lang/String;

    .line 431
    .line 432
    new-instance v4, Lo/n;

    .line 433
    .line 434
    invoke-direct {v4, v0}, Lo/n;-><init>(Lo/m;)V

    .line 435
    .line 436
    .line 437
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 438
    .line 439
    .line 440
    move-result-object v0

    .line 441
    check-cast v0, Lo/v;

    .line 442
    .line 443
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 444
    .line 445
    .line 446
    throw v3

    .line 447
    :cond_e
    iget-object v0, v1, LL/q;->b:Ll1/n;

    .line 448
    .line 449
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 450
    .line 451
    .line 452
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 453
    .line 454
    .line 455
    move-result-object v0

    .line 456
    check-cast v0, Lo/v;

    .line 457
    .line 458
    new-instance v2, Ljava/util/ArrayList;

    .line 459
    .line 460
    invoke-direct {v2, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 461
    .line 462
    .line 463
    new-instance v2, Ljava/util/HashSet;

    .line 464
    .line 465
    invoke-direct {v2, v5}, Ljava/util/HashSet;-><init>(I)V

    .line 466
    .line 467
    .line 468
    new-instance v2, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 469
    .line 470
    invoke-direct {v2}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 471
    .line 472
    .line 473
    new-instance v2, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 474
    .line 475
    invoke-direct {v2}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 476
    .line 477
    .line 478
    sget-object v2, LS0/I;->k:LS0/G;

    .line 479
    .line 480
    sget-object v2, LS0/Z;->n:LS0/Z;

    .line 481
    .line 482
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 483
    .line 484
    sget-object v2, LS0/Z;->n:LS0/Z;

    .line 485
    .line 486
    sget-object v2, Lo/u;->a:Lo/u;

    .line 487
    .line 488
    sget-object v2, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 489
    .line 490
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 491
    .line 492
    .line 493
    throw v3

    .line 494
    :cond_f
    new-instance v0, LL/M;

    .line 495
    .line 496
    invoke-direct {v0, v4}, LL/M;-><init>([LL/a;)V

    .line 497
    .line 498
    .line 499
    :cond_10
    iget-object v2, v14, Lo/w;->e:Lo/q;

    .line 500
    .line 501
    iget-wide v2, v2, Lo/p;->a:J

    .line 502
    .line 503
    const-wide/high16 v6, -0x8000000000000000L

    .line 504
    .line 505
    cmp-long v4, v2, v6

    .line 506
    .line 507
    if-nez v4, :cond_11

    .line 508
    .line 509
    goto :goto_b

    .line 510
    :cond_11
    new-instance v4, LL/g;

    .line 511
    .line 512
    invoke-direct {v4, v0, v2, v3, v5}, LL/g;-><init>(LL/a;JZ)V

    .line 513
    .line 514
    .line 515
    move-object v0, v4

    .line 516
    :goto_b
    iget-object v2, v14, Lo/w;->b:Lo/t;

    .line 517
    .line 518
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 519
    .line 520
    .line 521
    iget-object v2, v14, Lo/w;->b:Lo/t;

    .line 522
    .line 523
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 524
    .line 525
    .line 526
    return-object v0

    .line 527
    :catch_0
    move-exception v0

    .line 528
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 529
    .line 530
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 531
    .line 532
    .line 533
    throw v2

    .line 534
    :cond_12
    iget-object v0, v0, Lo/w;->b:Lo/t;

    .line 535
    .line 536
    iget-wide v4, v0, Lo/t;->e:J

    .line 537
    .line 538
    sget v0, Lr/w;->a:I

    .line 539
    .line 540
    throw v3
.end method

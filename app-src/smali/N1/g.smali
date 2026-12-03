.class public final LN1/g;
.super LO1/a;
.source "SourceFile"

# interfaces
.implements LN1/c;
.implements LN1/d;


# static fields
.field public static final n:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;


# instance fields
.field private volatile _state:Ljava/lang/Object;

.field public m:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-class v0, Ljava/lang/Object;

    .line 2
    .line 3
    const-string v1, "_state"

    .line 4
    .line 5
    const-class v2, LN1/g;

    .line 6
    .line 7
    invoke-static {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, LN1/g;->n:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN1/g;->_state:Ljava/lang/Object;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LN1/d;Lw1/d;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    instance-of v2, v0, LN1/f;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v0

    .line 10
    check-cast v2, LN1/f;

    .line 11
    .line 12
    iget v3, v2, LN1/f;->t:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, LN1/f;->t:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, LN1/f;

    .line 25
    .line 26
    check-cast v0, Ly1/b;

    .line 27
    .line 28
    invoke-direct {v2, v1, v0}, LN1/f;-><init>(LN1/g;Ly1/b;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object v0, v2, LN1/f;->r:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v3, Lx1/a;->j:Lx1/a;

    .line 34
    .line 35
    iget v4, v2, LN1/f;->t:I

    .line 36
    .line 37
    const/4 v5, 0x3

    .line 38
    const/4 v6, 0x0

    .line 39
    const/4 v7, 0x0

    .line 40
    const/4 v8, 0x2

    .line 41
    const/4 v9, 0x1

    .line 42
    if-eqz v4, :cond_4

    .line 43
    .line 44
    if-eq v4, v9, :cond_3

    .line 45
    .line 46
    if-eq v4, v8, :cond_2

    .line 47
    .line 48
    if-ne v4, v5, :cond_1

    .line 49
    .line 50
    iget-object v4, v2, LN1/f;->q:Ljava/lang/Object;

    .line 51
    .line 52
    iget-object v10, v2, LN1/f;->p:LK1/K;

    .line 53
    .line 54
    iget-object v11, v2, LN1/f;->o:LN1/i;

    .line 55
    .line 56
    iget-object v12, v2, LN1/f;->n:LN1/d;

    .line 57
    .line 58
    iget-object v13, v2, LN1/f;->m:LN1/g;

    .line 59
    .line 60
    :try_start_0
    invoke-static {v0}, Le1/d;->K(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    .line 62
    .line 63
    move-object v0, v4

    .line 64
    goto/16 :goto_b

    .line 65
    .line 66
    :catchall_0
    move-exception v0

    .line 67
    goto/16 :goto_c

    .line 68
    .line 69
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 70
    .line 71
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 72
    .line 73
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw v0

    .line 77
    :cond_2
    iget-object v4, v2, LN1/f;->q:Ljava/lang/Object;

    .line 78
    .line 79
    iget-object v10, v2, LN1/f;->p:LK1/K;

    .line 80
    .line 81
    iget-object v11, v2, LN1/f;->o:LN1/i;

    .line 82
    .line 83
    iget-object v12, v2, LN1/f;->n:LN1/d;

    .line 84
    .line 85
    iget-object v13, v2, LN1/f;->m:LN1/g;

    .line 86
    .line 87
    :try_start_1
    invoke-static {v0}, Le1/d;->K(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 88
    .line 89
    .line 90
    goto/16 :goto_7

    .line 91
    .line 92
    :cond_3
    iget-object v11, v2, LN1/f;->o:LN1/i;

    .line 93
    .line 94
    iget-object v4, v2, LN1/f;->n:LN1/d;

    .line 95
    .line 96
    iget-object v13, v2, LN1/f;->m:LN1/g;

    .line 97
    .line 98
    :try_start_2
    invoke-static {v0}, Le1/d;->K(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 99
    .line 100
    .line 101
    goto :goto_3

    .line 102
    :cond_4
    invoke-static {v0}, Le1/d;->K(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    monitor-enter p0

    .line 106
    :try_start_3
    iget-object v0, v1, LO1/a;->j:[LO1/b;

    .line 107
    .line 108
    if-nez v0, :cond_5

    .line 109
    .line 110
    new-array v0, v8, [LN1/i;

    .line 111
    .line 112
    iput-object v0, v1, LO1/a;->j:[LO1/b;

    .line 113
    .line 114
    goto :goto_1

    .line 115
    :catchall_1
    move-exception v0

    .line 116
    goto/16 :goto_f

    .line 117
    .line 118
    :cond_5
    iget v4, v1, LO1/a;->k:I

    .line 119
    .line 120
    array-length v10, v0

    .line 121
    if-lt v4, v10, :cond_6

    .line 122
    .line 123
    array-length v4, v0

    .line 124
    mul-int/2addr v4, v8

    .line 125
    invoke-static {v0, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    const-string v4, "copyOf(this, newSize)"

    .line 130
    .line 131
    invoke-static {v0, v4}, LE1/h;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    move-object v4, v0

    .line 135
    check-cast v4, [LO1/b;

    .line 136
    .line 137
    iput-object v4, v1, LO1/a;->j:[LO1/b;

    .line 138
    .line 139
    check-cast v0, [LO1/b;

    .line 140
    .line 141
    :cond_6
    :goto_1
    iget v4, v1, LO1/a;->l:I

    .line 142
    .line 143
    :goto_2
    aget-object v10, v0, v4

    .line 144
    .line 145
    if-nez v10, :cond_7

    .line 146
    .line 147
    new-instance v10, LN1/i;

    .line 148
    .line 149
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 150
    .line 151
    .line 152
    aput-object v10, v0, v4

    .line 153
    .line 154
    :cond_7
    add-int/lit8 v4, v4, 0x1

    .line 155
    .line 156
    array-length v11, v0

    .line 157
    if-lt v4, v11, :cond_8

    .line 158
    .line 159
    move v4, v7

    .line 160
    :cond_8
    move-object v11, v10

    .line 161
    check-cast v11, LN1/i;

    .line 162
    .line 163
    sget-object v12, LN1/i;->a:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 164
    .line 165
    invoke-virtual {v12, v11}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v13

    .line 169
    if-eqz v13, :cond_9

    .line 170
    .line 171
    goto :goto_2

    .line 172
    :cond_9
    sget-object v0, LN1/h;->a:LP1/x;

    .line 173
    .line 174
    invoke-virtual {v12, v11, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    iput v4, v1, LO1/a;->l:I

    .line 178
    .line 179
    iget v0, v1, LO1/a;->k:I

    .line 180
    .line 181
    add-int/2addr v0, v9

    .line 182
    iput v0, v1, LO1/a;->k:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 183
    .line 184
    monitor-exit p0

    .line 185
    check-cast v10, LN1/i;

    .line 186
    .line 187
    move-object/from16 v4, p1

    .line 188
    .line 189
    move-object v13, v1

    .line 190
    move-object v11, v10

    .line 191
    :goto_3
    :try_start_4
    iget-object v0, v2, Ly1/b;->k:Lw1/i;

    .line 192
    .line 193
    invoke-static {v0}, LE1/h;->b(Ljava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    sget-object v10, LK1/q;->k:LK1/q;

    .line 197
    .line 198
    invoke-interface {v0, v10}, Lw1/i;->d(Lw1/h;)Lw1/g;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    check-cast v0, LK1/K;

    .line 203
    .line 204
    move-object v10, v0

    .line 205
    move-object v12, v4

    .line 206
    move-object v0, v6

    .line 207
    :goto_4
    sget-object v4, LN1/g;->n:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 208
    .line 209
    invoke-virtual {v4, v13}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v4

    .line 213
    if-eqz v10, :cond_b

    .line 214
    .line 215
    invoke-interface {v10}, LK1/K;->a()Z

    .line 216
    .line 217
    .line 218
    move-result v14

    .line 219
    if-eqz v14, :cond_a

    .line 220
    .line 221
    goto :goto_5

    .line 222
    :cond_a
    check-cast v10, LK1/T;

    .line 223
    .line 224
    invoke-virtual {v10}, LK1/T;->t()Ljava/util/concurrent/CancellationException;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    throw v0

    .line 229
    :cond_b
    :goto_5
    if-eqz v0, :cond_c

    .line 230
    .line 231
    invoke-virtual {v0, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v14

    .line 235
    if-nez v14, :cond_f

    .line 236
    .line 237
    :cond_c
    sget-object v0, LO1/e;->a:LP1/x;

    .line 238
    .line 239
    if-ne v4, v0, :cond_d

    .line 240
    .line 241
    move-object v0, v6

    .line 242
    goto :goto_6

    .line 243
    :cond_d
    move-object v0, v4

    .line 244
    :goto_6
    iput-object v13, v2, LN1/f;->m:LN1/g;

    .line 245
    .line 246
    iput-object v12, v2, LN1/f;->n:LN1/d;

    .line 247
    .line 248
    iput-object v11, v2, LN1/f;->o:LN1/i;

    .line 249
    .line 250
    iput-object v10, v2, LN1/f;->p:LK1/K;

    .line 251
    .line 252
    iput-object v4, v2, LN1/f;->q:Ljava/lang/Object;

    .line 253
    .line 254
    iput v8, v2, LN1/f;->t:I

    .line 255
    .line 256
    invoke-interface {v12, v0, v2}, LN1/d;->n(Ljava/lang/Object;Ly1/b;)Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    if-ne v0, v3, :cond_e

    .line 261
    .line 262
    goto :goto_a

    .line 263
    :cond_e
    :goto_7
    move-object v0, v4

    .line 264
    :cond_f
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 265
    .line 266
    .line 267
    sget-object v4, LN1/i;->a:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 268
    .line 269
    sget-object v14, LN1/h;->a:LP1/x;

    .line 270
    .line 271
    invoke-virtual {v4, v11, v14}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->getAndSet(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v15

    .line 275
    invoke-static {v15}, LE1/h;->b(Ljava/lang/Object;)V

    .line 276
    .line 277
    .line 278
    sget-object v8, LN1/h;->b:LP1/x;

    .line 279
    .line 280
    if-ne v15, v8, :cond_10

    .line 281
    .line 282
    :goto_8
    const/4 v8, 0x2

    .line 283
    goto :goto_4

    .line 284
    :cond_10
    iput-object v13, v2, LN1/f;->m:LN1/g;

    .line 285
    .line 286
    iput-object v12, v2, LN1/f;->n:LN1/d;

    .line 287
    .line 288
    iput-object v11, v2, LN1/f;->o:LN1/i;

    .line 289
    .line 290
    iput-object v10, v2, LN1/f;->p:LK1/K;

    .line 291
    .line 292
    iput-object v0, v2, LN1/f;->q:Ljava/lang/Object;

    .line 293
    .line 294
    iput v5, v2, LN1/f;->t:I

    .line 295
    .line 296
    sget-object v8, Lu1/g;->a:Lu1/g;

    .line 297
    .line 298
    new-instance v15, LK1/e;

    .line 299
    .line 300
    invoke-static {v2}, Le1/d;->p(Lw1/d;)Lw1/d;

    .line 301
    .line 302
    .line 303
    move-result-object v5

    .line 304
    invoke-direct {v15, v5, v9}, LK1/e;-><init>(Lw1/d;I)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {v15}, LK1/e;->o()V

    .line 308
    .line 309
    .line 310
    :cond_11
    invoke-virtual {v4, v11, v14, v15}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 311
    .line 312
    .line 313
    move-result v5

    .line 314
    if-eqz v5, :cond_12

    .line 315
    .line 316
    goto :goto_9

    .line 317
    :cond_12
    invoke-virtual {v4, v11}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 318
    .line 319
    .line 320
    move-result-object v5

    .line 321
    if-eq v5, v14, :cond_11

    .line 322
    .line 323
    invoke-virtual {v15, v8}, LK1/e;->resumeWith(Ljava/lang/Object;)V

    .line 324
    .line 325
    .line 326
    :goto_9
    invoke-virtual {v15}, LK1/e;->n()Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v4

    .line 330
    sget-object v5, Lx1/a;->j:Lx1/a;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 331
    .line 332
    if-ne v4, v5, :cond_13

    .line 333
    .line 334
    move-object v8, v4

    .line 335
    :cond_13
    if-ne v8, v3, :cond_14

    .line 336
    .line 337
    :goto_a
    return-object v3

    .line 338
    :cond_14
    :goto_b
    const/4 v5, 0x3

    .line 339
    goto :goto_8

    .line 340
    :goto_c
    monitor-enter v13

    .line 341
    :try_start_5
    iget v2, v13, LO1/a;->k:I

    .line 342
    .line 343
    add-int/lit8 v2, v2, -0x1

    .line 344
    .line 345
    iput v2, v13, LO1/a;->k:I

    .line 346
    .line 347
    if-nez v2, :cond_15

    .line 348
    .line 349
    iput v7, v13, LO1/a;->l:I

    .line 350
    .line 351
    goto :goto_d

    .line 352
    :catchall_2
    move-exception v0

    .line 353
    goto :goto_e

    .line 354
    :cond_15
    :goto_d
    const-string v2, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>"

    .line 355
    .line 356
    invoke-static {v11, v2}, LE1/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 357
    .line 358
    .line 359
    sget-object v2, LN1/i;->a:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 360
    .line 361
    invoke-virtual {v2, v11, v6}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 362
    .line 363
    .line 364
    monitor-exit v13

    .line 365
    throw v0

    .line 366
    :goto_e
    monitor-exit v13

    .line 367
    throw v0

    .line 368
    :goto_f
    monitor-exit p0

    .line 369
    throw v0
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 9

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, LO1/e;->a:LP1/x;

    .line 4
    .line 5
    :cond_0
    monitor-enter p0

    .line 6
    :try_start_0
    sget-object v0, LN1/g;->n:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-static {v1, p1}, LE1/h;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    monitor-exit p0

    .line 19
    return-void

    .line 20
    :cond_1
    :try_start_1
    invoke-virtual {v0, p0, p1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iget p1, p0, LN1/g;->m:I

    .line 24
    .line 25
    and-int/lit8 v0, p1, 0x1

    .line 26
    .line 27
    if-nez v0, :cond_b

    .line 28
    .line 29
    add-int/lit8 p1, p1, 0x1

    .line 30
    .line 31
    iput p1, p0, LN1/g;->m:I

    .line 32
    .line 33
    iget-object v0, p0, LO1/a;->j:[LO1/b;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 34
    .line 35
    monitor-exit p0

    .line 36
    :goto_0
    check-cast v0, [LN1/i;

    .line 37
    .line 38
    if-eqz v0, :cond_9

    .line 39
    .line 40
    array-length v1, v0

    .line 41
    const/4 v2, 0x0

    .line 42
    :goto_1
    if-ge v2, v1, :cond_9

    .line 43
    .line 44
    aget-object v3, v0, v2

    .line 45
    .line 46
    if-eqz v3, :cond_8

    .line 47
    .line 48
    sget-object v4, LN1/i;->a:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 49
    .line 50
    :goto_2
    invoke-virtual {v4, v3}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    if-nez v5, :cond_2

    .line 55
    .line 56
    goto :goto_3

    .line 57
    :cond_2
    sget-object v6, LN1/h;->b:LP1/x;

    .line 58
    .line 59
    if-ne v5, v6, :cond_3

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_3
    sget-object v7, LN1/h;->a:LP1/x;

    .line 63
    .line 64
    if-ne v5, v7, :cond_6

    .line 65
    .line 66
    :cond_4
    invoke-virtual {v4, v3, v5, v6}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v7

    .line 70
    if-eqz v7, :cond_5

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_5
    invoke-virtual {v4, v3}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    if-eq v7, v5, :cond_4

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_6
    invoke-virtual {v4, v3, v5, v7}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v6

    .line 84
    if-eqz v6, :cond_7

    .line 85
    .line 86
    check-cast v5, LK1/e;

    .line 87
    .line 88
    sget-object v3, Lu1/g;->a:Lu1/g;

    .line 89
    .line 90
    invoke-virtual {v5, v3}, LK1/e;->resumeWith(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    goto :goto_3

    .line 94
    :cond_7
    invoke-virtual {v4, v3}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v6

    .line 98
    if-eq v6, v5, :cond_6

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_8
    :goto_3
    add-int/lit8 v2, v2, 0x1

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_9
    monitor-enter p0

    .line 105
    :try_start_2
    iget v0, p0, LN1/g;->m:I

    .line 106
    .line 107
    if-ne v0, p1, :cond_a

    .line 108
    .line 109
    add-int/lit8 p1, p1, 0x1

    .line 110
    .line 111
    iput p1, p0, LN1/g;->m:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 112
    .line 113
    monitor-exit p0

    .line 114
    return-void

    .line 115
    :catchall_0
    move-exception p1

    .line 116
    goto :goto_4

    .line 117
    :cond_a
    :try_start_3
    iget-object p1, p0, LO1/a;->j:[LO1/b;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 118
    .line 119
    monitor-exit p0

    .line 120
    move v8, v0

    .line 121
    move-object v0, p1

    .line 122
    move p1, v8

    .line 123
    goto :goto_0

    .line 124
    :goto_4
    monitor-exit p0

    .line 125
    throw p1

    .line 126
    :catchall_1
    move-exception p1

    .line 127
    goto :goto_5

    .line 128
    :cond_b
    add-int/lit8 p1, p1, 0x2

    .line 129
    .line 130
    :try_start_4
    iput p1, p0, LN1/g;->m:I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 131
    .line 132
    monitor-exit p0

    .line 133
    return-void

    .line 134
    :goto_5
    monitor-exit p0

    .line 135
    throw p1
.end method

.method public final n(Ljava/lang/Object;Ly1/b;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN1/g;->b(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Lu1/g;->a:Lu1/g;

    .line 5
    .line 6
    return-object p1
.end method

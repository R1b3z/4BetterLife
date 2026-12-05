CREATE TABLE users (
                       id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                       external_id VARCHAR(255) UNIQUE NOT NULL,
                       email VARCHAR(255) UNIQUE NOT NULL,
                       daily_water_goal_ml INT NOT NULL DEFAULT 2500,
                       daily_calorie_goal INT NOT NULL DEFAULT 2000,
                       fitness_goal VARCHAR(50) NOT NULL DEFAULT 'MAINTAIN',
                       created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE water_logs (
                            id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                            user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                            amount_ml INT NOT NULL CHECK (amount_ml > 0),
                            logged_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE sleep_logs (
                            id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                            user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                            bed_time TIMESTAMPTZ NOT NULL,
                            wake_time TIMESTAMPTZ,
                            status VARCHAR(20) NOT NULL DEFAULT 'SLEEPING'
);

CREATE TABLE meal_logs (
                           id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                           user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                           description TEXT NOT NULL,
                           calories INT NOT NULL CHECK (calories >= 0),
                           protein_g NUMERIC(6, 2) NOT NULL DEFAULT 0,
                           carbs_g NUMERIC(6, 2) NOT NULL DEFAULT 0,
                           fat_g NUMERIC(6, 2) NOT NULL DEFAULT 0,
                           logged_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE workout_logs (
                              id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                              user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                              title VARCHAR(255) NOT NULL,
                              notes TEXT,
                              duration_minutes INT CHECK (duration_minutes > 0),
                              logged_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
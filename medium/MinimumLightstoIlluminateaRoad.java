class MinimumLightstoIlluminateaRoad {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 2];

        // Mark existing bulb coverage
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int active = 0;
        int answer = 0;
        int i = 0;

        while (i < n) {
            active += diff[i];

            if (active > 0) {
                i++;
            } else {
                // Place additional bulb at i + 1
                int pos = Math.min(n - 1, i + 1);

                answer++;

                int left = Math.max(0, pos - 1);
                int right = Math.min(n - 1, pos + 1);

                diff[left]++;
                diff[right + 1]--;

                // Update active coverage immediately
                active++;

                i++;
            }
        }

        return answer;
    }
}

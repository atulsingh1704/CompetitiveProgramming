import numpy as np
import matplotlib.pyplot as plt

# Signal parameters
A = 1             # Amplitude
f = 5             # Frequency in Hz
phi = 0           # Phase in radians
duration = 1      # Duration in seconds
fs = 1000         # Sampling frequency for continuous signal (high to simulate continuity)
fs_discrete = 20  # Sampling frequency for discrete signal (low to show distinct samples)

# Time vectors
t_cont = np.linspace(0, duration, int(fs * duration))          # continuous time
t_disc = np.linspace(0, duration, int(fs_discrete * duration)) # discrete time

# Generate sine wave
x_cont = A * np.sin(2 * np.pi * f * t_cont + phi)  # continuous sine wave
x_disc = A * np.sin(2 * np.pi * f * t_disc + phi)  # discrete sine wave

# Plotting
plt.figure(figsize=(12, 6))

# Continuous signal
plt.subplot(2, 1, 1)
plt.plot(t_cont, x_cont, label='Continuous Sine Wave', color='blue')
plt.title('Continuous-Time Sine Wave')
plt.xlabel('Time [s]')
plt.ylabel('Amplitude')
plt.grid(True)
plt.legend()

# Discrete signal
plt.subplot(2, 1, 2)
plt.stem(t_disc, x_disc, linefmt='r-', markerfmt='ro', basefmt='k-')
plt.title('Discrete-Time Sine Wave')
plt.xlabel('Time [s]')
plt.ylabel('Amplitude')
plt.grid(True)
plt.legend(['Discrete Samples'])

plt.tight_layout()
plt.show()

import numpy as np
import matplotlib.pyplot as plt

# Define x range
x_cont = np.linspace(-2*np.pi, 2*np.pi, 500)  # Continuous
x_disc = np.arange(-2*np.pi, 2*np.pi, 0.5)    # Discrete

# Functions
functions = {
    "sin(x)": (np.sin(x_cont), np.sin(x_disc)),
    "cos(x)": (np.cos(x_cont), np.cos(x_disc)),
    "e^x": (np.exp(x_cont), np.exp(x_disc))
}

# Plot each function separately
for name, (y_cont, y_disc) in functions.items():
    plt.figure(figsize=(10,4))

    # Continuous plot
    plt.subplot(1,2,1)
    plt.plot(x_cont, y_cont, label=f"{name} (continuous)", color='blue')
    plt.title(f"{name} - Continuous")
    plt.xlabel("x")
    plt.ylabel("y")
    plt.grid(True)
    plt.legend()

    # Discrete plot
    plt.subplot(1,2,2)
    plt.stem(x_disc, y_disc, linefmt='r-', markerfmt='ro', basefmt=' ')
    plt.title(f"{name} - Discrete")
    plt.xlabel("x")
    plt.ylabel("y")
    plt.grid(True)
    plt.legend([f"{name} (discrete)"])

    plt.tight_layout()
    plt.show()